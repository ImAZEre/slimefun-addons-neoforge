package io.github.imazere.galactifun.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.machines.GalAreaProtectionLogic;
import io.github.imazere.galactifun.machines.GalAreaProtectionProfile;
import java.util.Optional;

import io.github.imazere.galactifun.travel.GalStargateNetwork;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalGameplayGameEvents {
    private static int areaScanCounter;
    private static int doorScanCounter;

    private GalGameplayGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null || event.getServer() == null) {
            return;
        }
        if (++areaScanCounter % 100 == 0) {
            refreshAreaProtections(runtime);
        }
        if (++doorScanCounter % 10 == 0) {
            tickAutomaticDoors(event, runtime);
        }
    }

    private static void refreshAreaProtections(GalactifunRuntime runtime) {
        runtime.protection().clear();
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            var logicOpt = placed.logic();
            if (logicOpt.isEmpty() || !(logicOpt.get() instanceof GalAreaProtectionLogic area)) {
                continue;
            }
            if (area.cycles() <= 0) {
                continue;
            }
            GalAreaProtectionProfile.forKey(area.key())
                    .ifPresent(
                            profile -> {
                                MachineLocation loc = placed.location();
                                if (loc.dimension().isEmpty()
                                        || loc.x().isEmpty()
                                        || loc.y().isEmpty()
                                        || loc.z().isEmpty()) {
                                    return;
                                }
                                BlockPos center =
                                        new BlockPos(
                                                loc.x().getAsInt(),
                                                loc.y().getAsInt(),
                                                loc.z().getAsInt());
                                runtime.protection()
                                        .apply(
                                                loc.dimension().get(),
                                                center,
                                                profile.radius(),
                                                profile.effects(),
                                                profile.sealsOxygen());
                            });
        }
    }

    private static void tickAutomaticDoors(ServerTickEvent.Post event, GalactifunRuntime runtime) {
        var server = event.getServer();
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!Machines.AUTOMATIC_DOOR.equals(placed.itemId())) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (loc.dimension().isEmpty() || loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            ServerLevel level =
                    server.getLevel(
                            net.minecraft.resources.ResourceKey.create(
                                    net.minecraft.core.registries.Registries.DIMENSION,
                                    net.minecraft.resources.Identifier.parse(loc.dimension().get())));
            if (level == null) {
                continue;
            }
            BlockPos origin =
                    new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt());
            boolean playerNear =
                    level.players().stream().anyMatch(p -> p.blockPosition().closerThan(origin, 3.5));
            BlockPos lower = origin.east();
            BlockPos upper = lower.above();
            if (playerNear) {
                openDoor(level, lower, upper, runtime);
            } else {
                closeDoor(level, lower, upper, runtime);
            }
        }
    }

    private static void openDoor(ServerLevel level, BlockPos lower, BlockPos upper, GalactifunRuntime runtime) {
        var state =
                Blocks.IRON_DOOR
                        .defaultBlockState()
                        .setValue(DoorBlock.HALF, DoubleBlockHalf.LOWER)
                        .setValue(DoorBlock.OPEN, true)
                        .setValue(DoorBlock.HINGE, DoorHingeSide.LEFT);
        level.setBlockAndUpdate(lower, state);
        level.setBlockAndUpdate(
                upper,
                state.setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER).setValue(DoorBlock.OPEN, true));
        runtime.automaticDoors().markOpened(lower);
        runtime.automaticDoors().markOpened(upper);
    }

    private static void closeDoor(ServerLevel level, BlockPos lower, BlockPos upper, GalactifunRuntime runtime) {
        if (!runtime.automaticDoors().isManaged(lower)) {
            return;
        }
        level.setBlockAndUpdate(lower, Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(upper, Blocks.AIR.defaultBlockState());
        runtime.automaticDoors().clearAt(lower);
        runtime.automaticDoors().clearAt(upper);
    }

    public static boolean tryStargateDial(
            GalactifunRuntime runtime, ServerPlayer player, String originDimension, BlockPos controllerPos) {
        String address = runtime.stargates().selectedAddress(player.getUUID());
        runtime.stargates().register(address, originDimension, controllerPos, true);
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return false;
        }
        Optional<GalStargateNetwork.Endpoint> target =
                runtime.stargates().travelTarget(address, originDimension, controllerPos);
        if (target.isEmpty()) {
            return false;
        }
        ServerLevel dest =
                server.getLevel(
                        net.minecraft.resources.ResourceKey.create(
                                net.minecraft.core.registries.Registries.DIMENSION,
                                net.minecraft.resources.Identifier.parse(target.get().dimensionId())));
        if (dest == null) {
            return false;
        }
        BlockPos destPos = target.get().controllerPos().above();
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