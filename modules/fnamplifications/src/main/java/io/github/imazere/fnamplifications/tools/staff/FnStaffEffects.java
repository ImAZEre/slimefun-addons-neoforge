package io.github.imazere.fnamplifications.tools.staff;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.util.Prediction;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;

import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.registry.FnModDataComponents;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class FnStaffEffects {
    private FnStaffEffects() {}

    /** True when {@link #cast} / locomotion handlers implement the staff (strict bar: effect may still diverge). */
    public static boolean declaresStaffGameplay(String path) {
        return switch (path) {
            case "fn_staff_tp",
                    "fn_staff_hellfire",
                    "fn_staff_deepfreeze",
                    "fn_staff_confusion",
                    "fn_staff_gravity",
                    "fn_staff_force",
                    "fn_staff_healing",
                    "fn_staff_invulnerability",
                    "fn_staff_explosion",
                    "fn_staff_fangs",
                    "fn_staff_invi",
                    "fn_staff_cobweb",
                    "fn_staff_awareness",
                    "fn_staff_muster",
                    "fn_staff_skulls",
                    "fn_staff_stallion",
                    "fn_staff_air_strider",
                    "fn_staff_minerals",
                    "fn_staff_locomotion" -> true;
            default -> false;
        };
    }

    public static boolean cast(ServerPlayer player, SlimefunItemId staffId, ItemStack stack, boolean leftClick) {
        FnStaffUses.ensureUsesInitialized(stack);
        String path = staffId.path();
        return switch (path) {
            case "fn_staff_tp" -> teleportToTarget(player, stack);
            case "fn_staff_hellfire" -> spawnCloud(player, FnStaffCloudKind.HELL_FIRE, 2.85f, 160);
            case "fn_staff_deepfreeze" -> spawnCloud(player, FnStaffCloudKind.DEEP_FREEZE, 2.85f, 160);
            case "fn_staff_confusion" -> spawnCloud(player, FnStaffCloudKind.CONFUSION, 2.85f, 160);
            case "fn_staff_gravity" -> spawnCloud(player, FnStaffCloudKind.GRAVITY, 3.8f, 160);
            case "fn_staff_force" -> spawnForce(player, stack, player.isShiftKeyDown());
            case "fn_staff_healing" -> spawnCloud(player, FnStaffCloudKind.HEALING, 2.85f, 160);
            case "fn_staff_invulnerability" ->
                    spawnCloud(player, FnStaffCloudKind.INVULNERABILITY, 2.85f, 160);
            case "fn_staff_explosion" -> explosion(player, stack);
            case "fn_staff_fangs" -> fangs(player, stack);
            case "fn_staff_invi" -> invisibility(player, stack);
            case "fn_staff_cobweb" -> cobwebs(player, stack);
            case "fn_staff_awareness" -> glowing(player, stack);
            case "fn_staff_muster" -> muster(player, stack);
            case "fn_staff_skulls" -> skullBurst(player, stack);
            case "fn_staff_stallion" -> stallion(player, stack);
            case "fn_staff_air_strider" -> airStrider(player, stack);
            case "fn_staff_minerals" -> minerals(player, stack);
            case "fn_staff_locomotion" -> leftClick && locomotionRelease(player, stack);
            default -> false;
        };
    }

    public static boolean captureEntity(ServerPlayer player, ItemStack stack, LivingEntity target) {
        SlimefunItemId held = io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge.fromItemStack(stack)
                .slimefunId()
                .orElse(null);
        if (!UpstreamFnResidual.FN_STAFF_LOCOMOTION.equals(held)) {
            return false;
        }
        if (target instanceof ServerPlayer) {
            player.sendSystemMessage(Component.literal("Staff cannot move players."));
            return false;
        }
        FnStaffUses.ensureUsesInitialized(stack);
        stack.set(FnModDataComponents.STAFF_LOCOMOTION_ENTITY.get(), target.getUUID().toString());
        player.sendSystemMessage(Component.literal("Entity stored: " + target.getDisplayName().getString()));
        return true;
    }

    private static boolean teleportToTarget(ServerPlayer player, ItemStack stack) {
        BlockPos target = raycastBlock(player, 100);
        if (target == null) {
            return false;
        }
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        Vec3 view = player.getViewVector(1f);
        player.teleportTo(target.getX() + 0.5, target.getY() + 1, target.getZ() + 0.5);
        player.setYRot((float) (Math.atan2(-view.x, view.z) * (180 / Math.PI)));
        return true;
    }

    private static boolean spawnForce(ServerPlayer player, ItemStack stack, boolean backward) {
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        return spawnCloud(
                player, backward ? FnStaffCloudKind.BACKWARD_FORCE : FnStaffCloudKind.FORCE, 2.85f, 160);
    }

    private static boolean spawnCloud(ServerPlayer player, FnStaffCloudKind kind, float radius, int duration) {
        BlockPos target = raycastBlock(player, 50);
        if (target == null) {
            return false;
        }
        if (kind != FnStaffCloudKind.FORCE && kind != FnStaffCloudKind.BACKWARD_FORCE) {
            if (!FnStaffUses.tryConsumeUse(player.getMainHandItem())) {
                return false;
            }
        }
        ServerLevel level = (ServerLevel) player.level();
        AreaEffectCloud cloud = new AreaEffectCloud(level, target.getX() + 0.5, target.getY() + 1, target.getZ() + 0.5);
        cloud.setRadius(radius);
        cloud.setDuration(duration);
        cloud.setWaitTime(0);
        cloud.setRadiusOnUse(0);
        cloud.setOwner(player);
        cloud.setCustomName(Component.literal(kind.tag()));
        cloud.setCustomNameVisible(false);
        level.addFreshEntity(cloud);
        return true;
    }

    private static boolean explosion(ServerPlayer player, ItemStack stack) {
        BlockPos target = raycastBlock(player, 50);
        if (target == null || !FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        level.explode(
                player,
                target.getX() + 0.5,
                target.getY() + 1,
                target.getZ() + 0.5,
                2f,
                Level.ExplosionInteraction.NONE);
        return true;
    }

    private static boolean fangs(ServerPlayer player, ItemStack stack) {
        BlockPos target = raycastBlock(player, 50);
        if (target == null || !FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        Vec3 dir = player.getViewVector(1f).normalize();
        for (int i = 0; i < 10; i++) {
            double x = target.getX() + 0.5 + dir.x * i;
            double z = target.getZ() + 0.5 + dir.z * i;
            spawnEntity(level, Identifier.parse("evoker_fangs"), x, target.getY(), z);
        }
        return true;
    }

    private static boolean invisibility(ServerPlayer player, ItemStack stack) {
        if (player.hasEffect(MobEffects.INVISIBILITY)) {
            player.sendSystemMessage(Component.literal("Invisibility still active."));
            return false;
        }
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 30, 0, false, false));
        return true;
    }

    private static boolean cobwebs(ServerPlayer player, ItemStack stack) {
        BlockPos target = raycastBlock(player, 30);
        if (target == null || !FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        for (BlockPos pos : BlockPos.betweenClosed(target.offset(-1, 0, -1), target.offset(1, 2, 1))) {
            if (level.getBlockState(pos).isAir()) {
                level.setBlockAndUpdate(pos, Blocks.COBWEB.defaultBlockState());
            }
        }
        return true;
    }

    private static boolean glowing(ServerPlayer player, ItemStack stack) {
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(32))) {
            entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20 * 15, 0));
        }
        return true;
    }

    private static boolean muster(ServerPlayer player, ItemStack stack) {
        BlockPos target = raycastBlock(player, 50);
        if (target == null || !FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        int moved = 0;
        Vec3 dest = new Vec3(target.getX() + 0.5, target.getY() + 1, target.getZ() + 0.5);
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(50))) {
            if (entity instanceof ServerPlayer) {
                continue;
            }
            if (entity.getType().equals(entityType(Identifier.parse("skeleton_horse")))) {
                continue;
            }
            if (entity instanceof net.minecraft.world.entity.Mob mob && mob.isLeashed()) {
                continue;
            }
            if (!entity.onGround()) {
                continue;
            }
            entity.teleportTo(dest.x, dest.y, dest.z);
            moved++;
        }
        player.sendSystemMessage(Component.literal("Mustered " + moved + " entities."));
        return true;
    }

    private static boolean skullBurst(ServerPlayer player, ItemStack stack) {
        BlockPos target = raycastBlock(player, 50);
        if (target == null || !FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        level.explode(
                player,
                target.getX() + 0.5,
                target.getY() + 2,
                target.getZ() + 0.5,
                1.5f,
                Level.ExplosionInteraction.NONE);
        return true;
    }

    private static boolean stallion(ServerPlayer player, ItemStack stack) {
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        var horse = spawnEntity(level, Identifier.parse("skeleton_horse"), player.getX(), player.getY(), player.getZ());
        if (horse == null) {
            return false;
        }
        horse.setCustomName(Component.literal("FN_SKELETON_HORSE"));
        player.startRiding(horse);
        return true;
    }

    private static boolean airStrider(ServerPlayer player, ItemStack stack) {
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 20 * 60, 0));
        player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 20 * 10, 1));
        return true;
    }

    private static boolean minerals(ServerPlayer player, ItemStack stack) {
        if (!FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        ServerLevel level = (ServerLevel) player.level();
        BlockPos center = player.blockPosition();
        int ores = 0;
        for (int x = center.getX() - 16; x <= center.getX() + 15; x++) {
            for (int y = level.getMinY(); y < level.getMaxY(); y++) {
                for (int z = center.getZ() - 16; z <= center.getZ() + 15; z++) {
                    BlockState state = level.getBlockState(new BlockPos(x, y, z));
                    String blockKey = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
                    if (blockKey.contains("_ore") || blockKey.contains("deepslate_")) {
                        ores++;
                    }
                }
            }
        }
        player.sendSystemMessage(Component.literal("Ores in chunk (scan): " + ores));
        return true;
    }

    private static boolean locomotionRelease(ServerPlayer player, ItemStack stack) {
        String uuidStr = stack.get(FnModDataComponents.STAFF_LOCOMOTION_ENTITY.get());
        if (uuidStr == null) {
            return false;
        }
        BlockPos target = raycastBlock(player, 100);
        if (target == null || !FnStaffUses.tryConsumeUse(stack)) {
            return false;
        }
        Entity entity = ((ServerLevel) player.level()).getEntity(UUID.fromString(uuidStr));
        if (entity == null || !(entity instanceof LivingEntity living)) {
            stack.remove(FnModDataComponents.STAFF_LOCOMOTION_ENTITY.get());
            return false;
        }
        living.teleportTo(target.getX() + 0.5, target.getY() + 1, target.getZ() + 0.5);
        stack.remove(FnModDataComponents.STAFF_LOCOMOTION_ENTITY.get());
        return true;
    }

    private static EntityType<?> entityType(Identifier id) {
        return BuiltInRegistries.ENTITY_TYPE.getValue(id);
    }

    private static Entity spawnEntity(ServerLevel level, Identifier id, double x, double y, double z) {
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(id);
        if (type == null) {
            return null;
        }
        Entity entity = type.create(level, EntitySpawnReason.SPAWNER);
        if (entity == null) {
            return null;
        }
        entity.setPos(x, y, z);
        level.addFreshEntity(entity);
        return entity;
    }

    private static BlockPos raycastBlock(ServerPlayer player, double range) {
        Vec3 eye = player.getEyePosition(1f);
        Vec3 look = player.getViewVector(1f).scale(range);
        BlockHitResult hit = player.level()
                .clip(new ClipContext(eye, eye.add(look), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (hit.getType() != HitResult.Type.BLOCK) {
            return null;
        }
        return hit.getBlockPos();
    }
}