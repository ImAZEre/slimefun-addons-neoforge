package io.github.imazere.dynatech.machines;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Culinary / chipping / stardust generators: scans menu fuel slots and inserts energy when a known
 * fuel is consumed.
 */
public final class FuelGeneratorLogic implements TickingMachine {
    public record FuelSpec(long energyPerItem, int ticksPerItem) {}

    private static final Map<String, FuelSpec> CULINARY = culinaryFuels();
    private static final Map<String, FuelSpec> CHIPPING = chippingFuels();
    private static final Map<String, FuelSpec> STARDUST = stardustFuels();

    private final String key;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final Map<String, FuelSpec> fuels;
    private final Supplier<Optional<BlockMenu>> menu;
    private int burnTicks;
    private long burstPerTick;
    private int burns;
    private long generated;

    public FuelGeneratorLogic(
            String key,
            EnergyNode energy,
            long energyPerTick,
            Map<String, FuelSpec> fuels,
            Supplier<Optional<BlockMenu>> menu) {
        this.key = Objects.requireNonNull(key, "key");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.fuels = Map.copyOf(Objects.requireNonNull(fuels, "fuels"));
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public static FuelGeneratorLogic culinary(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        return new FuelGeneratorLogic("food_generator", energy, 16L, CULINARY, menu);
    }

    public static FuelGeneratorLogic chipping(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        return new FuelGeneratorLogic("durability_generator", energy, 8L, CHIPPING, menu);
    }

    public static FuelGeneratorLogic stardust(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        return new FuelGeneratorLogic("stardust_generator", energy, 1024L, STARDUST, menu);
    }

    public String key() {
        return key;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int burns() {
        return burns;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        if (burnTicks <= 0) {
            if (!tryConsumeFuel()) {
                long inserted = energy.insert(energyPerTick);
                if (inserted > 0) {
                    generated += inserted;
                    return 1;
                }
                return 0;
            }
        }
        long rate = burstPerTick > 0 ? burstPerTick : energyPerTick;
        long inserted = energy.insert(rate);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        burnTicks--;
        return 1;
    }

    private boolean tryConsumeFuel() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return false;
        }
        BlockMenu blockMenu = live.get();
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            if (blockMenu.preset().slot(slot).orElseThrow().role() != MenuSlotRole.INPUT) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<String> vanilla = stack.vanillaItemId();
            if (vanilla.isEmpty()) {
                Optional<SlimefunItemId> sf = stack.slimefunId();
                if (sf.isPresent() && Materials.STAR_DUST.equals(sf.get())) {
                    consumeSlot(blockMenu, slot, stack);
                    burstPerTick = STARDUST.get("_sf").energyPerItem();
                    burnTicks = STARDUST.get("_sf").ticksPerItem();
                    burns++;
                    return true;
                }
                continue;
            }
            FuelSpec spec = fuels.get(vanilla.get());
            if (spec == null) {
                continue;
            }
            consumeSlot(blockMenu, slot, stack);
            burstPerTick = spec.energyPerItem() / Math.max(1, spec.ticksPerItem());
            burnTicks = spec.ticksPerItem();
            burns++;
            return true;
        }
        return false;
    }

    private static void consumeSlot(BlockMenu menu, int slot, LogicalItemStack stack) {
        if (stack.count() <= 1) {
            menu.clear(slot);
        } else {
            menu.set(slot, stack.withCount(stack.count() - 1));
        }
    }

    private static Map<String, FuelSpec> culinaryFuels() {
        Map<String, FuelSpec> map = new LinkedHashMap<>();
        map.put("minecraft:potato", new FuelSpec(16L, 2));
        map.put("minecraft:carrot", new FuelSpec(24L, 3));
        map.put("minecraft:apple", new FuelSpec(40L, 5));
        map.put("minecraft:golden_apple", new FuelSpec(80L, 8));
        map.put("minecraft:cooked_beef", new FuelSpec(32L, 4));
        return map;
    }

    private static Map<String, FuelSpec> chippingFuels() {
        Map<String, FuelSpec> map = new LinkedHashMap<>();
        map.put("minecraft:iron_pickaxe", new FuelSpec(64L, 4));
        map.put("minecraft:iron_axe", new FuelSpec(48L, 4));
        map.put("minecraft:golden_pickaxe", new FuelSpec(32L, 2));
        return map;
    }

    private static Map<String, FuelSpec> stardustFuels() {
        Map<String, FuelSpec> map = new LinkedHashMap<>();
        map.put("_sf", new FuelSpec(4096L, 4));
        return map;
    }
}