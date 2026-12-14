package io.github.imazere.galactifun.bridge;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.atmosphere.GalRoomFloodFill;
import io.github.imazere.galactifun.atmosphere.GalSuperFanBoost;
import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.machines.GalAreaProtectionLogic;
import io.github.imazere.galactifun.machines.GalAreaProtectionProfile;
import io.github.imazere.galactifun.machines.GalForcefieldLine;
import io.github.imazere.galactifun.machines.GalForcefieldLogic;
import io.github.imazere.galactifun.travel.GalStargateAssembly;
import io.github.imazere.galactifun.travel.GalStargateNetwork;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.inventory.MachineInventory;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;
import io.github.imazere.slimefun.bridge.multiblock.LevelStructureWorldView;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalGameplayGameEvents {
    private static final int OXYGEN_INPUT_SLOT = 4;
    private static final Set<MachineLocation> PENDING_FORCEFIELD_ACTIVATE = ConcurrentHashMap.newKeySet();
    private static int areaScanCounter;
    private static int oxygenConsumeCounter;

    private GalGameplayGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null || event.getServer() == null) {
            return;
        }
        runtime.knowledge().tickObserveJobs();
        activatePendingForcefields();
        tickForcefields(event.getServer(), runtime);
        if (++areaScanCounter % 60 == 0) {
            refreshAreaProtections(event.getServer(), runtime);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void reapplySuitUpgrades(ServerTickEvent.Post event) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null || event.getServer() == null) {
            return;
        }
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!Machines.SPACE_SUIT_UPGRADER.equals(placed.itemId())) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            ServerLevel level = event.getServer().getLevel(dimensionKey(loc.dimension().get()));
            if (level == null) {
                continue;
            }
            BlockEntity be =
                    level.getBlockEntity(new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt()));
            if (!(be instanceof MachineBlockEntity machine)) {
                continue;
            }
            Optional<MachineInventory> inventory = machine.inventory();
            if (inventory.isEmpty()) {
                continue;
            }
            for (int slot : new int[] {10, 11, 15}) {
                ItemStack stack = inventory.get().container().getItem(slot);
                runtime.suitUpgrades().apply(loc, slot, stack);
            }
        }
    }

    @SubscribeEvent
    public static void onPlaceFacing(UseItemOnBlockEvent event) {
        if (event.getUsePhase() != UseItemOnBlockEvent.UsePhase.ITEM_AFTER_BLOCK) {
            return;
        }
        if (!(event.getPlayer() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        Optional<io.github.imazere.slimefun.api.item.SlimefunItemId> held =
                LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        if (held.isEmpty()) {
            return;
        }
        if (!Machines.AUTOMATIC_DOOR.equals(held.get())
                && !Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR.equals(held.get())) {
            return;
        }
        Direction face = event.getFace() == null ? Direction.UP : event.getFace();
        BlockPos placed = event.getPos().relative(face);
        MachineLocation loc =
                MachineLocation.of(
                        player.level().dimension().identifier().toString(),
                        placed.getX(),
                        placed.getY(),
                        placed.getZ());
        runtime.facing().set(loc, player.getDirection());
        if (Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR.equals(held.get())) {
            PENDING_FORCEFIELD_ACTIVATE.add(loc);
        }
    }

    @SubscribeEvent
    public static void onMachineUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        BlockPos pos = event.getPos();
        MachineLocation loc =
                MachineLocation.of(
                        player.level().dimension().identifier().toString(),
                        pos.getX(),
                        pos.getY(),
                        pos.getZ());
        Optional<PlacedMachine> placed = Slimefun.api().worldMachines().get(loc);
        if (placed.isEmpty()) {
            return;
        }
        if (Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR.equals(placed.get().itemId())) {
            placed.get()
                    .logic()
                    .filter(GalForcefieldLogic.class::isInstance)
                    .map(GalForcefieldLogic.class::cast)
                    .ifPresent(
                            logic -> {
                                boolean on = logic.toggle();
                                ServerLevel level = (ServerLevel) event.getLevel();
                                Direction facing = runtime.facing().get(loc);
                                if (on) {
                                    placeForcefieldLights(level, pos, facing);
                                } else {
                                    clearForcefieldLights(level, pos, facing);
                                }
                            });
            event.setCanceled(true);
            return;
        }
        if (placed.get().logic().filter(GalAreaProtectionLogic.class::isInstance).isPresent()
                && player.isShiftKeyDown()
                && event.getItemStack().isEmpty()) {
            placed.get()
                    .logic()
                    .filter(GalAreaProtectionLogic.class::isInstance)
                    .map(GalAreaProtectionLogic.class::cast)
                    .ifPresent(GalAreaProtectionLogic::toggleEnabled);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onBreakLockedPortal(BreakBlockEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        if (!event.getState().is(Blocks.END_GATEWAY)) {
            return;
        }
        if (runtime.stargates().isLocked(level.dimension().identifier().toString(), event.getPos())) {
            event.setCanceled(true);
        }
    }

    private static void activatePendingForcefields() {
        if (PENDING_FORCEFIELD_ACTIVATE.isEmpty()) {
            return;
        }
        var iterator = PENDING_FORCEFIELD_ACTIVATE.iterator();
        while (iterator.hasNext()) {
            MachineLocation loc = iterator.next();
            Optional<PlacedMachine> placed = Slimefun.api().worldMachines().get(loc);
            if (placed.isEmpty()) {
                continue;
            }
            placed.get()
                    .logic()
                    .filter(GalForcefieldLogic.class::isInstance)
                    .map(GalForcefieldLogic.class::cast)
                    .ifPresent(logic -> logic.setActive(true));
            iterator.remove();
        }
    }

    private static void tickForcefields(
            net.minecraft.server.MinecraftServer server, GalactifunRuntime runtime) {
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!(placed.logic().orElse(null) instanceof GalForcefieldLogic logic)) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            ServerLevel level = server.getLevel(dimensionKey(loc.dimension().get()));
            if (level == null) {
                continue;
            }
            BlockPos origin = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
            Direction facing = runtime.facing().get(loc);
            boolean deactivate = logic.consumeDeactivateRequest();
            if (deactivate || !logic.active()) {
                clearForcefieldLights(level, origin, facing);
                continue;
            }
            placeForcefieldLights(level, origin, facing);
        }
    }

    private static void placeForcefieldLights(ServerLevel level, BlockPos origin, Direction facing) {
        List<BlockPos> lights =
                GalForcefieldLine.lights(origin, facing, pos -> !level.getBlockState(pos).canBeReplaced());
        BlockState light = lightState();
        for (BlockPos pos : lights) {
            if (level.getBlockState(pos).canBeReplaced()) {
                level.setBlockAndUpdate(pos, light);
            }
        }
    }

    private static void clearForcefieldLights(ServerLevel level, BlockPos origin, Direction facing) {
        List<BlockPos> lights =
                GalForcefieldLine.lights(origin, facing, pos -> !level.getBlockState(pos).is(Blocks.LIGHT));
        for (BlockPos pos : lights) {
            if (level.getBlockState(pos).is(Blocks.LIGHT)) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            }
        }
        BlockPos cursor = origin.relative(facing);
        for (int i = 0; i < GalForcefieldLine.MAX_LENGTH; i++) {
            if (!level.getBlockState(cursor).is(Blocks.LIGHT)) {
                break;
            }
            level.setBlockAndUpdate(cursor, Blocks.AIR.defaultBlockState());
            cursor = cursor.relative(facing);
        }
    }

    private static BlockState lightState() {
        BlockState state = Blocks.LIGHT.defaultBlockState();
        var property = state.getBlock().getStateDefinition().getProperty("level");
        if (property instanceof IntegerProperty level) {
            return state.setValue(level, GalForcefieldLine.LIGHT_LEVEL);
        }
        return state;
    }

    private static void refreshAreaProtections(
            net.minecraft.server.MinecraftServer server, GalactifunRuntime runtime) {
        runtime.protection().clear();
        runtime.sealedAreas().clear();
        boolean consumeOxygen = ++oxygenConsumeCounter % 3 == 0;
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            var logicOpt = placed.logic();
            if (logicOpt.isEmpty() || !(logicOpt.get() instanceof GalAreaProtectionLogic area)) {
                continue;
            }
            if (!area.enabled() || !area.powered()) {
                continue;
            }
            GalAreaProtectionProfile.forKey(area.key())
                    .ifPresent(profile -> applyProfile(server, runtime, placed, profile, consumeOxygen));
        }
    }

    private static void applyProfile(
            net.minecraft.server.MinecraftServer server,
            GalactifunRuntime runtime,
            PlacedMachine placed,
            GalAreaProtectionProfile profile,
            boolean consumeOxygen) {
        MachineLocation loc = placed.location();
        if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
            return;
        }
        BlockPos center = new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
        String dimensionId = loc.dimension().get();
        if (profile.sealsOxygen() && !hasOxygenCanister(placed.location())) {
            return;
        }
        ServerLevel level = server.getLevel(dimensionKey(dimensionId));
        if (level == null) {
            return;
        }
        int fans =
                GalSuperFanBoost.countAdjacentFans(
                        loc,
                        neighbor ->
                                Slimefun.api()
                                        .worldMachines()
                                        .get(neighbor)
                                        .map(machine -> Machines.SUPER_FAN.equals(machine.itemId()))
                                        .orElse(false));
        int max = GalSuperFanBoost.boostedRange(profile.floodFillMax(), fans);
        Optional<Set<BlockPos>> filled = GalRoomFloodFill.floodFill(level, center, max);
        if (filled.isEmpty()) {
            return;
        }
        runtime.protection().applyBlocks(dimensionId, filled.get(), profile.effects(), profile.sealsOxygen());
        if (profile.sealsOxygen()) {
            runtime.sealedAreas().sealAll(dimensionId, filled.get());
            if (consumeOxygen) {
                GalGameplayGameEvents.consumeOxygen(placed.location());
            }
        }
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

    public static boolean tryStargateDial(
            GalactifunRuntime runtime, ServerPlayer player, String originDimension, BlockPos controllerPos) {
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
            return false;
        }
        String address = runtime.stargates().addressForGate(originDimension, controllerPos);
        runtime.stargates().register(address, originDimension, controllerPos, true);
        List<BlockPos> portals = GalStargateAssembly.portalPositions(controllerPos);
        boolean lit = originLevel.getBlockState(portals.getFirst()).is(Blocks.END_GATEWAY);
        if (!lit) {
            for (BlockPos portal : portals) {
                originLevel.setBlockAndUpdate(portal, Blocks.END_GATEWAY.defaultBlockState());
            }
            runtime.stargates().lockPortals(originDimension, portals, true);
        }
        Optional<String> destAddress = runtime.stargates().destination(address);
        Optional<GalStargateNetwork.Endpoint> target = Optional.empty();
        if (destAddress.isPresent()) {
            target = runtime.stargates().travelTarget(destAddress.get(), originDimension, controllerPos);
        }
        if (target.isEmpty()) {
            target = runtime.stargates().travelTarget(address, originDimension, controllerPos);
        }
        if (target.isEmpty()) {
            return lit;
        }
        ServerLevel dest = server.getLevel(dimensionKey(target.get().dimensionId()));
        if (dest == null) {
            return false;
        }
        BlockPos destPos = target.get().controllerPos().east();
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
