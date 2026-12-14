package io.github.imazere.fnamplifications.bridge;

import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.staff.FnStaffCloudKind;

/** Applies FN staff {@link AreaEffectCloud} effects (upstream {@code StaffListener#onEffectApply}). */
@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnStaffCloudGameEvents {
    private FnStaffCloudGameEvents() {}

    @SubscribeEvent
    public static void onCloudTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof AreaEffectCloud cloud)) {
            return;
        }
        if (cloud.level().isClientSide() || !(cloud.level() instanceof ServerLevel level)) {
            return;
        }
        Component name = cloud.getCustomName();
        if (name == null) {
            return;
        }
        FnStaffCloudKind kind = FnStaffCloudKind.fromTag(name.getString());
        if (kind == null || cloud.tickCount % 5 != 0) {
            return;
        }
        AABB box = cloud.getBoundingBox().inflate(cloud.getRadius());
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, box, e -> !e.isSpectator());
        for (LivingEntity entity : targets) {
            switch (kind) {
                case HELL_FIRE -> entity.setRemainingFireTicks(20);
                case DEEP_FREEZE -> entity.setTicksFrozen(entity.getTicksFrozen() + 40);
                case CONFUSION -> {
                    RandomSource random = level.getRandom();
                    float yaw = random.nextFloat() * 360f;
                    entity.setYRot(yaw);
                    entity.setYHeadRot(yaw);
                }
                case GRAVITY -> {
                    Vec3 pull = cloud.position().subtract(entity.position()).scale(0.08);
                    entity.push(pull.x, pull.y, pull.z);
                }
                case FORCE -> entity.push(entity.getLookAngle().x * 0.8, 0, entity.getLookAngle().z * 0.8);
                case BACKWARD_FORCE ->
                        entity.push(-entity.getLookAngle().x * 0.8, 0, -entity.getLookAngle().z * 0.8);
                case HEALING -> {
                    if (cloud.getOwner() instanceof Player owner && entity.getUUID().equals(owner.getUUID())) {
                        entity.heal(2f);
                    }
                }
                case INVULNERABILITY ->
                        entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 40, 4, false, false));
                default -> {}
            }
        }
    }
}