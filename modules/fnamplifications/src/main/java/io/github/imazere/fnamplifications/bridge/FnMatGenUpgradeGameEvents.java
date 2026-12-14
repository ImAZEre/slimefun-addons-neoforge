package io.github.imazere.fnamplifications.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnMaterialGeneratorLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = FNAmplifications.MOD_ID)
public final class FnMatGenUpgradeGameEvents {
    private FnMatGenUpgradeGameEvents() {}

    @SubscribeEvent
    public static void onUse(PlayerInteractEvent.RightClickItem event) {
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
        if (!upgradeId.get().equals(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_FAST_PRODUCE)
                && !upgradeId.get().equals(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_REPAIR_ITEM)) {
            return;
        }
        if (!canUse(player, upgradeId.get())) {
            return;
        }
        var behaviors = FNAmplifications.getInstance().machineBehaviors();
        boolean applied = false;
        for (FnMaterialGeneratorLogic gen : behaviors.materialGenerators().values()) {
            if (upgradeId.get().equals(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_FAST_PRODUCE)) {
                gen.applyFastProduce();
                applied = true;
            } else if (gen.name().endsWith("_broken")) {
                gen.repair();
                applied = true;
            }
        }
        if (applied) {
            main.shrink(1);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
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