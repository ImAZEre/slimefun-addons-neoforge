package io.github.imazere.dynatech.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.tools.DynaToolBehaviors;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** World FX for DynaTech handhelds that were previously counter-only in {@link DynaToolBehaviors}. */
@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaToolGameEvents {
    private static final int EFFECT_SECONDS = 30;

    private DynaToolGameEvents() {}

    @SubscribeEvent
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<io.github.imazere.slimefun.api.item.SlimefunItemId> id =
                LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        boolean handled =
                switch (id.get().path()) {
                    case "angel_gem" -> toggleAngelGem(player);
                    case "electrical_stimulator" -> applyStimulator(player);
                    case "picnic_basket", "soul_bound_picnic_basket" -> feedPicnic(player);
                    case "item_band_haste" -> applyBand(player, MobEffects.HASTE, 1);
                    case "item_band_health" -> applyBand(player, MobEffects.REGENERATION, 0);
                    case "wither_skeleton_golem" -> false;
                    default -> false;
                };
        if (handled) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onWitherGolemBuild(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Level level = event.getLevel();
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        if (!event.getItemStack().is(Items.CARVED_PUMPKIN)) {
            return;
        }
        BlockPos pumpkin = event.getPos();
        BlockPos golem = pumpkin.below();
        BlockPos blackstone = golem.below();
        if (!level.getBlockState(blackstone).is(Blocks.POLISHED_BLACKSTONE)) {
            return;
        }
        if (!isWitherGolemBlock(golem, level)) {
            return;
        }
        EntityType<?> type =
                BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse("minecraft:wither_skeleton"));
        if (type == null) {
            return;
        }
        Entity skeleton = type.create(serverLevel, EntitySpawnReason.SPAWN_ITEM_USE);
        if (skeleton == null) {
            return;
        }
        skeleton.snapTo(golem.getX() + 0.5, golem.getY() + 0.5, golem.getZ() + 0.5, 0, 0);
        serverLevel.addFreshEntity(skeleton);
        serverLevel.removeBlock(pumpkin, false);
        serverLevel.removeBlock(golem, false);
        serverLevel.removeBlock(blackstone, false);
        if (!player.getAbilities().instabuild) {
            event.getItemStack().shrink(1);
        }
        io.github.imazere.dynatech.multiblock.WitherGolemMultiblock.SPAWNS.incrementAndGet();
        event.setCanceled(true);
    }

    private static boolean toggleAngelGem(ServerPlayer player) {
        DynaToolBehaviors.ANGEL_GEM_USES.incrementAndGet();
        var abilities = player.getAbilities();
        if (abilities.mayfly) {
            abilities.mayfly = false;
            abilities.flying = false;
        } else {
            abilities.mayfly = true;
        }
        player.onUpdateAbilities();
        return true;
    }

    private static boolean applyStimulator(ServerPlayer player) {
        DynaToolBehaviors.STIMULATOR_USES.incrementAndGet();
        player.addEffect(new MobEffectInstance(MobEffects.SPEED, EFFECT_SECONDS * 20, 1));
        player.addEffect(new MobEffectInstance(MobEffects.HASTE, EFFECT_SECONDS * 20, 2));
        return true;
    }

    private static boolean feedPicnic(ServerPlayer player) {
        DynaToolBehaviors.PICNIC_USES.incrementAndGet();
        player.getFoodData().eat(8, 0.6f);
        return true;
    }

    private static boolean isWitherGolemBlock(BlockPos pos, Level level) {
        try {
            return DynaTech.getInstance()
                    .itemBridge()
                    .get(Tools.WITHER_SKELETON_GOLEM)
                    .flatMap(binding -> binding.block())
                    .map(deferred -> deferred.get().equals(level.getBlockState(pos).getBlock()))
                    .orElse(false);
        } catch (IllegalStateException ignored) {
            return false;
        }
    }

    private static boolean applyBand(ServerPlayer player, net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect, int amplifier) {
        DynaToolBehaviors.BAND_USES.incrementAndGet();
        player.addEffect(new MobEffectInstance(effect, EFFECT_SECONDS * 20, amplifier, true, true));
        return true;
    }
}