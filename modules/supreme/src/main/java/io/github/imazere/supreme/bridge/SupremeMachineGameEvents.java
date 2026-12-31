package io.github.imazere.supreme.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/**
 * Survival machine placement hook — {@link io.github.imazere.slimefun.bridge.machine.MachineBlockEntity}
 * attaches {@link io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView} on load.
 */
@EventBusSubscriber(modid = Supreme.MOD_ID)
public final class SupremeMachineGameEvents {
    private SupremeMachineGameEvents() {}

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getLevel() instanceof ServerLevel)) {
            return;
        }
        BlockState state = event.getPlacedBlock();
        if (state.getBlock() instanceof MachineBlock
                && event.getLevel().getBlockEntity(event.getPos()) instanceof MachineBlockEntity machine) {
            machine.ensureAttached();
        }
    }
}