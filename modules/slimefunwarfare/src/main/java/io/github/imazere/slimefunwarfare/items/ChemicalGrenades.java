package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Filled chemical grenades: upstream {@code chemical.getItemId() + "_GRENADE"} pattern. */
public final class ChemicalGrenades {
    public static final SlimefunItemId NITROGEN_TRIIODIDE_GRENADE = id("nitrogen_triiodide_grenade");
    public static final SlimefunItemId AZIDOAZIDE_AZIDE_GRENADE = id("azidoazide_azide_grenade");
    public static final SlimefunItemId ARSENIC_GRENADE = id("arsenic_grenade");
    public static final SlimefunItemId PYRO_POWDER_GRENADE = id("pyro_powder_grenade");
    public static final SlimefunItemId THIOACETONE_GRENADE = id("thioacetone_grenade");
    public static final SlimefunItemId OSMIUM_DUST_GRENADE = id("osmium_dust_grenade");

    private ChemicalGrenades() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(NITROGEN_TRIIODIDE_GRENADE, "Chemical Grenade (Nitrogen Triiodide)"));
        bridge.registerBoundItem(items, item(AZIDOAZIDE_AZIDE_GRENADE, "Chemical Grenade (Azidoazide Azide)"));
        bridge.registerBoundItem(items, item(ARSENIC_GRENADE, "Chemical Grenade (Arsenic)"));
        bridge.registerBoundItem(items, item(PYRO_POWDER_GRENADE, "Chemical Grenade (Pyro Powder)"));
        bridge.registerBoundItem(items, item(THIOACETONE_GRENADE, "Chemical Grenade (Thioacetone)"));
        bridge.registerBoundItem(items, item(OSMIUM_DUST_GRENADE, "Chemical Grenade (Osmium Dust)"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        filled(recipes, NITROGEN_TRIIODIDE_GRENADE, Explosives.NITROGEN_TRIIODIDE);
        filled(recipes, AZIDOAZIDE_AZIDE_GRENADE, Explosives.AZIDOAZIDE_AZIDE);
        filled(recipes, ARSENIC_GRENADE, Explosives.ARSENIC);
        filled(recipes, PYRO_POWDER_GRENADE, Explosives.PYRO_POWDER);
        filled(recipes, THIOACETONE_GRENADE, Explosives.THIOACETONE);
        filled(recipes, OSMIUM_DUST_GRENADE, Components.OSMIUM_DUST);
    }

    private static void filled(RecipeRegistry recipes, SlimefunItemId grenade, SlimefunItemId chemical) {
        recipes.register(SlimefunRecipe.ofIngredients(
                grenade,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        RecipeIngredient.ofSlimefun(Explosives.GRENADE),
                        RecipeIngredient.ofSlimefun(chemical),
                        RecipeIngredient.EMPTY_SLOT,
                        RecipeIngredient.EMPTY_SLOT,
                        RecipeIngredient.EMPTY_SLOT,
                        RecipeIngredient.EMPTY_SLOT,
                        RecipeIngredient.EMPTY_SLOT,
                        RecipeIngredient.EMPTY_SLOT,
                        RecipeIngredient.EMPTY_SLOT)));
    }
}