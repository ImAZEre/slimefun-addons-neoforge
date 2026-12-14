package io.github.imazere.dynatech.bridge;

import java.util.Optional;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.slimefun.registry.ModDataComponents;

/** Captures bees with the scoop (upstream entity interact + rechargeable drain). */
@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaScoopGameEvents {
    public static final float MAX_CHARGE = 512F;
    public static final float CAPTURE_COST = 8F;

    private DynaScoopGameEvents() {}

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        if (!BuiltInRegistries.ENTITY_TYPE
                .getKey(event.getTarget().getType())
                .equals(Identifier.parse("minecraft:bee"))) {
            return;
        }
        ItemStack held = event.getItemStack();
        Optional<io.github.imazere.slimefun.api.item.SlimefunItemId> id =
                LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (id.isEmpty() || !Materials.SCOOP.equals(id.get())) {
            return;
        }
        float charge = charge(held);
        if (charge < CAPTURE_COST) {
            return;
        }
        held.set(ModDataComponents.ITEM_CHARGE.get(), charge - CAPTURE_COST);
        MinecraftItemBridge bridge;
        try {
            bridge = Slimefun.getInstance().itemBridge();
        } catch (IllegalStateException ignored) {
            return;
        }
        ItemStack bee =
                bridge.get(Materials.BEE).map(b -> new ItemStack(b.item().get())).orElse(ItemStack.EMPTY);
        if (!bee.isEmpty()) {
            Player player = event.getEntity();
            if (!player.getInventory().add(bee)) {
                net.minecraft.world.entity.item.ItemEntity drop =
                        new net.minecraft.world.entity.item.ItemEntity(
                                player.level(), player.getX(), player.getY(), player.getZ(), bee);
                player.level().addFreshEntity(drop);
            }
        }
        event.getTarget().discard();
        runtime.scoopCaptures().incrementAndGet();
        event.setCanceled(true);
    }

    static float charge(ItemStack stack) {
        Float stored = stack.get(ModDataComponents.ITEM_CHARGE.get());
        return stored == null ? MAX_CHARGE : stored;
    }
}