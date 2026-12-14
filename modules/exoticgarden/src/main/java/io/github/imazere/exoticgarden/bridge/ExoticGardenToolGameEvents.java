package io.github.imazere.exoticgarden.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.harvest.ExoticHarvestProducts;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.world.ExoticObtainability;
import io.github.imazere.exoticgarden.machines.BushGrowthLogic;
import io.github.imazere.exoticgarden.machines.SaplingGrowthLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** World FX for ExoticGarden crook, grass seeds, bush harvest, and sapling bonemeal-style growth. */
@EventBusSubscriber(modid = ExoticGarden.MOD_ID)
public final class ExoticGardenToolGameEvents {
    private ExoticGardenToolGameEvents() {}

    @SubscribeEvent
    public static void onCrookBreak(BreakBlockEvent event) {
        if (event.getLevel().isClientSide() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        var player = event.getPlayer();
        if (player == null) {
            return;
        }
        Optional<SlimefunItemId> tool =
                LogicalItemStackBridge.fromItemStack(player.getMainHandItem()).slimefunId();
        if (tool.isEmpty() || !Tools.CROOK.equals(tool.get())) {
            return;
        }
        var state = event.getState();
        if (state.getBlock() instanceof LeavesBlock) {
            if (level.getRandom().nextFloat() < 0.35f) {
                BlockPos pos = event.getPos();
                Block.popResource(level, pos, new ItemStack(Items.APPLE));
            }
        }
    }

    @SubscribeEvent
    public static void onGrassSeeds(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack held = event.getItemStack();
        if (LogicalItemStackBridge.fromItemStack(held).slimefunId().filter(Tools.GRASS_SEEDS::equals).isEmpty()) {
            return;
        }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (level.getBlockState(pos).is(Blocks.DIRT)) {
            level.setBlockAndUpdate(pos, Blocks.GRASS_BLOCK.defaultBlockState());
            if (!player.getAbilities().instabuild) {
                held.shrink(1);
            }
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onMagicalPlantHarvest(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        SlimefunItemId blockId =
                EgBoundBlockIds.fromState(event.getLevel().getBlockState(event.getPos())).orElse(null);
        if (blockId == null || !MagicalPlants.ALL_PLANTS.contains(blockId)) {
            return;
        }
        SlimefunApi api = Slimefun.api();
        if (!api.guide()
                .progress()
                .of(player.getUUID())
                .canAccessItem(api.guide().researches(), blockId)) {
            return;
        }
        Optional<SlimefunItemId> essence = ExoticObtainability.essenceForPlant(blockId);
        if (essence.isEmpty()) {
            return;
        }
        giveSlimefunItem(player, essence.get());
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onMagicalPlantBreak(BreakBlockEvent event) {
        if (event.getLevel().isClientSide() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        var player = event.getPlayer();
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        SlimefunItemId blockId = EgBoundBlockIds.fromState(event.getState()).orElse(null);
        if (blockId == null || !MagicalPlants.ALL_PLANTS.contains(blockId)) {
            return;
        }
        SlimefunApi api = Slimefun.api();
        if (!api.guide()
                .progress()
                .of(serverPlayer.getUUID())
                .canAccessItem(api.guide().researches(), blockId)) {
            return;
        }
        ExoticObtainability.essenceForPlant(blockId).ifPresent(essence -> giveSlimefunItem(serverPlayer, essence));
    }

    @SubscribeEvent
    public static void onBushHarvest(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        SlimefunApi api = Slimefun.api();
        MachineLocation loc =
                MachineLocation.of(
                        ((ServerLevel) player.level()).dimension().identifier().toString(),
                        event.getPos().getX(),
                        event.getPos().getY(),
                        event.getPos().getZ());
        Optional<PlacedMachine> placed = api.worldMachines().get(loc);
        if (placed.isEmpty()) {
            return;
        }
        Optional<TickingMachine> logic = placed.get().logic();
        if (logic.isEmpty() || !(logic.get() instanceof BushGrowthLogic bush)) {
            return;
        }
        if (!bush.consumeHarvest()) {
            return;
        }
        SlimefunItemId bushId = bush.bushId();
        Optional<SlimefunItemId> crop = ExoticHarvestProducts.cropForBush(bushId);
        if (crop.isEmpty()) {
            return;
        }
        giveSlimefunItem(player, crop.get());
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onSaplingBonemeal(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!event.getItemStack().is(Items.BONE_MEAL)) {
            return;
        }
        SlimefunApi api = Slimefun.api();
        BlockPos pos = event.getPos();
        MachineLocation loc =
                MachineLocation.of(
                        ((ServerLevel) player.level()).dimension().identifier().toString(), pos.getX(), pos.getY(), pos.getZ());
        Optional<TickingMachine> logic = api.worldMachines().get(loc).flatMap(PlacedMachine::logic);
        if (logic.isEmpty() || !(logic.get() instanceof SaplingGrowthLogic sapling)) {
            return;
        }
        for (int i = 0; i < SaplingGrowthLogic.TICKS_PER_TREE; i++) {
            sapling.tick();
        }
        if (!player.getAbilities().instabuild) {
            event.getItemStack().shrink(1);
        }
        event.setCanceled(true);
    }

    private static void giveSlimefunItem(ServerPlayer player, SlimefunItemId id) {
        MinecraftItemBridge bridge;
        try {
            bridge = ExoticGarden.getInstance().itemBridge();
        } catch (IllegalStateException ignored) {
            return;
        }
        ItemStack stack = bridge.get(id).map(b -> new ItemStack(b.item().get())).orElse(ItemStack.EMPTY);
        if (stack.isEmpty()) {
            return;
        }
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false, Prediction.PREDICTED);
        }
    }
}