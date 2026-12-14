package io.github.imazere.fluffymachines.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.altar.AncientAltarRitual;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.MenuSlotSpec;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Electric auto-crafter that pulls recipes by {@link RecipeType} each cycle and, when a live
 * {@link BlockMenu} exists at the machine location, matches INPUT stacks and writes OUTPUT.
 */
public final class AutoRecipePullLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeType recipeType;
    private final RecipeRegistry recipes;
    private final BlockMenuRegistry menus;
    private final MachineLocation location;
    private int progress;
    private int cycles;
    private int crafts;
    private int catalogPulls;

    public AutoRecipePullLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeType recipeType,
            RecipeRegistry recipes,
            BlockMenuRegistry menus,
            MachineLocation location) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipeType = Objects.requireNonNull(recipeType, "recipeType");
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.menus = Objects.requireNonNull(menus, "menus");
        this.location = Objects.requireNonNull(location, "location");
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public RecipeType recipeType() {
        return recipeType;
    }

    public int cycles() {
        return cycles;
    }

    public int crafts() {
        return crafts;
    }

    public int catalogPulls() {
        return catalogPulls;
    }

    public MachineLocation location() {
        return location;
    }

    public int progress() {
        return progress;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        // Catalog pull: keep RecipeType-indexed recipes warm for this machine.
        if (!recipes.byType(recipeType).isEmpty()) {
            catalogPulls++;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        cycles++;
        Optional<BlockMenu> menu = menus.get(location);
        if (menu.isPresent()) {
            tryCraft(menu.get());
        }
        return 1;
    }

    private void tryCraft(BlockMenu menu) {
        List<LogicalItemStack> inputs = inputStacks(menu);
        Optional<SlimefunRecipe> match = findRecipe(inputs);
        if (match.isEmpty()) {
            return;
        }
        if (!hasOutputSpace(menu, match.get().result())) {
            return;
        }
        consumeInputs(menu);
        placeOutput(menu, LogicalItemStack.ofSlimefun(match.get().result(), 1));
        crafts++;
    }

    private Optional<SlimefunRecipe> findRecipe(List<LogicalItemStack> inputs) {
        if (recipeType.equals(RecipeType.ANCIENT_ALTAR)) {
            return AncientAltarRitual.findRecipe(recipes, inputs);
        }
        if (recipeType.equals(RecipeType.ARMOR_FORGE)) {
            for (SlimefunRecipe recipe : recipes.byType(recipeType)) {
                if (RecipeMatcher.matchesShaped(recipe, inputs)) {
                    return Optional.of(recipe);
                }
            }
            return Optional.empty();
        }
        return recipes.findShapeless(recipeType, inputs);
    }

    private static List<LogicalItemStack> inputStacks(BlockMenu menu) {
        // Sorted by slot index — Map.copyOf(preset slots) iteration is unstable across JVMs,
        // and AncientAltarRitual treats offerings.getFirst() as the catalyst.
        List<MenuSlotSpec> inputs = inputSlotSpecs(menu);
        List<LogicalItemStack> stacks = new ArrayList<>(inputs.size());
        for (MenuSlotSpec spec : inputs) {
            stacks.add(menu.get(spec.index()));
        }
        return stacks;
    }

    private static void consumeInputs(BlockMenu menu) {
        for (MenuSlotSpec spec : inputSlotSpecs(menu)) {
            LogicalItemStack stack = menu.get(spec.index());
            if (!stack.isEmpty()) {
                menu.set(spec.index(), stack.withCount(stack.count() - 1));
            }
        }
    }

    private static boolean hasOutputSpace(BlockMenu menu, io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        LogicalItemStack want = LogicalItemStack.ofSlimefun(result, 1);
        for (MenuSlotSpec spec : outputSlotSpecs(menu)) {
            LogicalItemStack current = menu.get(spec.index());
            if (current.isEmpty() || (current.sameItem(want) && current.count() < 64)) {
                return true;
            }
        }
        return false;
    }

    private static void placeOutput(BlockMenu menu, LogicalItemStack stack) {
        for (MenuSlotSpec spec : outputSlotSpecs(menu)) {
            LogicalItemStack current = menu.get(spec.index());
            if (current.isEmpty()) {
                menu.set(spec.index(), stack);
                return;
            }
            if (current.sameItem(stack) && current.count() < 64) {
                menu.set(spec.index(), current.withCount(current.count() + stack.count()));
                return;
            }
        }
    }

    private static List<MenuSlotSpec> inputSlotSpecs(BlockMenu menu) {
        List<MenuSlotSpec> inputs = new ArrayList<>();
        for (MenuSlotSpec spec : menu.preset().slots()) {
            if (spec.role() == MenuSlotRole.INPUT) {
                inputs.add(spec);
            }
        }
        inputs.sort((a, b) -> Integer.compare(a.index(), b.index()));
        return inputs;
    }

    private static List<MenuSlotSpec> outputSlotSpecs(BlockMenu menu) {
        List<MenuSlotSpec> outputs = new ArrayList<>();
        for (MenuSlotSpec spec : menu.preset().slots()) {
            if (spec.role() == MenuSlotRole.OUTPUT) {
                outputs.add(spec);
            }
        }
        outputs.sort((a, b) -> Integer.compare(a.index(), b.index()));
        return outputs;
    }
}
