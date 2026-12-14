package io.github.imazere.fnamplifications.tools.gem;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;

public final class FnGemUpstreamHandlers {
    private static final Set<String> NON_COMBAT_ALIGNED = Set.of(
            "fn_gem_blemished_unbind",
            "fn_gem_damaged_unbind",
            "fn_gem_flawless_unbind",
            "fn_gem_precious_unbind",
            "fn_gem_downgrade_display_item",
            "fn_gem_upgrades_display_item",
            "fn_gem_fine_jasper_crafting",
            "fn_gem_loot");

    private static final Map<String, Integer> DEFAULT_CHANCE = Map.ofEntries(
            Map.entry("fn_gem_achilles_heel", 18),
            Map.entry("fn_gem_adamantine", 15),
            Map.entry("fn_gem_armor_impair", 15),
            Map.entry("fn_gem_arrow_avert", 14),
            Map.entry("fn_gem_atrophy", 13),
            Map.entry("fn_gem_avenge", 13),
            Map.entry("fn_gem_awaken", 15),
            Map.entry("fn_gem_bane", 14),
            Map.entry("fn_gem_berserk", 20),
            Map.entry("fn_gem_blindbind", 13),
            Map.entry("fn_gem_celerity", 13),
            Map.entry("fn_gem_deberserk", 13),
            Map.entry("fn_gem_deception", 15),
            Map.entry("fn_gem_decrepit", 11),
            Map.entry("fn_gem_disarm", 10),
            Map.entry("fn_gem_disarmor", 10),
            Map.entry("fn_gem_disrupted", 17),
            Map.entry("fn_gem_guardian", 11),
            Map.entry("fn_gem_hasty", 16),
            Map.entry("fn_gem_impostor", 14),
            Map.entry("fn_gem_inferno", 16),
            Map.entry("fn_gem_lifesteal", 12),
            Map.entry("fn_gem_parry", 14),
            Map.entry("fn_gem_psychokinesis", 17),
            Map.entry("fn_gem_sedate", 14),
            Map.entry("fn_gem_shockwave", 15),
            Map.entry("fn_gem_smoke_criminal", 14),
            Map.entry("fn_gem_stout", 16),
            Map.entry("fn_gem_thorn_away", 13),
            Map.entry("fn_gem_thunder", 12));

    private static final Map<Integer, Double> BERSERK_BONUS = Map.of(4, 0.06, 3, 0.12, 2, 0.18, 1, 0.36);
    private static final Map<UUID, Long> SHOCKWAVE_COOLDOWN = new HashMap<>();
    private static final Map<UUID, UUID> GUARDIAN_BY_OWNER = new HashMap<>();

    private FnGemUpstreamHandlers() {}

    public static boolean isUpstreamAligned(String gemPath) {
        if (NON_COMBAT_ALIGNED.contains(gemPath)) {
            return false;
        }
        return UpstreamFnDeepen.allGemIds().stream().anyMatch(id -> id.path().equals(gemPath));
    }

    public static boolean rollProc(String gemPath, int gearTier, RandomSource random) {
        int chance = DEFAULT_CHANCE.getOrDefault(gemPath, 0);
        if (chance <= 0) {
            return true;
        }
        return random.nextInt(100) < chance / upstreamTierDivisor(gearTier);
    }

    public static int upstreamTierDivisor(int gearTier) {
        return Math.max(1, 4 - Math.min(3, Math.max(0, gearTier)));
    }

    public static int potionAmplifier(int gearTier) {
        return Math.abs(upstreamTierDivisor(gearTier) - 4);
    }

    public static float damageMultiplier(String gemPath, int gearTier) {
        return 1f;
    }

