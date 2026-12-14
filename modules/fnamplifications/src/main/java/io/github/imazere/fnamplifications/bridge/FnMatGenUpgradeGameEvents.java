package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnMatGenPlacedUpgrades;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnMatGenUpgradeGameEvents {
    private FnMatGenUpgradeGameEvents() {}

    @SubscribeEvent
    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        ItemStack main = player.getMainHandItem();
        Optional<SlimefunItemId> upgradeId = LogicalItemStackBridge.fromItemStack(main).slimefunId();
        if (upgradeId.isEmpty()) {
            return;
        }
        boolean fast = upgradeId.get().equals(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_FAST_PRODUCE);
        boolean repair = upgradeId.get().equals(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_REPAIR_ITEM);
        if (!fast && !repair) {
            return;
        }
        if (!canUse(player, upgradeId.get())) {
            return;
        }
        var hit = event.getLevel().getBlockState(event.getPos());
        if (hit.isAir()) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        String dimension = level.dimension().identifier().toString();
        MachineLocation loc = MachineLocation.of(
                dimension,
                event.getPos().getX(),
                event.getPos().getY(),
                event.getPos().getZ());
        if (fast) {
            FnMatGenPlacedUpgrades.applyFastProduce(loc);
        } else {
            FnMatGenPlacedUpgrades.repair(loc);
        }
        main.shrink(1);
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
    }

    private static boolean canUse(ServerPlayer player, SlimefunItemId id) {
        try {
            GuideIndex guide = Slimefun.api().guide();
            return guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), id);
        } catch (IllegalStateException ex) {
            return true;
        }
    }
}