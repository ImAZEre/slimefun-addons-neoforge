package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Probe: ItemSetup stations, ExoticGarden/Slimefun ids, tools excluded, containers consumed. */
class GastroItemSetupRecipesTest {
    @Test
    void doughUsesWheatFlourAndWaterPotionOnWorkbench() {
        SlimefunRecipe dough = recipe(Materials.DOUGH);
        assertEquals(Machines.CULINARY_WORKBENCH_TYPE, dough.type());
        assertTrue(hasSlimefun(dough, GastroCrossAddonIds.WHEAT_FLOUR));
        assertTrue(hasVanilla(dough, "minecraft:potion"));
    }

    @Test
    void toastIsVanillaBreadOnMultiStove() {
        SlimefunRecipe toast = recipe(Foods.TOAST);
        assertEquals(Machines.MULTI_STOVE_TYPE, toast.type());
        assertEquals(1, toast.ingredients().size());
        assertTrue(hasVanilla(toast, "minecraft:bread"));
    }

    @Test
    void greekSaladUsesExoticGardenTomatoAndBowl() {
        SlimefunRecipe salad = recipe(Foods.GREEK_SALAD);
        assertEquals(Machines.CULINARY_WORKBENCH_TYPE, salad.type());
        assertTrue(hasSlimefun(salad, GastroCrossAddonIds.EG_TOMATO));
        assertTrue(hasVanilla(salad, "minecraft:bowl"));
        assertTrue(hasSlimefun(salad, GastroCrossAddonIds.CHEESE));
    }

    @Test
    void enchantedGoldenCarrotUsesGold24kBlockRing() {
        SlimefunRecipe carrot = recipe(RemainingDishes.ENCHANTED_GOLDEN_CARROT);
        assertEquals(Machines.CULINARY_WORKBENCH_TYPE, carrot.type());
        long gold =
                carrot.ingredients().stream()
                        .filter(ing -> ing.slimefunId().filter(GastroCrossAddonIds.GOLD_24K_BLOCK::equals).isPresent())
                        .count();
        assertEquals(8, gold);
        assertTrue(hasVanilla(carrot, "minecraft:carrot"));
    }

    @Test
    void millAndKitchenThreeMatchUpstreamShapelessCounts() {
        SlimefunRecipe mill = recipe(Machines.MILL);
        long bars =
                mill.ingredients().stream()
                        .filter(ing -> ing.vanillaItemId().filter("minecraft:iron_bars"::equals).isPresent())
                        .count();
        assertEquals(2, bars);

        SlimefunRecipe kitchen = recipe(Machines.ELECTRIC_KITCHEN_III);
        assertTrue(hasSlimefun(kitchen, Machines.CHEF_ANDROID));
        assertTrue(hasSlimefun(kitchen, GastroCrossAddonIds.REINFORCED_PLATE));
        assertTrue(hasSlimefun(kitchen, Machines.ELECTRIC_KITCHEN_II));
    }

    @Test
    void fishingNetOneIsNineSteelWires() {
        SlimefunRecipe net = recipe(Machines.FISHING_NET_I);
        assertEquals(9, net.ingredients().size());
        assertTrue(net.ingredients().stream().allMatch(ing -> ing.slimefunId().isPresent()));
    }

    private static SlimefunRecipe recipe(SlimefunItemId result) {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());
        return api.recipes().recipes().stream()
                .filter(r -> r.result().equals(result))
                .filter(r -> !r.ingredients().isEmpty())
                .findFirst()
                .orElseThrow(() -> new AssertionError("missing crafted recipe for " + result));
    }

    private static boolean hasVanilla(SlimefunRecipe recipe, String vanillaId) {
        return recipe.ingredients().stream().anyMatch(ing -> ing.vanillaItemId().filter(vanillaId::equals).isPresent());
    }

    private static boolean hasSlimefun(SlimefunRecipe recipe, SlimefunItemId id) {
        return recipe.ingredients().stream().anyMatch(ing -> ing.slimefunId().filter(id::equals).isPresent());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}
