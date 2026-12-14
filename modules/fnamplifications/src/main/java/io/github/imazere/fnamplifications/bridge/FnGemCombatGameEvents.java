package io.github.imazere.fnamplifications.bridge;

import java.util.List;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemCombatEffects;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;
import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemCombatGameEvents {
    private FnGemCombatGameEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player && !player.level().isClientSide()) {
            FnGemUpstreamHandlers.tickSmokeCriminal(player);
        }
    }

    @SubscribeEvent
    public static void onDamage(LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        LivingEntity target = event.getEntity();
        var source = event.getSource();
        LivingEntity attacker = source.getEntity() instanceof LivingEntity living ? living : null;
        boolean projectile = source.getDirectEntity() instanceof Projectile;
        boolean thorns = source.is(DamageTypes.THORNS);

        if (attacker instanceof ServerPlayer player && !projectile) {
            float amount = event.getAmount();
            for (ItemStack stack : collectCombatGear(player)) {
                int tier = FnGemSockets.tier(stack);
                for (String path : FnGemSockets.socketedPaths(stack)) {
                    if (FnGemSockets.isRunePath(path)) {
                        continue;
                    }
                    amount = FnGemUpstreamHandlers.modifyOutgoingDamage(player, target, path, tier, amount);
                    amount *= FnGemCombatEffects.damageMultiplier(path, tier);
                    FnGemCombatEffects.onAttackerHit(player, target, path, tier, amount);
                }
            }
            event.setAmount(amount);
        }

        if (attacker instanceof ServerPlayer shooter && projectile && source.getDirectEntity() instanceof Projectile proj) {
            ItemStack hand = shooter.getMainHandItem();
            for (String path : FnGemSockets.socketedPaths(hand)) {
                if (FnGemSockets.isRunePath(path)) {
                    continue;
                }
                var result = FnGemUpstreamHandlers.onProjectileHit(
                        shooter, target, proj, path, FnGemSockets.tier(hand), event.getAmount());
                event.setAmount(result.amount());
            }
        }

        if (target instanceof ServerPlayer defender && attacker != null) {
            boolean cancel = false;
            float amount = event.getAmount();
            for (ItemStack stack : collectCombatGear(defender)) {
                for (String path : FnGemSockets.socketedPaths(stack)) {
                    if (FnGemSockets.isRunePath(path)) {
                        continue;
                    }
                    var result = FnGemUpstreamHandlers.onDefenderHit(
                            defender, attacker, path, FnGemSockets.tier(stack), amount, projectile, thorns);
                    if (result.cancelDamage()) {
                        cancel = true;
                    }
                    amount = result.amount();
                }
            }
            if (cancel) {
                event.setCanceled(true);
            } else {
                event.setAmount(amount);
            }
        }
    }

    private static List<ItemStack> collectCombatGear(Player player) {
        return List.of(
                player.getMainHandItem(),
                player.getOffhandItem(),
                player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD),
                player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST),
                player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS),
                player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET));
    }
}
