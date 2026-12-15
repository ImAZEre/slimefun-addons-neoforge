package io.github.imazere.sfcalc.calc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

class SFCalcCalculatorTest {
    private SlimefunApi api;
    private Calculator calculator;

    private SlimefunItemId dust;
    private SlimefunItemId ingot;
    private SlimefunItemId alloy;
    private SlimefunItemId shapedWinner;
    private SlimefunItemId shapelessLoser;

    @BeforeEach
    void setUp() {
        api = SlimefunApi.createDefault();
        calculator = new Calculator(api);

        dust = id("sfcalc:dust");
        ingot = id("sfcalc:ingot");
        alloy = id("sfcalc:alloy");
        shapedWinner = id("sfcalc:shaped_pick");
        shapelessLoser = id("sfcalc:bag_pick");

        register(dust, "Dust");
        register(ingot, "Ingot");
        register(alloy, "Alloy");
        register(shapedWinner, "Shaped Pick");
        register(shapelessLoser, "Shapeless Pick");

        api.recipes().register(SlimefunRecipe.ofIngredients(
                ingot,
                RecipeType.GRIND_STONE,
                RecipeIngredient.ofVanilla("minecraft:iron_ingot", 1)));

        api.recipes().register(SlimefunRecipe.ofIngredients(
                alloy,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ingot, 2),
                RecipeIngredient.ofSlimefun(dust, 1)));

        SlimefunItemId lineIng = id("sfcalc:line_ingot");
        register(lineIng, "Line Ingot");
        api.recipes().register(SlimefunRecipe.ofIngredients(
                shapedWinner,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(lineIng),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(lineIng),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(lineIng),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));

        api.recipes().register(SlimefunRecipe.ofIngredients(
                shapelessLoser,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(lineIng, 3)));

        api.recipes().freeze();
    }

    @Test
    void winningRecipeUsesFindCraftingNotFirstRegistration() {
        Optional<SlimefunRecipe> winner = calculator.winningRecipe(shapedWinner);
        assertTrue(winner.isPresent());
        assertEquals(shapedWinner, winner.get().result());
        assertEquals(9, winner.get().ingredients().size());
    }

    @Test
    void registryFindCraftingIdentityForShapedFixture() {
        RecipeRegistry registry = api.recipes();
        List<LogicalItemStack> grid = List.of(
                LogicalItemStack.EMPTY,
                LogicalItemStack.ofSlimefun(id("sfcalc:line_ingot"), 1),
                LogicalItemStack.EMPTY,
                LogicalItemStack.ofSlimefun(id("sfcalc:line_ingot"), 1),
                LogicalItemStack.EMPTY,
                LogicalItemStack.ofSlimefun(id("sfcalc:line_ingot"), 1),
                LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY);
        assertEquals(
                shapedWinner,
                registry.findCrafting(RecipeType.ENHANCED_CRAFTING_TABLE, grid).orElseThrow().result());
    }

    @Test
    void aggregatesNestedRecipesWithMultipliers() {
        Map<String, Long> totals = calculator.calculate(alloy, 2L);
        assertTrue(!totals.containsKey(ingot.toString()) || totals.get(ingot.toString()) <= 0L);
        assertEquals(2L, totals.get(dust.toString()));
        assertEquals(4L, totals.get("minecraft:iron_ingot"));
    }

    @Test
    void blacklistedRecipeTypesStopFurtherUncraft() {
        calculator.addBlacklistedRecipeType(RecipeType.GRIND_STONE);
        Map<String, Long> totals = calculator.calculate(alloy, 1L);
        assertEquals(2L, totals.get(ingot.toString()));
        assertEquals(1L, totals.get(dust.toString()));
        assertTrue(!totals.containsKey("minecraft:iron_ingot"));
    }

    @Test
    void stringRegistryExposesUpstreamTemplates() {
        StringRegistry strings = calculator.strings();
        assertTrue(strings.header().contains("%s"));
        assertTrue(strings.headerAmount().contains("%s"));
        assertTrue(strings.amount().contains("%s"));
        assertTrue(strings.needed().contains("%s"));
        assertTrue(strings.stack().contains("%s"));
        assertTrue(strings.notFound().contains("%s"));
        assertTrue(strings.usage().contains("/sfcalc"));
    }

    private void register(SlimefunItemId id, String name) {
        api.items().register(new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String raw) {
        return SlimefunItemId.parse(raw);
    }
}