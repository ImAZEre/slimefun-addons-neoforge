package io.github.imazere.betternucleargenerator.bridge;

import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.betternucleargenerator.listeners.BetterNuclearGeneratorListeners;
import io.github.imazere.betternucleargenerator.machines.HeatSensorLogic;
import io.github.imazere.betternucleargenerator.machines.ReactorCoreLogic;
import io.github.imazere.betternucleargenerator.machines.ReactorStopLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** World FX for reactor core (particles, status hologram) — closes placeholder counter-only interact. */
@EventBusSubscriber(modid = BetterNuclearGenerator.MOD_ID)
public final class BngReactorGameEvents {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Map<String, UUID> HOLOGRAMS = new ConcurrentHashMap<>();
    private static int particleTickCounter;

    private BngReactorGameEvents() {}

    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer)) {
            return;
        }
        Level level = event.getLevel();
        BlockEntity be = level.getBlockEntity(event.getPos());
        if (!(be instanceof MachineBlockEntity machine)) {
            return;
        }
        if (!UpstreamReactor.REACTOR_CORE.equals(machine.slimefunId())) {
            return;
        }
        machine.ensureAttached();
        Optional<ReactorCoreLogic> core = coreLogic(machine);
        if (core.isEmpty()) {
            return;
        }
        syncHologram((ServerLevel) level, event.getPos(), core.get());
        spawnBurstParticles((ServerLevel) level, event.getPos(), core.get());
        BetterNuclearGeneratorListeners.HOLOGRAM_REQUESTS.incrementAndGet();
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer() == null) {
            return;
        }
        syncReactorStops(event);
        if (++particleTickCounter % 20 != 0) {
            return;
        }
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!UpstreamReactor.REACTOR_CORE.equals(placed.itemId())) {
                continue;
            }
            Optional<TickingMachine> logic = placed.logic();
            if (logic.isEmpty() || !(logic.get() instanceof ReactorCoreLogic core)) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            ServerLevel level =
                    event.getServer()
                            .getLevel(
                                    net.minecraft.resources.ResourceKey.create(
                                            net.minecraft.core.registries.Registries.DIMENSION,
                                            net.minecraft.resources.Identifier.parse(
                                                    loc.dimension().get())));
            if (level == null) {
                continue;
            }
            BlockPos pos = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
            if (core.exploded()) {
                level.sendParticles(
                        ParticleTypes.EXPLOSION,
                        pos.getX() + 0.5,
                        pos.getY() + 1.0,
                        pos.getZ() + 0.5,
                        2,
                        0.4,
                        0.2,
                        0.4,
                        0.0);
                level.sendParticles(
                        ParticleTypes.SMOKE,
                        pos.getX() + 0.5,
                        pos.getY() + 1.2,
                        pos.getZ() + 0.5,
                        6,
                        0.3,
                        0.4,
                        0.3,
                        0.01);
            } else if (core.running()) {
                level.sendParticles(
                        ParticleTypes.BUBBLE,
                        pos.getX() + 0.5,
                        pos.getY() + 0.8,
                        pos.getZ() + 0.5,
                        4,
                        0.25,
                        0.2,
                        0.25,
                        0.02);
                if (core.temperature() > ReactorCoreLogic.MAX_TEMP - 500) {
                    level.sendParticles(
                            ParticleTypes.FLAME,
                            pos.getX() + 0.5,
                            pos.getY() + 1.0,
                            pos.getZ() + 0.5,
                            3,
                            0.2,
                            0.3,
                            0.2,
                            0.01);
                }
            }
        }
    }

    private static void syncReactorStops(ServerTickEvent.Post event) {
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            SlimefunItemId id = placed.itemId();
            if (UpstreamReactor.REACTOR_STOP.equals(id)) {
                placed.logic()
                        .filter(ReactorStopLogic.class::isInstance)
                        .map(ReactorStopLogic.class::cast)
                        .ifPresent(stop -> syncStopPowered(event, placed, stop));
            } else if (UpstreamReactor.HEAT_SENSOR.equals(id)) {
                placed.logic()
                        .filter(HeatSensorLogic.class::isInstance)
                        .map(HeatSensorLogic.class::cast)
                        .ifPresent(sensor -> notifyHeatSensorNeighbors(event, placed, sensor));
            }
        }
    }

    private static void syncStopPowered(
            ServerTickEvent.Post event, PlacedMachine placed, ReactorStopLogic stop) {
        MachineLocation loc = placed.location();
        OptionalInt y = loc.y();
        OptionalInt x = loc.x();
        OptionalInt z = loc.z();
        if (loc.dimension().isEmpty() || y.isEmpty() || x.isEmpty() || z.isEmpty()) {
            return;
        }
        ServerLevel level =
                event.getServer()
                        .getLevel(
                                net.minecraft.resources.ResourceKey.create(
                                        net.minecraft.core.registries.Registries.DIMENSION,
                                        net.minecraft.resources.Identifier.parse(loc.dimension().get())));
        if (level == null) {
            return;
        }
        BlockPos pos = new BlockPos(x.getAsInt(), y.getAsInt(), z.getAsInt());
        BlockState state = level.getBlockState(pos);
        boolean lit =
                state.hasProperty(BlockStateProperties.LIT)
                        && state.getValue(BlockStateProperties.LIT);
        boolean powered = lit || level.hasNeighborSignal(pos);
        stop.setPowered(powered);
    }

    private static void notifyHeatSensorNeighbors(
            ServerTickEvent.Post event, PlacedMachine placed, HeatSensorLogic sensor) {
        if (sensor.redstoneOutput() <= 0) {
            return;
        }
        MachineLocation loc = placed.location();
        if (loc.dimension().isEmpty() || loc.y().isEmpty() || loc.x().isEmpty() || loc.z().isEmpty()) {
            return;
        }
        ServerLevel level =
                event.getServer()
                        .getLevel(
                                net.minecraft.resources.ResourceKey.create(
                                        net.minecraft.core.registries.Registries.DIMENSION,
                                        net.minecraft.resources.Identifier.parse(loc.dimension().get())));
        if (level == null) {
            return;
        }
        BlockPos pos = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
        BlockState state = level.getBlockState(pos);
        for (Direction direction : Direction.values()) {
            BlockPos neighbor = pos.relative(direction);
            level.updateNeighborsAt(neighbor, state.getBlock());
        }
    }

    private static Optional<ReactorCoreLogic> coreLogic(MachineBlockEntity machine) {
        return machine.placed()
                .flatMap(PlacedMachine::logic)
                .filter(ReactorCoreLogic.class::isInstance)
                .map(ReactorCoreLogic.class::cast);
    }

    private static void spawnBurstParticles(ServerLevel level, BlockPos pos, ReactorCoreLogic core) {
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 1.0;
        double z = pos.getZ() + 0.5;
        level.sendParticles(ParticleTypes.END_ROD, x, y, z, 8, 0.35, 0.25, 0.35, 0.02);
        if (core.running()) {
            level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 4, 0.2, 0.15, 0.2, 0.01);
        }
    }

    private static void syncHologram(ServerLevel level, BlockPos pos, ReactorCoreLogic core) {
        String key =
                level.dimension().identifier()
                        + "@"
                        + pos.getX()
                        + ","
                        + pos.getY()
                        + ","
                        + pos.getZ();
        String text =
                "Reactor | burn="
                        + core.burnTicks()
                        + " | temp="
                        + core.temperature()
                        + " | "
                        + (core.exploded() ? "MELTDOWN" : core.running() ? "RUNNING" : "IDLE");
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 2.0;
        double z = pos.getZ() + 0.5;

        UUID existing = HOLOGRAMS.get(key);
        Entity entity = existing == null ? null : level.getEntity(existing);
        if (entity instanceof Display.TextDisplay textDisplay) {
            applyTextDisplayNbt(level, textDisplay, text, x, y, z);
            return;
        }
        if (entity != null) {
            entity.discard();
        }

        Display.TextDisplay created = tryCreateTextDisplay(level, text, x, y, z);
        if (created != null) {
            HOLOGRAMS.put(key, created.getUUID());
            return;
        }
        ArmorStand stand = new ArmorStand(EntityTypes.ARMOR_STAND, level);
        stand.setInvisible(true);
        stand.setNoGravity(true);
        stand.setCustomName(Component.literal(text));
        stand.setCustomNameVisible(true);
        stand.snapTo(x, y, z, 0, 0);
        level.addFreshEntity(stand);
        HOLOGRAMS.put(key, stand.getUUID());
    }

    private static void applyTextDisplayNbt(
            ServerLevel level, Display.TextDisplay display, String text, double x, double y, double z) {
        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(LOGGER)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, level.registryAccess());
            output.store(Display.TextDisplay.TAG_TEXT, ComponentSerialization.CODEC, Component.literal(text));
            output.putString("billboard", "center");
            output.putBoolean("see_through", true);
            output.putBoolean("default_background", true);
            output.putBoolean("NoGravity", true);
            output.store("Pos", Vec3.CODEC, new Vec3(x, y, z));
            output.store("Rotation", Vec2.CODEC, Vec2.ZERO);
            output.store("UUID", UUIDUtil.CODEC, display.getUUID());
            CompoundTag tag = output.buildResult();
            display.load(TagValueInput.create(reporter, level.registryAccess(), tag));
            display.setPos(x, y, z);
        }
    }

    private static Display.TextDisplay tryCreateTextDisplay(
            ServerLevel level, String text, double x, double y, double z) {
        try {
            Display.TextDisplay display = new Display.TextDisplay(EntityTypes.TEXT_DISPLAY, level);
            applyTextDisplayNbt(level, display, text, x, y, z);
            return level.addFreshEntity(display) ? display : null;
        } catch (RuntimeException ex) {
            LOGGER.debug("TextDisplay hologram unavailable; using ArmorStand fallback", ex);
            return null;
        }
    }
}