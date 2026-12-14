package io.github.imazere.galactifun.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.machines.GalForcefieldGeneratorLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalMachineGameEvents {
    private GalMachineGameEvents() {}

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BlockPos pos = event.getPos();
        if (!isForcefield(level.getBlockState(pos))) {
            return;
        }
        level.getServer().execute(() -> activateForcefield(level, pos));
    }

    static void activateForcefield(ServerLevel level, BlockPos pos) {
        String dimension = level.dimension().identifier().toString();
        MachineLocation location = MachineLocation.of(dimension, pos.getX(), pos.getY(), pos.getZ());
        PlacedMachine placed = Slimefun.api().worldMachines().get(location).orElse(null);
        if (placed == null) {
            return;
        }
        placed.logic()
                .filter(GalForcefieldGeneratorLogic.class::isInstance)
                .map(GalForcefieldGeneratorLogic.class::cast)
                .ifPresent(logic -> logic.activateOnPlace(level));
    }

    private static boolean isForcefield(BlockState state) {
        if (!(state.getBlock() instanceof MachineBlock machineBlock)) {
            return false;
        }
        return Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR.equals(machineBlock.slimefunId());
    }
}