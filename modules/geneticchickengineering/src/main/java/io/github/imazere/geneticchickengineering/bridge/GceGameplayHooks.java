package io.github.imazere.geneticchickengineering.bridge;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.Prediction;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.geneticchickengineering.tools.GceItemBehaviors;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** NeoForge bridge: chicken-net entity capture → pocket chicken drop with encoded genetics. */
public final class GceGameplayHooks {
    private GceGameplayHooks() {}

    public static void register() {
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.register(GceGameplayHooks.class);
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!BuiltInRegistries.ENTITY_TYPE.getKey(event.getTarget().getType())
                .toString()
                .equals("minecraft:chicken")) {
            return;
        }
        Player player = event.getEntity();
        ItemStack held = player.getItemInHand(event.getHand());
        LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(held);
        if (logical.slimefunId().filter(UpstreamGce.CHICKEN_NET::equals).isEmpty()) {
            return;
        }
        event.setCanceled(true);
        event.getTarget().discard();
        LogicalItemStack pocket = GceItemBehaviors.captureWildChicken();
        ItemStack drop = LogicalItemStackBridge.toItemStack(pocket);
        if (!drop.isEmpty()) {
            player.drop(drop, false, Prediction.PREDICTED);
        }
    }
}