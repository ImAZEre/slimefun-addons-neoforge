package io.github.imazere.extratools.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.tools.ExtraToolsToolBehaviors;
import io.github.imazere.extratools.tools.HammerLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import net.minecraft.core.registries.BuiltInRegistries;

/**
 * NeoForge hammer pulverize FX (upstream {@code Hammer} drops alternate blocks).
 *
 * <p>Runs before the core addon break bridge so canceled breaks still remove the block and spawn the
 * mapped drop.
 */
@EventBusSubscriber(modid = ExtraTools.MOD_ID)
public final class ExtraToolsHammerGameEvents {
    private ExtraToolsHammerGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onBreakBlock(BreakBlockEvent event) {
        LevelAccessor level = event.getLevel();
        if (level.isClientSide() || !(level instanceof ServerLevel serverLevel)) {
            return;
        }
        Player player = event.getPlayer();
        ItemStack tool = player.getMainHandItem();
        Optional<SlimefunItemId> toolId = LogicalItemStackBridge.fromItemStack(tool).slimefunId();
        if (toolId.isEmpty() || !Materials.HAMMER.equals(toolId.get())) {
            return;
        }

        GuideIndex guide;
        IngredientCatalog catalog;
        try {
            guide = Slimefun.api().guide();
            catalog = Slimefun.api().catalog();
        } catch (IllegalStateException ignored) {
            return;
        }
        if (!guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), Materials.HAMMER)) {
            return;
        }

        BlockState state = event.getState();
        String blockId = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        SlimefunItemId ironDust = catalogId(catalog, "iron_dust");
        SlimefunItemId copperDust = catalogId(catalog, "copper_dust");
        Optional<LogicalItemStack> drop =
                HammerLogic.pulverizeDrop(blockId, goldDust, ironDust, copperDust);
        if (drop.isEmpty()) {
            return;
        }

        BlockPos pos = event.getPos();
        serverLevel.destroyBlock(pos, false);
        ItemStack stack = LogicalItemStackBridge.toItemStack(drop.get());
        if (!stack.isEmpty()) {
            if (!player.getInventory().add(stack)) {
                player.drop(stack, false, Prediction.PREDICTED);
            }
        }
        ExtraToolsToolBehaviors.HAMMER_PULVERIZES.incrementAndGet();
        event.setCanceled(true);
        event.setNotifyClient(true);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}