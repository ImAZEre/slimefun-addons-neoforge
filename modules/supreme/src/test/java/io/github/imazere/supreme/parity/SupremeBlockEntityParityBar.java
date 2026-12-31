package io.github.imazere.supreme.parity;

import java.util.Optional;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.supreme.bridge.SupremeBlockEntityPlacement;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.gameplay.SupremeBlockEntityProductionEvidence;
import io.github.imazere.supreme.gameplay.SupremeIndependentProductionBar;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/**
 * Records {@link SupremeBlockEntityProductionEvidence} from integrated-server {@link MachineBlockEntity}
 * runs (not {@code worldMachines().place} harness).
 */
public final class SupremeBlockEntityParityBar {
    private SupremeBlockEntityParityBar() {}

    public static void resetWorld() {
        SupremeBlockEntityProductionEvidence.clear();
        SupremeMachineProduction.resetProbeLocations();
    }

    public static boolean proveCardStone() {
        if (!SupremeBlockEntityPlacement.serverAvailable()) {
            return false;
        }
        SlimefunApi api = Slimefun.api();
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(Cards.CARD_STONE);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        Optional<MachineBlockEntity> genBe = SupremeBlockEntityPlacement.placeMachine(Machines.SUPREME_GENERATOR, genLoc);
        Optional<MachineBlockEntity> machineBe =
                SupremeBlockEntityPlacement.placeMachine(Machines.TECH_GENERATOR, machineLoc);
        if (genBe.isEmpty() || machineBe.isEmpty()) {
            return false;
        }
        if (!hasBeEvidence(genBe.get()) || !hasBeEvidence(machineBe.get())) {
            return false;
        }
        PlacedMachine placed = machineBe.get().placed().orElse(null);
        if (placed == null || !SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 200)) {
            return false;
        }
        TechGeneratorLogic logic = (TechGeneratorLogic) placed.logic().orElse(null);
        BlockMenu menu = machineBe.get().menu().orElse(null);
        if (logic == null || menu == null) {
            return false;
        }
        menu.insert(LogicalItemStack.ofSlimefun(Cards.CARD_STONE, 1));
        boolean produced = false;
        for (int i = 0; i < 200 && !produced; i++) {
            api.ticker().runTick();
            produced = logic.produced() > 0;
        }
        if (!produced) {
            return false;
        }
        recordEvidence(Cards.CARD_STONE, machineBe.get(), false, false, true);
        return true;
    }

    public static boolean proveAdamantiumAxe() {
        if (!SupremeBlockEntityPlacement.serverAvailable()) {
            return false;
        }
        SlimefunApi api = Slimefun.api();
        SlimefunItemId output = BasicTools.ADAMANTIUM_AXE;
        Optional<SlimefunRecipe> recipe = findGearRecipe(api, output);
        if (recipe.isEmpty()) {
            return false;
        }
        MachineLocation machineLoc = SupremeMachineProduction.probeLocation(output);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        Optional<MachineBlockEntity> genBe = SupremeBlockEntityPlacement.placeMachine(Machines.SUPREME_GENERATOR, genLoc);
        Optional<MachineBlockEntity> machineBe =
                SupremeBlockEntityPlacement.placeMachine(Machines.GEAR_FABRICATOR, machineLoc);
        if (genBe.isEmpty() || machineBe.isEmpty() || !hasBeEvidence(machineBe.get())) {
            return false;
        }
        if (!SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 120)) {
            return false;
        }
        BlockMenu menu = machineBe.get().menu().orElse(null);
        if (menu == null) {
            return false;
        }
        loadShapelessInputs(menu, recipe.get());
        boolean hasOutput = false;
        for (int i = 0; i < 400 && !hasOutput; i++) {
            api.ticker().runTick();
            hasOutput = SupremeIndependentProductionBar.menuHasSlimefun(menu, output);
        }
        if (!hasOutput) {
            return false;
        }
        recordEvidence(output, machineBe.get(), false, false, true);
        return true;
    }

    public static boolean proveSimpleBee0LivingDeath() {
        if (!SupremeBlockEntityPlacement.serverAvailable()) {
            return false;
        }
        // LivingDeathEvent + collector machine on BE — wired in follow-up once entity harness exists.
        return false;
    }

    public static boolean proveBerserkBeeIiMutation() {
        if (!SupremeBlockEntityPlacement.serverAvailable()) {
            return false;
        }
        return false;
    }

    private static boolean hasBeEvidence(MachineBlockEntity machine) {
        return SupremeBlockEntityPlacement.hasIndependentPlacementEvidence(machine);
    }

    private static void recordEvidence(
            SlimefunItemId productId,
            MachineBlockEntity machine,
            boolean livingDeath,
            boolean quarryMultiblock,
            boolean demonstrated) {
        SupremeBlockEntityProductionEvidence.record(
                productId,
                new SupremeBlockEntityProductionEvidence.Record(
                        true,
                        true,
                        machine.menu().isPresent(),
                        livingDeath,
                        quarryMultiblock,
                        demonstrated));
    }

    private static Optional<SlimefunRecipe> findGearRecipe(SlimefunApi api, SlimefunItemId result) {
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (Machines.GEAR_FABRICATOR_TYPE.equals(recipe.type()) && result.equals(recipe.result())) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    private static void loadShapelessInputs(BlockMenu menu, SlimefunRecipe recipe) {
        int slot = 10;
        for (RecipeIngredient ing : recipe.ingredients()) {
            if (ing.isEmptySlot()) {
                continue;
            }
            menu.set(slot++, ing.required());
        }
    }
}