package io.github.imazere.advancedtech.bridge;

import java.util.Optional;
import java.util.Set;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.advancedtech.listeners.AdvancedTechListeners;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Fire Cake right-click FX + AdvancedTech radioactive inventory damage (hazmat-gated).
 */
@EventBusSubscriber(modid = AdvancedTech.MOD_ID)
public final class AdvancedTechPlayerEvents {
    private static final Set<String> RADIOACTIVE = Set.copyOf(UpstreamBaseItems.RADIOACTIVE_PATHS);
    private static final Set<String> HAZMAT = Set.of(
            "scuba_helmet",
            "hazmat_chestplate",
            "hazmat_leggings",
            "rubber_boots");
    private static final int FIRE_TICKS = 5 * 20;

    private AdvancedTechPlayerEvents() {}

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide()) {
            return;
        }
        MinecraftItemBridge bridge;
        try {
            bridge = AdvancedTech.getInstance().itemBridge();
        } catch (IllegalStateException ignored) {
            return;
        }
        // Fire cake is a BoundBlock — interact targets the placed block item id via block state binding.
        Optional<SlimefunItemId> held = LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        // Prefer matching the clicked AdvancedTech fire cake block through slimefun block id on hand empty/any.
        // Upstream fires when right-clicking the placed Fire Cake block itself.
        if (!isFireCakeBlock(bridge, event)) {
            return;
        }
        Player player = event.getEntity();
        // Upstream FireCake.onBlockRightClick message + 5s fire.
        player.sendSystemMessage(Component.literal("Uh Oh! You Right Clicked the FIRE CAKE!"));
        player.setRemainingFireTicks(FIRE_TICKS);
        AdvancedTechListeners.FIRE_CAKE_USES.incrementAndGet();
        event.setCanceled(true);
        if (held.isPresent()) {
            // no-op: held item unused
        }
    }

    private static boolean isFireCakeBlock(MinecraftItemBridge bridge, PlayerInteractEvent.RightClickBlock event) {
        return bridge.get(UpstreamBaseItems.FIRE_CAKE)
                .flatMap(binding -> binding.block())
                .map(deferred -> deferred.get().equals(event.getLevel().getBlockState(event.getPos()).getBlock()))
                .orElse(false);
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.tickCount % 40 != 0) {
            return;
        }
        if (wearingFullHazmat(player)) {
            return;
        }
        if (!carryingRadioactive(player)) {
            return;
        }
        player.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 1, true, true));
        player.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0, true, true));
    }

    private static boolean carryingRadioactive(Player player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
            if (id.filter(sf -> AdvancedTech.MOD_ID.equals(sf.namespace()) && RADIOACTIVE.contains(sf.path()))
                    .isPresent()) {
                return true;
            }
        }
        return false;
    }

    private static boolean wearingFullHazmat(Player player) {
        return isHazmat(player.getItemBySlot(EquipmentSlot.HEAD))
                && isHazmat(player.getItemBySlot(EquipmentSlot.CHEST))
                && isHazmat(player.getItemBySlot(EquipmentSlot.LEGS))
                && isHazmat(player.getItemBySlot(EquipmentSlot.FEET));
    }

    private static boolean isHazmat(ItemStack stack) {
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
        return id.filter(sf -> HAZMAT.contains(sf.path())).isPresent();
    }
}
