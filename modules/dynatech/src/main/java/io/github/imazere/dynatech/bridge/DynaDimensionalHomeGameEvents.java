package io.github.imazere.dynatech.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.tools.DynaDimensionalHomeState;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaDimensionalHomeGameEvents {
    private DynaDimensionalHomeGameEvents() {}

    @SubscribeEvent
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<io.github.imazere.slimefun.api.item.SlimefunItemId> id =
                LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty() || !Tools.DIMENSIONAL_HOME.equals(id.get())) {
            return;
        }
        DynaDimensionalHomeState state = runtime.dimensionalHome();
        int chunk = state.chunkId(player.getUUID());
        if (chunk <= 0) {
            chunk = state.assignChunk(player.getUUID());
        }
        if (state.toggleHome(player.getUUID())) {
            state.rememberReturn(
                    player.getUUID(),
                    new DynaDimensionalHomeState.ReturnPosition(
                            player.level().dimension().identifier().toString(),
                            player.getX(),
                            player.getY(),
                            player.getZ()));
            player.teleportTo(state.homeX(chunk), 65, 8);
        } else {
            state.returnPosition(player.getUUID())
                    .ifPresent(
                            pos ->
                                    player.teleportTo(pos.x(), pos.y(), pos.z()));
        }
        event.setCanceled(true);
    }
}