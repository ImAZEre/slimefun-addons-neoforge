package io.github.imazere.foxymachines.bridge;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.tools.FoxyToolBehaviors;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.registry.ModDataComponents;

/** World FX for FoxyMachines gear/tools that previously only incremented parity counters. */
@EventBusSubscriber(modid = FoxyMachines.MOD_ID)
public final class FoxyToolGameEvents {
    private static final float WIND_STAFF_KNOCKBACK = 2.5f;
    private static final float FIRE_STAFF_CHARGE = 100f;
    private static final float FIRE_STAFF_II_CHARGE = 200f;

    private FoxyToolGameEvents() {}

    @SubscribeEvent
    public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack stack = event.getItemStack();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        GuideIndex guide = Slimefun.api().guide();
        switch (id.get().path()) {
            case "electric_wind_staff" -> {
                if (!drainCharge(stack, FIRE_STAFF_CHARGE)) {
                    return;
                }
                Vec3 look = player.getLookAngle();
                player.push(look.x * WIND_STAFF_KNOCKBACK, 0.35, look.z * WIND_STAFF_KNOCKBACK);
                FoxyToolBehaviors.STAFF_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "electric_fire_staff" -> {
                if (!drainCharge(stack, FIRE_STAFF_CHARGE)) {
                    return;
                }
                player.setRemainingFireTicks(5 * 20);
                spawnFlames((ServerLevel) player.level(), player.position());
                FoxyToolBehaviors.STAFF_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "electric_fire_staff_ii" -> {
                if (!drainCharge(stack, FIRE_STAFF_II_CHARGE)) {
                    return;
                }
                player.setRemainingFireTicks(8 * 20);
                spawnFlames((ServerLevel) player.level(), player.position());
                FoxyToolBehaviors.STAFF_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "healing_bow" -> {
                player.heal(6f);
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 5 * 20, 1));
                FoxyToolBehaviors.STAFF_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "acri_arcum" -> {
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 10 * 20, 1));
                FoxyToolBehaviors.STAFF_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "celestial_sword" -> {
                if (guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), Gear.CELESTIAL_SWORD)) {
                    player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0));
                    event.setCanceled(true);
                }
            }
            default -> {}
        }
    }

    @SubscribeEvent
    public static void onBreakBerry(BreakBlockEvent event) {
        if (event.getLevel().isClientSide() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        var player = event.getPlayer();
        if (player == null) {
            return;
        }
        Optional<SlimefunItemId> tool =
                LogicalItemStackBridge.fromItemStack(player.getMainHandItem()).slimefunId();
        if (tool.isEmpty() || !Tools.BERRY_BUSH_TRIMMER.equals(tool.get())) {
            return;
        }
        GuideIndex guide = Slimefun.api().guide();
        if (!guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), Tools.BERRY_BUSH_TRIMMER)) {
            return;
        }
        BlockState state = event.getState();
        if (state.getBlock() instanceof SweetBerryBushBlock bush) {
            int age = state.getValue(SweetBerryBushBlock.AGE);
            if (age > 1) {
                level.setBlockAndUpdate(event.getPos(), state.setValue(SweetBerryBushBlock.AGE, 1));
                FoxyToolBehaviors.BERRY_TRIMS.incrementAndGet();
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onRailUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (!isBoostedRail(pos, level)) {
            return;
        }
        var boost = player.getLookAngle().scale(0.8);
        var box = new net.minecraft.world.phys.AABB(pos).inflate(2);
        for (net.minecraft.world.entity.Entity entity : level.getEntities(null, box)) {
            if (net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE
                    .getKey(entity.getType())
                    .getPath()
                    .contains("minecart")) {
                entity.setDeltaMovement(entity.getDeltaMovement().add(boost));
            }
        }
        FoxyToolBehaviors.RAIL_BOOSTS.incrementAndGet();
        event.setCanceled(true);
    }

    private static boolean isBoostedRail(BlockPos pos, Level level) {
        try {
            var bridge = FoxyMachines.getInstance().itemBridge();
            for (SlimefunItemId rail :
                    List.of(
                            io.github.imazere.foxymachines.items.Machines.BOOSTED_RAIL,
                            io.github.imazere.foxymachines.items.Machines.BOOSTED_ACTIVATOR_RAIL,
                            io.github.imazere.foxymachines.items.Machines.BOOSTED_DETECTOR_RAIL,
                            io.github.imazere.foxymachines.items.Machines.BOOSTED_POWERED_RAIL)) {
                Optional<net.minecraft.world.level.block.Block> block =
                        bridge.get(rail).flatMap(b -> b.block()).map(d -> d.get());
                if (block.isPresent() && block.get().equals(level.getBlockState(pos).getBlock())) {
                    return true;
                }
            }
        } catch (IllegalStateException ignored) {
        }
        return false;
    }

    private static boolean drainCharge(ItemStack stack, float cost) {
        Float stored = stack.get(ModDataComponents.ITEM_CHARGE.get());
        float charge = stored == null ? cost : stored;
        if (charge < cost) {
            return false;
        }
        stack.set(ModDataComponents.ITEM_CHARGE.get(), charge - cost);
        return true;
    }

    private static void spawnFlames(ServerLevel level, Vec3 at) {
        level.sendParticles(ParticleTypes.FLAME, at.x, at.y + 1, at.z, 24, 0.3, 0.5, 0.3, 0.02);
    }
}