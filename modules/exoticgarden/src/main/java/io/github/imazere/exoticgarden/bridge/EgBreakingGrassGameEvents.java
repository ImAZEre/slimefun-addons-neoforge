package io.github.imazere.exoticgarden.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.world.EgBreakingGrassLoot;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Survival grass breaks roll upstream {@code breaking_grass} loot (bushes, saplings, grass seeds). */
@EventBusSubscriber(modid = ExoticGarden.MOD_ID)
public final class EgBreakingGrassGameEvents {
    private static final float BREAK_CHANCE = 0.15f;

    private EgBreakingGrassGameEvents() {}

    @SubscribeEvent
    public static void onBreakGrass(BreakBlockEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!(event.getPlayer() instanceof ServerPlayer player)
                || player.gameMode.getGameModeForPlayer() != GameType.SURVIVAL) {
            return;
        }
        BlockState state = event.getState();
        Block block = state.getBlock();
        if (!EgBreakingGrassLoot.isGrassBlock(block)) {
            return;
        }
        float fortuneFactor = 1f + 0.5f * fortuneLevel(player.getMainHandItem());
        if (level.getRandom().nextFloat() > BREAK_CHANCE * fortuneFactor) {
            return;
        }
        SlimefunItemId pick = EgBreakingGrassLoot.table().pick(level.getRandom());
        if (pick != null) {
            drop(level, event.getPos(), pick, 1);
        }
    }

    private static void drop(ServerLevel level, BlockPos pos, SlimefunItemId id, int count) {
        ItemStack stack =
                LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(id, count));
        if (stack.isEmpty()) {
            return;
        }
        level.addFreshEntity(
                new ItemEntity(
                        level,
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        stack));
    }

    private static int fortuneLevel(ItemStack tool) {
        ItemEnchantments enchants = tool.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        int max = 0;
        for (var entry : enchants.entrySet()) {
            if (entry.getKey().is(net.minecraft.world.item.enchantment.Enchantments.FORTUNE)) {
                max = Math.max(max, entry.getIntValue());
            }
        }
        return max;
    }
}