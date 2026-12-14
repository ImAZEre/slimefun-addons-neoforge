package io.github.imazere.gastronomicon.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.util.Prediction;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.crops.CropGrowthTracker;
import io.github.imazere.gastronomicon.crops.GastroCropCatalog;
import io.github.imazere.gastronomicon.crops.GastroCropHarvestDrops;
import io.github.imazere.gastronomicon.crops.GastroHarvestMath;
import io.github.imazere.gastronomicon.food.GastroEatContainers;
import io.github.imazere.gastronomicon.food.GastroProficiency;
import io.github.imazere.gastronomicon.food.GastroUpstreamFoodEffects;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.GastroStationCrafterStore;
import io.github.imazere.gastronomicon.machines.GastroTrapCollect;
import io.github.imazere.gastronomicon.machines.GastroWorkstationIds;
import io.github.imazere.gastronomicon.machines.MultiStoveTemperatureStore;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** In-world food eat, crop harvest, and seed planting (not logical-only listeners). */
@EventBusSubscriber(modid = Gastronomicon.MOD_ID)
public final class GastroGameEvents {
    private GastroGameEvents() {}

    @SubscribeEvent
    public static void onEatItem(PlayerInteractEvent.RightClickItem event) {
        Level level = event.getLevel();
        if (level.isClientSide()) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<SlimefunItemId> id = slimefunId(stack);
        if (id.isEmpty()) {
            return;
        }
        Optional<FoodComponent> food = Slimefun.api().foods().get(id.get());
        if (food.isEmpty()) {
            return;
        }
        if (!player.getFoodData().needsFood() && !food.get().alwaysEdible()) {
            return;
        }
        applyFood(player, food.get(), id.get());
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        returnContainer(player, id.get());
        player.playSound(SoundEvents.PLAYER_BURP, 1.0f, player.getRandom().nextFloat() * 0.1f + 0.9f);
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide() || !(level instanceof ServerLevel server)) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        BlockPos pos = event.getPos();
        BlockState clicked = level.getBlockState(pos);
        Optional<SlimefunItemId> blockSf = slimefunIdFromBlock(clicked);
        String dimension = level.dimension().identifier().toString();
        MachineLocation machineLoc = MachineLocation.of(dimension, pos.getX(), pos.getY(), pos.getZ());
        blockSf.filter(GastroWorkstationIds::isStation)
                .ifPresent(id -> GastroStationCrafterStore.touch(machineLoc, player.getUUID()));
        if (blockSf.filter(id -> id.equals(Machines.MULTI_STOVE)).isPresent() && player.isSecondaryUseActive()) {
            MultiStoveTemperatureStore.cycle(machineLoc);
            event.setCanceled(true);
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<SlimefunItemId> held = slimefunId(stack);
        if (held.isEmpty()) {
            blockSf.filter(GastroWorkstationIds::isPassiveCollect)
                    .ifPresent(
                            id -> Slimefun.api()
                                    .menus()
                                    .get(machineLoc)
                                    .ifPresent(
                                            menu -> {
                                                if (GastroTrapCollect.collectToPlayer(player, menu) > 0) {
                                                    event.setCanceled(true);
                                                }
                                            }));
            return;
        }
        if (GastroCropCatalog.isCropProductOnly(held.get())) {
            event.setCanceled(true);
            return;
        }
        BlockPos target = clicked.is(Blocks.FARMLAND) ? pos.above() : pos;

        if (GastroCropCatalog.isPlantable(held.get())) {
            GastroCropCatalog.Spec spec = GastroCropCatalog.spec(held.get()).orElseThrow();
            boolean dirtOk = spec.kind() == GastroCropCatalog.Kind.SAPLING
                    || spec.kind() == GastroCropCatalog.Kind.VINE;
            boolean soilOk = level.getBlockState(target.below()).is(Blocks.FARMLAND)
                    || (dirtOk && (level.getBlockState(target.below()).is(Blocks.DIRT)
                            || level.getBlockState(target.below()).is(Blocks.GRASS_BLOCK)));
            if (!level.getBlockState(target).isAir() || !soilOk) {
                return;
            }
            if (server.getMaxLocalRawBrightness(target) < CropGrowthTracker.MIN_LIGHT) {
                return;
            }
            if (!placeSlimefunBlock(server, target, spec.plantBlock())) {
                return;
            }
            CropGrowthTracker.registerPlanted(
                    MachineLocation.of(
                            level.dimension().identifier().toString(), target.getX(), target.getY(), target.getZ()),
                    held.get());
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            event.setCanceled(true);
            return;
        }

        if (isSickle(held.get()) && blockSf.filter(GastroCropCatalog::isPlantBlock).isPresent()) {
            harvestCrop(server, player, pos, blockSf.get());
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onBreakCrop(BreakBlockEvent event) {
        if (!(event.getLevel() instanceof ServerLevel server) || event.getLevel().isClientSide()) {
            return;
        }
        if (!(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }
        Optional<SlimefunItemId> blockSf = slimefunIdFromBlock(event.getState());
        if (blockSf.filter(GastroCropCatalog::isPlantBlock).isEmpty()) {
            return;
        }
        harvestCrop(server, player, event.getPos(), blockSf.get());
        event.setCanceled(true);
        event.setNotifyClient(true);
    }

    private static void harvestCrop(ServerLevel level, ServerPlayer player, BlockPos pos, SlimefunItemId crop) {
        MachineLocation plant =
                MachineLocation.of(level.dimension().identifier().toString(), pos.getX(), pos.getY(), pos.getZ());
        boolean mature = CropGrowthTracker.isMature(plant);
        SlimefunItemId seed = CropGrowthTracker.seedAt(plant).orElse(crop);
        int count =
                GastroHarvestMath.cropDropCount(player.getMainHandItem(), 1 + level.getRandom().nextInt(2), mature);
        for (GastroCropHarvestDrops.Drop drop :
                GastroCropHarvestDrops.harvestDrops(seed, crop, count, mature)) {
            dropSlimefunStack(level, pos, drop.id(), drop.count());
        }
        CropGrowthTracker.clear(plant);
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        if (!player.getAbilities().instabuild
                && slimefunId(player.getMainHandItem()).filter(GastroGameEvents::isSickle).isPresent()) {
            player.getMainHandItem()
                    .hurtAndBreak(1, player, net.minecraft.world.entity.EquipmentSlot.MAINHAND);
        }
    }

    private static void applyFood(Player player, FoodComponent component, SlimefunItemId id) {
        boolean perfect = GastroProficiency.isPerfectTier(player.getUUID(), id);
        int nutrition = component.nutrition();
        float saturation = component.saturation();
        if (perfect) {
            nutrition = (int) Math.ceil(nutrition * 1.2);
            saturation = (float) (saturation * 1.2);
        }
        GastroProficiency.recordEat(player.getUUID(), id);
        FoodData data = player.getFoodData();
        data.setFoodLevel(Mth.clamp(data.getFoodLevel() + nutrition, 0, 20));
        data.setSaturation(Mth.clamp(data.getSaturationLevel() + saturation, 0.0F, data.getFoodLevel()));
        for (FoodEffect effect : component.effects()) {
            if (player.getRandom().nextFloat() > effect.chance()) {
                continue;
            }
            int effectDuration = effect.durationTicks();
            int effectAmp = effect.amplifier();
            if (perfect) {
                effectDuration = (int) Math.ceil(effectDuration * 1.2);
                effectAmp = effectAmp + 1;
            }
            final int durationTicks = effectDuration;
            final int amplifier = effectAmp;
            Optional<Holder.Reference<MobEffect>> holder =
                    BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(effect.potionId()));
            holder.ifPresent(h -> player.addEffect(new MobEffectInstance(h, durationTicks, amplifier)));
        }
        GastroUpstreamFoodEffects.applyExtras(player, id);
        if (perfect) {
            player.heal(1.0f);
        }
    }

    static void returnContainer(Player player, SlimefunItemId food) {
        GastroEatContainers.container(food).ifPresent(container -> {
            ItemStack returned = LogicalItemStackBridge.toItemStack(container);
            if (returned.isEmpty()) {
                return;
            }
            if (!player.getInventory().add(returned)) {
                player.drop(returned, false, Prediction.PREDICTED);
            }
        });
    }

    private static void dropSlimefunStack(ServerLevel level, BlockPos pos, SlimefunItemId id, int count) {
        ItemStack drop = LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(id, count));
        if (drop.isEmpty()) {
            return;
        }
        Vec3 at = Vec3.atBottomCenterOf(pos);
        level.addFreshEntity(new ItemEntity(level, at.x, at.y, at.z, drop));
    }

    private static boolean placeSlimefunBlock(ServerLevel level, BlockPos pos, SlimefunItemId plant) {
        ItemStack stack = LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(plant, 1));
        if (!(stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem)) {
            return false;
        }
        BlockState state = blockItem.getBlock().defaultBlockState();
        if (!state.canSurvive(level, pos)) {
            return false;
        }
        return level.setBlock(pos, state, 3);
    }

    private static boolean isSickle(SlimefunItemId id) {
        return id.equals(Tools.WOODEN_SICKLE) || id.equals(Tools.STEEL_SICKLE) || id.equals(Tools.REINFORCED_SICKLE);
    }

    private static Optional<SlimefunItemId> slimefunId(ItemStack stack) {
        if (stack.isEmpty()) {
            return Optional.empty();
        }
        return LogicalItemStackBridge.fromItemStack(stack).slimefunId();
    }

    private static Optional<SlimefunItemId> slimefunIdFromBlock(BlockState state) {
        if (state.isAir()) {
            return Optional.empty();
        }
        Identifier key = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        SlimefunItemId candidate = new SlimefunItemId(key.getNamespace(), key.getPath());
        try {
            if (Gastronomicon.getInstance().itemBridge().isBound(candidate)) {
                return Optional.of(candidate);
            }
        } catch (IllegalStateException ignored) {
            return Optional.empty();
        }
        return Optional.empty();
    }
}