package io.github.imazere.gastronomicon.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.world.GastroClimate;
import io.github.imazere.gastronomicon.world.GastroWildHarvestCatalog;
import io.github.imazere.gastronomicon.world.WeightedGastroLoot;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Climate and biome wild drops (upstream {@code WildHarvestListener}). */
@EventBusSubscriber(modid = Gastronomicon.MOD_ID)
public final class GastroWildHarvestGameEvents {
    private static final float BLOCK_CHANCE = 0.15f;
    private static final float MOB_CHANCE = 0.35f;

    private GastroWildHarvestGameEvents() {}

    @SubscribeEvent
    public static void onBreak(BreakBlockEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!(event.getPlayer() instanceof ServerPlayer player)
                || player.gameMode.getGameModeForPlayer() != GameType.SURVIVAL) {
            return;
        }
        BlockState state = event.getState();
        Block block = state.getBlock();
        if (!GastroWildHarvestCatalog.hasBlockLoot(block)) {
            return;
        }
        WeightedGastroLoot table =
                GastroWildHarvestCatalog.blockLoot(block, GastroClimate.of(level, event.getPos()));
        if (table == null) {
            return;
        }
        float fortuneFactor = 1f;
        fortuneFactor += 0.5f * fortuneLevel(player.getMainHandItem());
        if (level.getRandom().nextFloat() > BLOCK_CHANCE * fortuneFactor) {
            return;
        }
        SlimefunItemId pick = table.pick(level.getRandom());
        if (pick != null) {
            drop(level, event.getPos(), pick, 1);
        }
    }

    @SubscribeEvent
    public static void onMobKill(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel level)) {
            return;
        }
        if (entity instanceof ServerPlayer) {
            return;
        }
        EntityType<?> type = entity.getType();
        WeightedGastroLoot table = GastroWildHarvestCatalog.mobLoot(type);
        if (table == null) {
            return;
        }
        LivingEntity killer = event.getSource().getEntity() instanceof LivingEntity le ? le : null;
        float lootingFactor = 1f;
        if (killer != null) {
            lootingFactor += 0.5f * lootingLevel(killer.getMainHandItem());
        }
        if (level.getRandom().nextFloat() > MOB_CHANCE * lootingFactor) {
            return;
        }
        SlimefunItemId pick = table.pick(level.getRandom());
        if (pick != null) {
            ItemStack stack = LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(pick, 1));
            if (!stack.isEmpty()) {
                level.addFreshEntity(
                        new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack));
            }
        }
    }

    private static void drop(ServerLevel level, BlockPos pos, SlimefunItemId id, int count) {
        ItemStack stack = LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(id, count));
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

    private static int lootingLevel(ItemStack tool) {
        ItemEnchantments enchants = tool.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        int max = 0;
        for (var entry : enchants.entrySet()) {
            if (entry.getKey().is(net.minecraft.world.item.enchantment.Enchantments.LOOTING)) {
                max = Math.max(max, entry.getIntValue());
            }
        }
        return max;
    }
}