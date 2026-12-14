package io.github.imazere.galactifun.atmosphere;

import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.world.item.ItemStack;

import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Re-applies suit upgrade components after {@code MachineBlockEntity} menu sync wipes them. */
public final class GalSuitUpgradePersist {
    public record Stats(int heat, int cold, int radiation) {}

    private final ConcurrentHashMap<Key, Stats> bySlot = new ConcurrentHashMap<>();

    public void remember(MachineLocation location, int slot, Stats stats) {
        bySlot.put(new Key(location, slot), stats);
    }

    public void apply(MachineLocation location, int slot, ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        Stats stats = bySlot.get(new Key(location, slot));
        if (stats == null || !isSuit(stack)) {
            return;
        }
        stack.set(GalModDataComponents.HEAT_UPGRADES.get(), stats.heat());
        stack.set(GalModDataComponents.COLD_UPGRADES.get(), stats.cold());
        stack.set(GalModDataComponents.RADIATION_UPGRADES.get(), stats.radiation());
    }

    private static boolean isSuit(ItemStack stack) {
        return LogicalItemStackBridge.fromItemStack(stack)
                .slimefunId()
                .map(
                        id ->
                                id.equals(RocketsAndSuits.SPACE_SUIT_HELMET)
                                        || id.equals(RocketsAndSuits.SPACE_SUIT_CHEST)
                                        || id.equals(RocketsAndSuits.SPACE_SUIT_PANTS)
                                        || id.equals(RocketsAndSuits.SPACE_SUIT_BOOTS))
                .orElse(false);
    }

    private record Key(MachineLocation location, int slot) {}
}