    public static void onAttackerHit(LivingEntity attacker, LivingEntity target, String gemPath, int gearTier, float baseDamage) {
        if (!(attacker.level() instanceof ServerLevel level)) {
            return;
        }
        RandomSource random = level.getRandom();
        if (!"fn_gem_inferno".equals(gemPath) && !"fn_gem_lifesteal".equals(gemPath) && !rollProc(gemPath, gearTier, random)) {
            return;
        }
        switch (gemPath) {
            case "fn_gem_thunder" -> spawnEntity(level, Identifier.parse("lightning_bolt"), target.getX(), target.getY(), target.getZ());
            case "fn_gem_inferno" -> applyInferno(attacker, target, gearTier, random);
            case "fn_gem_deception" -> {
                if (attacker instanceof Player damager) {
                    damager.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 120, 2, false, true));
                }
            }
            case "fn_gem_disarm" -> stripMainHand(target);
            case "fn_gem_atrophy" -> target.addEffect(new MobEffectInstance(MobEffects.WITHER, 120, potionAmplifier(gearTier), false, true));
            case "fn_gem_bane" -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 120, potionAmplifier(gearTier), false, true));
            case "fn_gem_sedate" -> target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 120, potionAmplifier(gearTier), false, true));
            case "fn_gem_armor_impair" -> damageVictimArmor(target);
            case "fn_gem_disarmor" -> { if (target instanceof Player victim) stripRandomArmorPiece(victim); }
            case "fn_gem_decrepit" -> {
                if (attacker instanceof Player damager) {
                    damager.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, potionAmplifier(gearTier), false, true));
                }
            }
            case "fn_gem_lifesteal" -> { if (rollProc(gemPath, gearTier, random)) scheduleLifesteal(attacker, target); }
            default -> {}
        }
    }

    public static float modifyOutgoingDamage(LivingEntity attacker, LivingEntity target, String gemPath, int gearTier, float amount) {
        if (!(attacker.level() instanceof ServerLevel level) || !"fn_gem_berserk".equals(gemPath) || !rollProc(gemPath, gearTier, level.getRandom())) {
            return amount;
        }
        float max = attacker.getMaxHealth();
        float cur = attacker.getHealth();
        if (max > 0 && cur > 0 && cur <= max * 0.4f) {
            double bonus = BERSERK_BONUS.getOrDefault(upstreamTierDivisor(gearTier), 0.06);
            return (float) (amount + bonus * amount);
        }
        return amount;
    }

    public static ProjectileResult onProjectileHit(ServerPlayer shooter, LivingEntity target, Projectile projectile, String gemPath, int gearTier, float amount) {
        if (!(shooter.level() instanceof ServerLevel level) || !rollProc(gemPath, gearTier, level.getRandom())) {
            return ProjectileResult.pass(amount);
        }
        return switch (gemPath) {
            case "fn_gem_achilles_heel" -> projectile.getY() - target.getY() < 0.5 ? ProjectileResult.pass(amount * 3.5f) : ProjectileResult.pass(amount);
            case "fn_gem_blindbind" -> {
                target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 120, 2, false, true));
                yield ProjectileResult.pass(amount);
            }
            case "fn_gem_psychokinesis" -> {
                Vec3 towardShooter = shooter.position().subtract(target.position());
                double dist = towardShooter.length();
                if (dist > 0.35) {
                    Vec3 step = towardShooter.scale(Math.min(2.5, dist * 0.45) / dist);
                    target.teleportTo(target.getX() + step.x, target.getY() + step.y, target.getZ() + step.z);
                }
                yield ProjectileResult.pass(amount);
            }
            default -> ProjectileResult.pass(amount);
        };
    }

    public static DefenderResult onDefenderHit(LivingEntity defender, LivingEntity attacker, String gemPath, int gearTier, float amount, boolean projectile, boolean thorns) {
        if (!(defender.level() instanceof ServerLevel level)) {
            return DefenderResult.pass(amount);
        }
        RandomSource random = level.getRandom();
        if ("fn_gem_arrow_avert".equals(gemPath) && projectile && rollProc(gemPath, gearTier, random)) {
            return DefenderResult.canceled();
        }
        if ("fn_gem_thorn_away".equals(gemPath) && thorns && rollProc(gemPath, gearTier, random)) {
            return DefenderResult.canceled();
        }
        if (!rollProc(gemPath, gearTier, random)) {
            return DefenderResult.pass(amount);
        }
        return switch (gemPath) {
            case "fn_gem_parry" -> isSword(attacker.getMainHandItem()) ? DefenderResult.pass(amount * 0.6f) : DefenderResult.pass(amount);
            case "fn_gem_deberserk" -> isAxe(attacker.getMainHandItem()) ? DefenderResult.pass(amount * 0.6f) : DefenderResult.pass(amount);
            case "fn_gem_shockwave" -> defender instanceof ServerPlayer player ? applyShockwave(player, attacker, gearTier) : DefenderResult.pass(amount);
            case "fn_gem_celerity" -> {
                defender.addEffect(new MobEffectInstance(MobEffects.SPEED, 120, 2, false, true));
                yield DefenderResult.pass(amount);
            }
            case "fn_gem_impostor" -> {
                if (defender instanceof ServerPlayer victim) teleportBehind(victim, attacker);
                yield DefenderResult.pass(amount);
            }
            case "fn_gem_guardian" -> {
                if (defender instanceof ServerPlayer player) trySpawnGuardian(player, attacker);
                yield DefenderResult.pass(amount);
            }
            case "fn_gem_smoke_criminal" -> {
                if (defender instanceof ServerPlayer player) scheduleSmokeCriminal(player);
                yield DefenderResult.pass(amount);
            }
            default -> DefenderResult.pass(amount);
        };
    }

    public static void onBlockBreak(ServerPlayer player, ItemStack tool, BlockState state) {
        if (!FnGemSockets.socketedPaths(tool).contains("fn_gem_hasty") || !rollProc("fn_gem_hasty", FnGemSockets.tier(tool), player.getRandom())) {
            return;
        }
        String blockKey = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
        if (blockKey.contains("_ore") || blockKey.contains("stone") || blockKey.contains("deepslate")) {
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 120, 2, true, false, false));
        }
    }

    public static boolean tryAwakenOnDeath(ServerPlayer player, ItemStack armorPiece) {
        if (!FnGemSockets.socketedPaths(armorPiece).contains("fn_gem_awaken")
                || !rollProc("fn_gem_awaken", FnGemSockets.tier(armorPiece), player.getRandom())) {
            return false;
        }
        Vec3 loc = player.position();
        ((ServerLevel) player.level()).getServer().execute(() -> {
            player.setHealth(player.getMaxHealth());
            player.teleportTo(loc.x, loc.y, loc.z);
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1, false, true));
        });
        return true;
    }

    public static void tryAvengeOnDeath(ServerPlayer player, ItemStack boots) {
        if (!FnGemSockets.socketedPaths(boots).contains("fn_gem_avenge")
                || !rollProc("fn_gem_avenge", FnGemSockets.tier(boots), player.getRandom())) {
            return;
        }
        spawnEntity((ServerLevel) player.level(), Identifier.parse("creeper"), player.getX(), player.getY(), player.getZ());
    }

    public static boolean blocksGuardianSpawn(ServerPlayer owner, ItemStack armor) {
        return FnGemSockets.socketedPaths(armor).contains("fn_gem_disrupted")
                && rollProc("fn_gem_disrupted", FnGemSockets.tier(armor), owner.getRandom());
    }

    public static boolean hasThrowGem(ItemStack weapon) {
        return FnGemSockets.socketedPaths(weapon).stream().anyMatch(p -> p.equals("fn_gem_axethrowie") || p.equals("fn_gem_damnation") || p.equals("fn_gem_tri_sword"));
    }

    public static boolean shouldReturnThrownWeapon(ItemStack weapon) {
        return Boolean.TRUE.equals(weapon.get(io.github.imazere.fnamplifications.registry.FnModDataComponents.GEM_RETURN_WEAPON.get()))
                || FnGemSockets.socketedPaths(weapon).contains("fn_gem_retaliate");
    }

    public static boolean isSword(ItemStack stack) {
        return BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().endsWith("_sword");
    }

    public static boolean isAxe(ItemStack stack) {
        return BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().endsWith("_axe");
    }

    private static Entity spawnEntity(ServerLevel level, Identifier id, double x, double y, double z) {
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(id);
        if (type == null) return null;
        Entity entity = type.create(level, EntitySpawnReason.TRIGGERED);
        if (entity == null) return null;
        entity.setPos(x, y, z);
        level.addFreshEntity(entity);
        return entity;
    }

    private static void applyInferno(LivingEntity attacker, LivingEntity target, int gearTier, RandomSource random) {
        int chance = DEFAULT_CHANCE.get("fn_gem_inferno");
        int roll = random.nextInt(100);
        if (roll < chance / upstreamTierDivisor(gearTier)) target.setRemainingFireTicks(60);
        if (roll < chance) {
            for (LivingEntity nearby : target.level().getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(8, 4, 8))) {
                if (nearby != attacker) nearby.setRemainingFireTicks(80);
            }
        }
    }

    private static void stripMainHand(LivingEntity target) {
        if (!(target instanceof Player player)) return;
        ItemStack hand = player.getMainHandItem();
        if (hand.isEmpty()) return;
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        if (!player.addItem(hand.copy())) player.drop(hand.copy(), false, Prediction.PREDICTED);
    }

    private static void damageVictimArmor(LivingEntity target) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) continue;
            ItemStack piece = target.getItemBySlot(slot);
            if (!piece.isEmpty() && piece.isDamageableItem()) piece.hurtAndBreak(8, target, slot);
        }
    }

    private static void stripRandomArmorPiece(Player victim) {
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        RandomSource random = victim.getRandom();
        for (EquipmentSlot slot : slots) {
            ItemStack armor = victim.getItemBySlot(slot);
            if (armor.isEmpty() || random.nextInt(100) >= 50) continue;
            victim.setItemSlot(slot, ItemStack.EMPTY);
            if (!victim.addItem(armor.copy())) victim.drop(armor.copy(), false, Prediction.PREDICTED);
            return;
        }
    }

    private static void scheduleLifesteal(LivingEntity attacker, LivingEntity target) {
        if (!(attacker instanceof Player player) || !(attacker.level() instanceof ServerLevel level)) return;
        level.getServer().execute(() -> {
            if (player.getHealth() <= player.getMaxHealth() - 2 && target.getHealth() > 2 && target.isAlive()) {
                player.heal(2);
                target.hurt(target.damageSources().magic(), 2);
            }
        });
    }

    private static DefenderResult applyShockwave(ServerPlayer player, LivingEntity attacker, int gearTier) {
        long now = System.currentTimeMillis();
        Long last = SHOCKWAVE_COOLDOWN.get(player.getUUID());
        if (last != null && now - last < 5000L) return DefenderResult.pass(0);
        SHOCKWAVE_COOLDOWN.put(player.getUUID(), now);
        float amount = (float) (3.5D * (5 - upstreamTierDivisor(gearTier)));
        attacker.hurt(player.damageSources().thorns(player), amount);
        attacker.setDeltaMovement(attacker.getDeltaMovement().add(0, 0.8, 0));
        for (LivingEntity nearby : player.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(8))) {
            if (nearby != player && nearby != attacker) {
                nearby.hurt(player.damageSources().thorns(player), amount);
                nearby.setDeltaMovement(nearby.getDeltaMovement().add(0, 0.75, 0));
            }
        }
        spawnShockwaveBlocks(player);
        return DefenderResult.pass(0);
    }

    private static void spawnShockwaveBlocks(ServerPlayer player) {
        ServerLevel level = (ServerLevel) player.level();
        BlockPos base = player.blockPosition();
        for (int i = 0; i < 8; i++) {
            for (int deg = 0; deg < 360; deg += 45) {
                int x = (int) (i * Math.cos(Math.toRadians(deg)));
                int z = (int) (i * Math.sin(Math.toRadians(deg)));
                BlockPos ground = base.offset(x, -1, z);
                BlockState state = level.getBlockState(ground);
                BlockPos above = ground.above();
                if (!state.isAir() && level.getBlockState(above).isAir()) {
                    var entity = net.minecraft.world.entity.item.FallingBlockEntity.fall(level, above, state);
                    if (entity != null) { entity.dropItem = false; entity.setHurtsEntities(0, 0); }
                }
            }
        }
    }

    private static void teleportBehind(ServerPlayer victim, LivingEntity attacker) {
        float yaw = attacker.getYRot();
        double angle = Math.toRadians(yaw + (yaw < 0 ? 270 : 90));
        victim.teleportTo(attacker.getX() + Math.cos(angle), attacker.getY(), attacker.getZ() + Math.sin(angle));
        victim.setYRot(attacker.getYRot());
    }

    private static void trySpawnGuardian(ServerPlayer owner, LivingEntity target) {
        if (GUARDIAN_BY_OWNER.containsKey(owner.getUUID())) return;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && blocksGuardianSpawn(owner, owner.getItemBySlot(slot))) return;
        }
        Entity zombie = spawnEntity((ServerLevel) owner.level(), Identifier.parse("zombie"), owner.getX() + 1, owner.getY(), owner.getZ());
        if (zombie instanceof Mob mob) {
            mob.setTarget(target);
            zombie.setCustomName(Component.literal("Guardian"));
            mob.setPersistenceRequired();
            GUARDIAN_BY_OWNER.put(owner.getUUID(), zombie.getUUID());
        }
    }

    private static final Map<UUID, Integer> SMOKE_CRIMINAL_UNTIL_TICK = new HashMap<>();

    private static void scheduleSmokeCriminal(ServerPlayer victim) {
        if (victim.getHealth() > victim.getMaxHealth() * 0.3f) {
            return;
        }
        victim.setInvisible(true);
        victim.getAbilities().invulnerable = true;
        victim.onUpdateAbilities();
        SMOKE_CRIMINAL_UNTIL_TICK.put(victim.getUUID(), victim.tickCount + 100);
    }

    public static void tickSmokeCriminal(ServerPlayer player) {
        Integer until = SMOKE_CRIMINAL_UNTIL_TICK.remove(player.getUUID());
        if (until == null) {
            return;
        }
        if (player.tickCount >= until) {
            player.setInvisible(false);
            player.getAbilities().invulnerable = false;
            player.onUpdateAbilities();
        } else {
            SMOKE_CRIMINAL_UNTIL_TICK.put(player.getUUID(), until);
        }
    }

    public record ProjectileResult(float amount) {
        public static ProjectileResult pass(float amount) { return new ProjectileResult(amount); }
    }

    public record DefenderResult(float amount, boolean cancelDamage) {
        public static DefenderResult pass(float amount) {
            return new DefenderResult(amount, false);
        }

        public static DefenderResult canceled() {
            return new DefenderResult(0, true);
        }
    }
}
