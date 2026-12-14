package io.github.imazere.fastmachines.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.fastmachines.machines.StackedAncientPedestalLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Upstream stacked ancient pedestal: one use converts the item into four ancient pedestals. */
@EventBusSubscriber(modid = FastMachines.MOD_ID)
public final class FastMachinesStackedPedestalGameEvents {
    private static final int OUTPUT_COUNT = 4;

    private FastMachinesStackedPedestalGameEvents() {}

    @SubscribeEvent
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack held = event.getItemStack();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (id.isEmpty() || !UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL.equals(id.get())) {
            return;
        }
        if (!Slimefun.api()
                .guide()
                .progress()
                .of(player.getUUID())
                .canAccessItem(
                        Slimefun.api().guide().researches(),
                        UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL)) {
            return;
        }
        MinecraftItemBridge bridge;
        IngredientCatalog catalog;
        try {
            bridge = FastMachines.getInstance().itemBridge();
            catalog = Slimefun.api().catalog();
        } catch (IllegalStateException ignored) {
            return;
        }
        SlimefunItemId ancient =
                catalog.get(SlimefunItemId.parse("slimefun:ancient_pedestal"))
                        .orElseThrow()
                        .id();
        ItemStack output =
                bridge.get(ancient).map(b -> new ItemStack(b.item().get(), OUTPUT_COUNT)).orElse(ItemStack.EMPTY);
        if (output.isEmpty()) {
            return;
        }
        held.shrink(1);
        if (!player.getInventory().add(output)) {
            player.drop(output, false, Prediction.PREDICTED);
        }
        StackedAncientPedestalLogic.onUse();
        event.setCanceled(true);
    }
}