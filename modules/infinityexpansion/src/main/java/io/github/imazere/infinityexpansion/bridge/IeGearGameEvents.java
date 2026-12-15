package io.github.imazere.infinityexpansion.bridge;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.ArrowLooseEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.combat.IeGearCombatWiring;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.tools.IeInfinityArmorLadder;
import io.github.imazere.infinityexpansion.tools.IeInfinityShield;
import io.github.imazere.infinityexpansion.tools.IeInfinityBladeSweep;
import io.github.imazere.infinityexpansion.tools.IeMatrixTeleport;
import io.github.imazere.infinityexpansion.tools.IeVeinMining;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.combat.ProjectileDefinition;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.combat.ProjectileSpawner;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.world.SlimefunBlockBreakHooks;

@EventBusSubscriber(modid = InfinityExpansion.MOD_ID)
public final class IeGearGameEvents {
    private IeGearGameEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onShieldPrime(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || !player.isBlocking()) {
            return;
        }
        if (Gear.INFINITY_SHIELD.equals(slimefunId(player.getOffhandItem()).orElse(null))) {
            IeInfinityShield.primeDefender(player.getUUID());
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onShieldPrimeClear(LivingIncomingDamageEvent event) {
        IeInfinityShield.clearPrime();
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        Optional<SlimefunItemId> id = slimefunId(event.getItemStack());
        if (id.isEmpty()) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (Gear.INFINITY_MATRIX.equals(id.get())) {
            if (IeMatrixTeleport.execute(player)) {
                event.setCanceled(true);
            }
            return;
        }
        if (Gear.INFINITY_BLADE.equals(id.get())) {
            sweepBlade(player);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onBowShoot(ArrowLooseEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        Optional<SlimefunItemId> bowId = slimefunId(event.getBow());
        if (bowId.isEmpty() || !Gear.INFINITY_BOW.equals(bowId.get())) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!(event.getEntity() instanceof LivingEntity shooter)) {
            return;
        }
        Optional<ProjectileDefinition> def =
                Slimefun.api().combat().getProjectile(IeGearCombatWiring.INFINITY_ARROW);
        if (def.isEmpty()) {
            IeGearCombatWiring.register(Slimefun.api());
            def = Slimefun.api().combat().getProjectile(IeGearCombatWiring.INFINITY_ARROW);
        }
        if (def.isEmpty()) {
            return;
        }
        ProjectileDefinition projectile = def.get();
        int count = IeGearCombatWiring.bowVolleySize();
        for (int i = 0; i < count; i++) {
            ProjectileSpawner.spawnFromShooter(level, shooter, projectile);
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BreakBlockEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        if (!(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        Optional<SlimefunItemId> tool = slimefunId(player.getMainHandItem());
        if (tool.isEmpty()) {
            return;
        }
        int max;
        int spread;
        if (Gear.INFINITY_AXE.equals(tool.get())) {
            max = 32;
            spread = 10;
        } else if (Gear.INFINITY_SHOVEL.equals(tool.get())) {
            max = 20;
            spread = 6;
        } else if (Gear.INFINITY_PICKAXE.equals(tool.get()) || Gear.VEIN_MINER_RUNE.equals(tool.get())) {
            max = 24;
            spread = 8;
        } else {
            return;
        }
        BlockPos pos = event.getPos();
        BlockBreakContext ctx =
                new BlockBreakContext(
                        player.getUUID(),
                        player.getScoreboardName(),
                        pos.getX(),
                        pos.getY(),
                        pos.getZ(),
                        blockId(level, pos),
                        null,
                        tool.get());
        IeVeinMining.installEnvironmentLookup(
                c -> Optional.of(new LevelWorldEnvironmentView(level)));
        IeVeinMining.Result result = IeVeinMining.mineVein(ctx, max, spread);
        for (BlockPos extra : result.clearedPositions()) {
            SlimefunBlockBreakHooks.tryBreakArea(level, extra, player);
        }
    }

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        ItemStack to = event.getTo();
        Optional<SlimefunItemId> id = slimefunId(to);
        if (id.isEmpty()) {
            return;
        }
        EquipmentSlot armorSlot = IeInfinityArmorLadder.equipmentSlot(id.get());
        if (armorSlot == null || armorSlot != event.getSlot()) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        IeInfinityArmorLadder.syncPiece(to, id.get(), player.registryAccess());
    }

    @SubscribeEvent
    public static void onArmorTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (player.tickCount % 40 != 0) {
            return;
        }
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) {
                continue;
            }
            ItemStack armor = player.getItemBySlot(slot);
            Optional<SlimefunItemId> id = slimefunId(armor);
            if (id.isEmpty() || IeInfinityArmorLadder.equipmentSlot(id.get()) != slot) {
                continue;
            }
            IeInfinityArmorLadder.syncPiece(armor, id.get(), player.registryAccess());
        }
    }

    @SubscribeEvent
    public static void onEquipFromHand(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        Optional<SlimefunItemId> id = slimefunId(event.getItemStack());
        if (id.isEmpty()) {
            return;
        }
        EquipmentSlot slot = IeInfinityArmorLadder.equipmentSlot(id.get());
        if (slot == null || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack worn = player.getItemBySlot(slot);
        if (!worn.isEmpty()) {
            return;
        }
        ItemStack piece = event.getItemStack().copyWithCount(1);
        IeInfinityArmorLadder.syncPiece(piece, id.get(), player.registryAccess());
        player.setItemSlot(slot, piece);
        event.getItemStack().shrink(1);
        event.setCanceled(true);
    }

    private static void sweepBlade(ServerPlayer player) {
        Level level = player.level();
        Vec3 center = player.getEyePosition();
        AABB box = new AABB(center.x - 2.5, center.y - 1, center.z - 2.5, center.x + 2.5, center.y + 2, center.z + 2.5);
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, box, e -> e != player && e.isAlive());
        for (LivingEntity entity : targets) {
            if (player.level() instanceof ServerLevel serverLevel) {
                entity.hurtServer(serverLevel, player.damageSources().playerAttack(player), 8.0f);
            }
            IeInfinityBladeSweep.installDamageActor(id -> true);
        }
    }

    private static Optional<SlimefunItemId> slimefunId(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return Optional.empty();
        }
        return LogicalItemStackBridge.fromItemStack(stack).slimefunId();
    }

    private static String blockId(ServerLevel level, BlockPos pos) {
        return BuiltInRegistries.BLOCK.getKey(level.getBlockState(pos).getBlock()).toString();
    }
}