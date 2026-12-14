package io.github.imazere.fnamplifications.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.tools.gem.FnGemSockets;
import io.github.imazere.fnamplifications.tools.gem.FnGemThrownWeaponRunner;
import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnGemThrowGameEvents {
    private FnGemThrowGameEvents() {}

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onThrowUse(PlayerInteractEvent.RightClickItem event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND || player.isShiftKeyDown()) {
            return;
        }
        ItemStack weapon = player.getMainHandItem();
        if (weapon.isEmpty() || LogicalItemStackBridge.fromItemStack(weapon).slimefunId().isPresent()) {
            return;
        }
        String throwGem = null;
        for (String path : FnGemSockets.socketedPaths(weapon)) {
            if (FnGemThrownWeaponRunner.canThrow(weapon, path)) {
                throwGem = path;
                break;
            }
        }
        if (throwGem == null) {
            return;
        }
        FnGemThrownWeaponRunner.start(player, weapon, "fn_gem_tri_sword".equals(throwGem),
                FnGemUpstreamHandlers.shouldReturnThrownWeapon(weapon), player.getLookAngle());
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel level && !level.isClientSide()) {
            FnGemThrownWeaponRunner.tick(level);
        }
    }
}
