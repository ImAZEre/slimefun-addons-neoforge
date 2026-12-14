package io.github.imazere.galactifun.bridge;

import java.util.Optional;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.atmosphere.GalRoomFloodFill;
import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.machines.GalAreaProtectionLogic;
import io.github.imazere.galactifun.machines.GalAreaProtectionProfile;
import io.github.imazere.galactifun.universe.GalAtmosphericEffect;
import io.github.imazere.galactifun.travel.GalStargateAssembly;
import io.github.imazere.galactifun.travel.GalStargateNetwork;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.bridge.multiblock.LevelStructureWorldView;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalGameplayGameEvents {
    private static final int OXYGEN_INPUT_SLOT = 4;
    private static int areaScanCounter;

    private GalGameplayGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null || event.getServer() == null) {
            return;
        }
        runtime.knowledge().tickObserveJobs();
        if (++areaScanCounter % 100 == 0) {
            refreshAreaProtections(event.getServer(), runtime);
        }
    }

    static void refreshAreaProtections(
            net.minecraft.server.MinecraftServer server, GalactifunRuntime runtime) {
        runtime.protection().clear();
        runtime.sealedAreas().clear();
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            var logicOpt = placed.logic();
            if (logicOpt.isEmpty() || !(logicOpt.get() instanceof GalAreaProtectionLogic area)) {
                continue;
            }
            if (!area.powered()) {
                continue;
            }
            if ("super_fan".equals(area.key())) {
                continue;
            }
            GalAreaProtectionProfile.forKey(area.key())
                    .ifPresent(profile -> applyProfile(server, runtime, placed, area, profile));
        }
        applyForcefieldColumns(server, runtime);
    }

    private static void applyForcefieldColumns(
            net.minecraft.server.MinecraftServer server, GalactifunRuntime runtime) {
        java.util.Map<GalAtmosphericEffect, Integer> mitigation =
                java.util.Map.of(
                        GalAtmosphericEffect.HEAT, 5,
                        GalAtmosphericEffect.COLD, 5,
                        GalAtmosphericEffect.RADIATION, 5);
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR.equals(placed.itemId())) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            BlockPos origin = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
            if (!runtime.forcefields().isActive(origin)) {
                continue;
            }
            String dimensionId = loc.dimension().get();
            for (BlockPos light : runtime.forcefields().lights(origin)) {
                runtime.protection().apply(dimensionId, light, 0, mitigation, true);
            }
        }
    }

    private static void applyProfile(
            net.minecraft.server.MinecraftServer server,
            GalactifunRuntime runtime,
            PlacedMachine placed,
            GalAreaProtectionLogic area,
            GalAreaProtectionProfile profile) {
        MachineLocation loc = placed.location();
        if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
            return;
        }
        BlockPos center = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
        String dimensionId = loc.dimension().get();
        if (profile.floodFillMax() > 0) {
            if (!hasOxygenCanister(placed.location())) {
                return;
            }
            ServerLevel level = server.getLevel(dimensionKey(dimensionId));
            if (level == null) {
                return;
            }
            int max = profile.floodFillMax() + superFanBoost(level, center);
            Optional<Set<BlockPos>> filled = GalRoomFloodFill.floodFill(level, center, max);
            if (filled.isEmpty()) {
                return;
            }
            runtime.protection().markOxygen(dimensionId, filled.get());
            runtime.sealedAreas().sealAll(dimensionId, filled.get());
            consumeOxygen(placed.location());
            return;
        }
        if (profile.radius() > 0) {
            runtime.protection()
                    .apply(
                            dimensionId,
                            center,
                            profile.radius(),
                            profile.effects(),
                            profile.sealsOxygen());
        }
    }

    private static int superFanBoost(ServerLevel level, BlockPos center) {
        int boost = 0;
        int base = 1000;
        for (Direction face : Direction.values()) {
            BlockPos neighbor = center.relative(face);
            Optional<String> id =
                    new LevelStructureWorldView(level).blockIdAt(neighbor.getX(), neighbor.getY(), neighbor.getZ());
            if (id.filter(Machines.SUPER_FAN.path()::equals).isPresent()) {
                boost += (int) (base * 0.15);
            }
        }
        return boost;
    }

    private static boolean hasOxygenCanister(MachineLocation location) {
        Optional<BlockMenu> menu = Slimefun.api().menus().get(location);
        if (menu.isEmpty()) {
            return false;
        }
        var stack = menu.get().get(OXYGEN_INPUT_SLOT);
        return stack.slimefunId().map(id -> id.equals(Gases.OXYGEN)).orElse(false);
    }

    private static void consumeOxygen(MachineLocation location) {
        Optional<BlockMenu> menu = Slimefun.api().menus().get(location);
        if (menu.isEmpty()) {
            return;
        }
        BlockMenu blockMenu = menu.get();
        var stack = blockMenu.get(OXYGEN_INPUT_SLOT);
        if (!stack.slimefunId().map(id -> id.equals(Gases.OXYGEN)).orElse(false)) {
            return;
        }
        int left = stack.count() - 1;
        blockMenu.set(
                OXYGEN_INPUT_SLOT,
                left <= 0
                        ? io.github.imazere.slimefun.api.inventory.LogicalItemStack.EMPTY
                        : stack.withCount(left));
    }

    private static net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> dimensionKey(
            String dimensionId) {
        return net.minecraft.resources.ResourceKey.create(
                net.minecraft.core.registries.Registries.DIMENSION,
                net.minecraft.resources.Identifier.parse(dimensionId));
    }

    public static boolean handleStargateController(
            GalactifunRuntime runtime,
            ServerPlayer player,
            String originDimension,
            BlockPos controllerPos,
            boolean cycleAddress) {
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return false;
        }
        ServerLevel originLevel = server.getLevel(dimensionKey(originDimension));
        if (originLevel == null) {
            return false;
        }
        LevelStructureWorldView view = new LevelStructureWorldView(originLevel);
        if (!GalStargateAssembly.isComplete(view, controllerPos.getX(), controllerPos.getY(), controllerPos.getZ())) {
            player.sendSystemMessage(Component.literal("Stargate incomplete."));
            return false;
        }
        String local = runtime.stargates().addressForGate(originDimension, controllerPos);
        runtime.stargates().register(local, originDimension, controllerPos, true);
        if (cycleAddress) {
            runtime.stargates().cycleAddress(player.getUUID());
            String selected = runtime.stargates().selectedAddress(player.getUUID());
            player.sendSystemMessage(Component.literal("Stargate chevron address: " + selected));
            return true;
        }
        String address = runtime.stargates().selectedAddress(player.getUUID());
        runtime.stargates().register(address, originDimension, controllerPos, true);
        player.sendSystemMessage(Component.literal("Dialing address " + address + "..."));
        Optional<GalStargateNetwork.Endpoint> target =
                runtime.stargates().travelTarget(address, originDimension, controllerPos);
        if (target.isEmpty()) {
            player.sendSystemMessage(Component.literal("No active gate for address " + address + "."));
            return true;
        }
        ServerLevel dest = server.getLevel(dimensionKey(target.get().dimensionId()));
        if (dest == null) {
            return false;
        }
        BlockPos destPos = target.get().controllerPos().relative(Direction.EAST);
        player.sendSystemMessage(Component.literal("Wormhole established."));
        player.teleportTo(
                dest,
                destPos.getX() + 0.5,
                destPos.getY(),
                destPos.getZ() + 0.5,
                java.util.Set.of(),
                player.getYRot(),
                player.getXRot(),
                false);
        return true;
    }
}