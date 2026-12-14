package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.ElectricKitchenChefLogic;
import io.github.imazere.gastronomicon.machines.GastroFilteredMenuProcessing;
import io.github.imazere.gastronomicon.machines.MultiStoveMachineLogic;
import io.github.imazere.gastronomicon.machines.MultiStoveToolRequirements;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GastroMenuMatcherTest {
    @Test
    void breadLoafMatchesElectricStoveWithTwoInputs() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge = bridge();
        GastroContent.register(api, bridge);

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.ELECTRIC_STOVE);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.DOUGH, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(Materials.YEAST, 1));

        assertTrue(
                api.recipes()
                        .findShapeless(
                                Machines.ELECTRIC_STOVE_TYPE,
                                List.of(
                                        LogicalItemStack.ofSlimefun(Materials.DOUGH, 1),
                                        LogicalItemStack.ofSlimefun(Materials.YEAST, 1)))
                        .filter(r -> r.result().equals(Materials.BREAD_LOAF))
                        .isPresent());
        assertTrue(
                GastroFilteredMenuProcessing.findRecipe(
                                api.recipes(), Machines.ELECTRIC_STOVE_TYPE, menu, Set.of(10, 11))
                        .filter(r -> r.result().equals(Materials.BREAD_LOAF))
                        .isPresent());
    }

    @Test
    void multiStoveToolSlotDoesNotBreakFriedEggMatch() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 1, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.MULTI_STOVE);
        menu.set(MultiStoveToolRequirements.TOOL_SLOT, LogicalItemStack.ofSlimefun(Tools.FRYING_PAN, 1));
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:egg", 1));

        assertTrue(
                GastroFilteredMenuProcessing.findRecipe(
                                api.recipes(), Machines.MULTI_STOVE_TYPE, menu, MultiStoveMachineLogic.RECIPE_INPUT_SLOTS)
                        .filter(r -> r.result().equals(Foods.FRIED_EGG))
                        .isPresent());
    }

    @Test
    void electricKitchenAndroidSlotExcludedFromIngredientCount() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 2, 64, 0);
        BlockMenu menu = api.menus().create(loc, Machines.ELECTRIC_KITCHEN);
        menu.set(17, LogicalItemStack.ofVanilla("minecraft:player_head", 64));
        menu.set(10, LogicalItemStack.ofSlimefun(Crops.PEAS, 1));
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:carrot", 1));
        menu.set(12, LogicalItemStack.ofVanilla("minecraft:chicken", 1));
        menu.set(19, LogicalItemStack.ofVanilla("minecraft:water_bucket", 1));

        Optional<SlimefunRecipe> matched = Optional.empty();
        for (RecipeType stationType : Machines.kitchenStationTypes()) {
            Optional<SlimefunRecipe> candidate =
                    GastroFilteredMenuProcessing.findRecipe(
                            api.recipes(),
                            stationType,
                            menu,
                            ElectricKitchenChefLogic.RECIPE_INPUT_SLOTS);
            if (candidate.isPresent() && candidate.get().result().equals(Foods.CHICKEN_SOUP)) {
                matched = candidate;
                break;
            }
        }
        assertTrue(matched.isPresent());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}