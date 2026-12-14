package io.github.imazere.galactifun.items;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;

class GalChemicalReactorRecipesTest {
    @Test
    void registersUpstreamStyleReactions() {
        SlimefunApi api = SlimefunApi.createDefault();
        Machines.registerTypes(api.recipes());
        GalChemicalReactorRecipes.register(api.recipes(), api.catalog());

        assertTrue(
                RecipeMatcher.findShapeless(
                                api.recipes().recipes(),
                                Machines.CHEMICAL_REACTOR_TYPE,
                                List.of(LogicalItemStack.ofSlimefun(Gases.HYDROCARBONS, 1)))
                        .filter(r -> r.result().equals(Gases.METHANE))
                        .isPresent());
        assertTrue(
                RecipeMatcher.findShapeless(
                                api.recipes().recipes(),
                                Machines.CHEMICAL_REACTOR_TYPE,
                                List.of(
                                        LogicalItemStack.ofSlimefun(Gases.NITROGEN, 1),
                                        LogicalItemStack.ofSlimefun(Gases.HYDROGEN, 1),
                                        LogicalItemStack.ofSlimefun(Gases.HYDROGEN, 1),
                                        LogicalItemStack.ofSlimefun(Gases.HYDROGEN, 1)))
                        .filter(r -> r.result().equals(Gases.AMMONIA))
                        .isPresent());
    }
}