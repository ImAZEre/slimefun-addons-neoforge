package io.github.imazere.dynatech.machines;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Growth chambers convert menu inputs using registered {@link RecipeType} rows, with dimension
 * variants (ocean / nether / end) backed by extra recipe maps.
 */
public final class GrowthChamberLogic implements TickingMachine {
    public static final long MK1_ENERGY_PER_TICK = 32L;
    public static final int MK1_TICKS_PER_CYCLE = 20;
    public static final long MK2_ENERGY_PER_TICK = 48L;
    public static final int MK2_TICKS_PER_CYCLE = 10;

    public static final RecipeType OVERWORLD_TYPE = new RecipeType(DynaTech.MOD_ID, "growth_chamber");
    public static final RecipeType OCEAN_TYPE = new RecipeType(DynaTech.MOD_ID, "growth_chamber_ocean");
    public static final RecipeType NETHER_TYPE = new RecipeType(DynaTech.MOD_ID, "growth_chamber_nether");
    public static final RecipeType END_TYPE = new RecipeType(DynaTech.MOD_ID, "growth_chamber_end");

    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeRegistry recipes;
    private final RecipeType recipeType;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int growthCycles;
    private int crafts;

    public GrowthChamberLogic(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.recipeType = Objects.requireNonNull(recipeType, "recipeType");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public static GrowthChamberLogic mk1(EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK1_ENERGY_PER_TICK, MK1_TICKS_PER_CYCLE, recipes, OVERWORLD_TYPE, menu);
    }

    public static GrowthChamberLogic mk2(EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK2_ENERGY_PER_TICK, MK2_TICKS_PER_CYCLE, recipes, OVERWORLD_TYPE, menu);
    }

    public static GrowthChamberLogic mk1Ocean(
            EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK1_ENERGY_PER_TICK, MK1_TICKS_PER_CYCLE, recipes, OCEAN_TYPE, menu);
    }

    public static GrowthChamberLogic mk2Ocean(
            EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK2_ENERGY_PER_TICK, MK2_TICKS_PER_CYCLE, recipes, OCEAN_TYPE, menu);
    }

    public static GrowthChamberLogic mk1Nether(
            EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK1_ENERGY_PER_TICK, MK1_TICKS_PER_CYCLE, recipes, NETHER_TYPE, menu);
    }

    public static GrowthChamberLogic mk2Nether(
            EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK2_ENERGY_PER_TICK, MK2_TICKS_PER_CYCLE, recipes, NETHER_TYPE, menu);
    }

    public static GrowthChamberLogic mk1End(
            EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK1_ENERGY_PER_TICK, MK1_TICKS_PER_CYCLE, recipes, END_TYPE, menu);
    }

    public static GrowthChamberLogic mk2End(
            EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        return new GrowthChamberLogic(
                energy, MK2_ENERGY_PER_TICK, MK2_TICKS_PER_CYCLE, recipes, END_TYPE, menu);
    }

    public static void registerRecipeTypes(RecipeRegistry recipes) {
        recipes.registerType(OVERWORLD_TYPE);
        recipes.registerType(OCEAN_TYPE);
        recipes.registerType(NETHER_TYPE);
        recipes.registerType(END_TYPE);
    }

    public static void registerDefaultRecipes(RecipeRegistry recipes) {
        registerRecipeTypes(recipes);
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int ticksPerCycle() {
        return ticksPerCycle;
    }

    public int progress() {
        return progress;
    }

    public int growthCycles() {
        return growthCycles;
    }

    public int crafts() {
        return crafts;
    }

    public RecipeType recipeType() {
        return recipeType;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        growthCycles++;
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        if (tryMapCraft(live.get())) {
            crafts++;
        }
        return 1;
    }

    private boolean tryMapCraft(BlockMenu blockMenu) {
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role = blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            Optional<String> in = stack.vanillaItemId();
            if (in.isEmpty()) {
                continue;
            }
            List<LogicalItemStack> outs = fallbackOutputs(recipeType).get(in.get());
            if (outs == null || outs.isEmpty()) {
                continue;
            }
            for (LogicalItemStack out : outs) {
                if (MenuProcessing.insertOutput(blockMenu, out) != 0) {
                    return false;
                }
            }
            if (stack.count() <= 1) {
                blockMenu.clear(slot);
            } else {
                blockMenu.set(slot, stack.withCount(stack.count() - 1));
            }
            return true;
        }
        return false;
    }

    private static Map<String, List<LogicalItemStack>> fallbackOutputs(RecipeType type) {
        return VARIANT_OUTPUTS.getOrDefault(type, OVERWORLD_OUTPUTS);
    }

    private static final Map<String, List<LogicalItemStack>> OVERWORLD_OUTPUTS = Map.of(
            "minecraft:wheat_seeds",
            List.of(LogicalItemStack.ofVanilla("minecraft:wheat", 3)),
            "minecraft:cocoa_beans",
            List.of(LogicalItemStack.ofVanilla("minecraft:cocoa_beans", 3)));

    private static final Map<String, List<LogicalItemStack>> OCEAN_OUTPUTS = Map.of(
            "minecraft:kelp",
            List.of(LogicalItemStack.ofVanilla("minecraft:kelp", 3)),
            "minecraft:seagrass",
            List.of(LogicalItemStack.ofVanilla("minecraft:seagrass", 3)));

    private static final Map<String, List<LogicalItemStack>> NETHER_OUTPUTS =
            Map.of("minecraft:nether_wart", List.of(LogicalItemStack.ofVanilla("minecraft:nether_wart", 3)));

    private static final Map<String, List<LogicalItemStack>> END_OUTPUTS =
            Map.of("minecraft:chorus_flower", List.of(LogicalItemStack.ofVanilla("minecraft:chorus_fruit", 2)));

    private static final Map<RecipeType, Map<String, List<LogicalItemStack>>> VARIANT_OUTPUTS;

    static {
        VARIANT_OUTPUTS = new LinkedHashMap<>();
        VARIANT_OUTPUTS.put(OVERWORLD_TYPE, OVERWORLD_OUTPUTS);
        VARIANT_OUTPUTS.put(OCEAN_TYPE, OCEAN_OUTPUTS);
        VARIANT_OUTPUTS.put(NETHER_TYPE, NETHER_OUTPUTS);
        VARIANT_OUTPUTS.put(END_TYPE, END_OUTPUTS);
    }

}