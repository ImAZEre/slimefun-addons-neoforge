package io.github.imazere.fluffymachines.bridge;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.tools.FluffyToolBehaviors;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** World FX for FluffyMachines tools previously limited to counters in {@link FluffyToolBehaviors}. */
@EventBusSubscriber(modid = FluffyMachines.MOD_ID)
public final class FluffyToolGameEvents {
    private static final ThreadLocal<Boolean> BREAKING = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private static final List<String> LUMBER_LOGS =
            List.of(
                    "minecraft:oak_log",
                    "minecraft:spruce_log",
                    "minecraft:birch_log",
                    "minecraft:jungle_log",
                    "minecraft:acacia_log",
                    "minecraft:dark_oak_log",
                    "minecraft:mangrove_log",
                    "minecraft:cherry_log");

    private FluffyToolGameEvents() {}

    @SubscribeEvent
    public static void onBreak(BreakBlockEvent event) {
        if (Boolean.TRUE.equals(BREAKING.get()) || event.getLevel().isClientSide()) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel serverLevel)) {
            return;
        }
        var player = event.getPlayer();
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        ItemStack tool = player.getMainHandItem();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(tool).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        GuideIndex guide = Slimefun.api().guide();
        BlockPos origin = event.getPos();
        if (ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE.equals(id.get())
                || ToolsAndMisc.UPGRADED_EXPLOSIVE_SHOVEL.equals(id.get())) {
            if (!guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), id.get())) {
                return;
            }
            explodeArea(serverLevel, serverPlayer, origin, id.get().equals(ToolsAndMisc.UPGRADED_EXPLOSIVE_SHOVEL));
            FluffyToolBehaviors.EXPLOSIVE_BREAKS.incrementAndGet();
        } else if (ToolsAndMisc.UPGRADED_LUMBER_AXE.equals(id.get())) {
            if (!guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), id.get())) {
                return;
            }
            breakLogCluster(serverLevel, serverPlayer, origin, BuiltInRegistries.BLOCK.getKey(event.getState().getBlock()).toString());
            FluffyToolBehaviors.LUMBER_BREAKS.incrementAndGet();
        } else if (ToolsAndMisc.SCYTHE.equals(id.get())) {
            if (!guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), id.get())) {
                return;
            }
            harvestMatureCrop(serverLevel, event.getState(), origin);
            FluffyToolBehaviors.SCYTHE_HARVESTS.incrementAndGet();
        }
    }

    @SubscribeEvent
    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack held = event.getItemStack();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (ToolsAndMisc.WATERING_CAN.equals(id.get())) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof CropBlock crop && crop.isMaxAge(state)) {
                return;
            }
            if (state.getBlock() instanceof CropBlock crop) {
                level.setBlockAndUpdate(pos, crop.getStateForAge(crop.getMaxAge()));
                event.setCanceled(true);
            }
        } else if (isElevatorPlate(pos, level)) {
            double dy = player.isShiftKeyDown() ? -3 : 3;
            player.teleportTo(player.getX(), player.getY() + dy, player.getZ());
            FluffyToolBehaviors.ELEVATOR_USES.incrementAndGet();
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        if (id.isEmpty() || !ToolsAndMisc.HELICOPTER_HAT.equals(id.get())) {
            return;
        }
        player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 8 * 20, 0));
        player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 3 * 20, 1));
        FluffyToolBehaviors.HELICOPTER_USES.incrementAndGet();
    }

    private static boolean isElevatorPlate(BlockPos pos, Level level) {
        try {
            return FluffyMachines.getInstance()
                    .itemBridge()
                    .get(Machines.ALTERNATE_ELEVATOR_PLATE)
                    .flatMap(b -> b.block())
                    .map(block -> block.get().equals(level.getBlockState(pos).getBlock()))
                    .orElse(false);
        } catch (IllegalStateException ignored) {
            return false;
        }
    }

    private static void explodeArea(ServerLevel level, ServerPlayer player, BlockPos origin, boolean shovel) {
        int radius = shovel ? 1 : 1;
        BREAKING.set(Boolean.TRUE);
        try {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        if (dx == 0 && dy == 0 && dz == 0) {
                            continue;
                        }
                        BlockPos at = origin.offset(dx, dy, dz);
                        BlockState state = level.getBlockState(at);
                        if (state.isAir() || state.getDestroySpeed(level, at) < 0) {
                            continue;
                        }
                        if (shovel && !isDiggableShovel(state)) {
                            continue;
                        }
                        if (!shovel && !isDiggablePick(state)) {
                            continue;
                        }
                        level.destroyBlock(at, true, player);
                    }
                }
            }
        } finally {
            BREAKING.set(Boolean.FALSE);
        }
    }

    private static void breakLogCluster(ServerLevel level, ServerPlayer player, BlockPos origin, String blockId) {
        if (!LUMBER_LOGS.contains(blockId)) {
            return;
        }
        BREAKING.set(Boolean.TRUE);
        try {
            for (int dx = -6; dx <= 6; dx++) {
                for (int dy = -6; dy <= 12; dy++) {
                    for (int dz = -6; dz <= 6; dz++) {
                        BlockPos at = origin.offset(dx, dy, dz);
                        String id = BuiltInRegistries.BLOCK.getKey(level.getBlockState(at).getBlock()).toString();
                        if (LUMBER_LOGS.contains(id)) {
                            level.destroyBlock(at, true, player);
                        }
                    }
                }
            }
        } finally {
            BREAKING.set(Boolean.FALSE);
        }
    }

    private static void harvestMatureCrop(ServerLevel level, BlockState state, BlockPos pos) {
        if (!(state.getBlock() instanceof CropBlock crop)) {
            return;
        }
        if (!crop.isMaxAge(state)) {
            return;
        }
        Block.getDrops(state, level, pos, null).forEach(stack -> Block.popResource(level, pos, stack));
        level.setBlockAndUpdate(pos, crop.getStateForAge(0));
    }

    private static boolean isDiggablePick(BlockState state) {
        Block block = state.getBlock();
        return block == Blocks.STONE
                || block == Blocks.COBBLESTONE
                || block == Blocks.DEEPSLATE
                || block == Blocks.COBBLED_DEEPSLATE
                || state.is(Blocks.DIRT)
                || block == Blocks.NETHERRACK;
    }

    private static boolean isDiggableShovel(BlockState state) {
        return state.is(Blocks.DIRT) || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.SAND);
    }
}