package io.github.imazere.fnamplifications.tools.gem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class FnGemThrownWeaponRunner {
    private static final List<ActiveThrow> ACTIVE = new ArrayList<>();

    private FnGemThrownWeaponRunner() {}

    public static void start(ServerPlayer player, ItemStack weapon, boolean triWeapon, boolean returnAfterHit, Vec3 look) {
        ServerLevel level = (ServerLevel) player.level();
        ItemStack thrown = weapon.copyWithCount(1);
        weapon.shrink(1);
        ItemEntity entity = new ItemEntity(level, player.getX(), player.getEyeY() - 0.2, player.getZ(), thrown);
        entity.setDeltaMovement(look.normalize().scale(triWeapon ? 1.4 : 1.2));
        entity.setThrower(player);
        entity.setGlowingTag(true);
        entity.setPickUpDelay(40);
        level.addFreshEntity(entity);
        ACTIVE.add(new ActiveThrow(player.getUUID(), entity.getUUID(), thrown.copy(), triWeapon, returnAfterHit));
    }

    public static void tick(ServerLevel level) {
        Iterator<ActiveThrow> it = ACTIVE.iterator();
        while (it.hasNext()) {
            ActiveThrow state = it.next();
            ItemEntity entity = level.getEntity(state.entityId()) instanceof ItemEntity item ? item : null;
            ServerPlayer player = level.getServer().getPlayerList().getPlayer(state.owner());
            if (entity == null || !entity.isAlive() || player == null) {
                if (entity != null) entity.discard();
                it.remove();
                continue;
            }
            boolean stop = entity.horizontalCollision || entity.verticalCollision || entity.tickCount > 120 || entity.distanceToSqr(player) > 3600;
            boolean hit = false;
            if (!stop) {
                for (LivingEntity living : level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(0.5))) {
                    if (living != player && living.isAlive()) {
                        living.hurt(player.damageSources().thrown(entity, player), FnGemUpstreamHandlers.isSword(state.weapon()) ? 13f : 16f);
                        hit = true;
                    }
                }
            }
            if (stop || (hit && !state.triWeapon())) {
                finish(level, player, entity, new ActiveThrow(state.owner(), state.entityId(), state.weapon(), state.triWeapon(), hit && state.returnAfterHit() || state.returnAfterHit() && stop));
                it.remove();
            }
        }
    }

    private static void finish(ServerLevel level, ServerPlayer player, ItemEntity entity, ActiveThrow state) {
        ItemStack weapon = entity.getItem().copy();
        entity.discard();
        if (state.returnAfterHit()) {
            if (!player.addItem(weapon)) player.drop(weapon, false, Prediction.PREDICTED);
            return;
        }
        ItemEntity drop = new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), weapon);
        drop.setThrower(player);
        drop.setGlowingTag(true);
        level.addFreshEntity(drop);
    }

    public static boolean canThrow(ItemStack stack, String gemPath) {
        return switch (gemPath) {
            case "fn_gem_axethrowie" -> FnGemUpstreamHandlers.isAxe(stack);
            case "fn_gem_damnation", "fn_gem_tri_sword" -> FnGemUpstreamHandlers.isSword(stack);
            default -> false;
        };
    }

    private record ActiveThrow(UUID owner, UUID entityId, ItemStack weapon, boolean triWeapon, boolean returnAfterHit) {}
}
