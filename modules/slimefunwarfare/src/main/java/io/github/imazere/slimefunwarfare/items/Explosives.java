package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Explosives {
    public static final SlimefunItemId PYRO_POWDER = id("pyro_powder");
    public static final SlimefunItemId LIQUID_AIR = id("liquid_air");
    public static final SlimefunItemId LIQUID_NITROGEN = id("liquid_nitrogen");
    public static final SlimefunItemId PURIFIED_LIQUID_NITROGEN = id("purified_liquid_nitrogen");
    public static final SlimefunItemId THIOACETONE = id("thioacetone");
    public static final SlimefunItemId NITROGEN_TRIIODIDE = id("nitrogen_triiodide");
    public static final SlimefunItemId AZIDOAZIDE_AZIDE = id("azidoazide_azide");
    public static final SlimefunItemId ARSENIC = id("arsenic");
    public static final SlimefunItemId ENRICHED_URANIUM = id("enriched_uranium");
    public static final SlimefunItemId GRENADE = id("grenade");
    public static final SlimefunItemId REINFORCED_CONCRETE = id("reinforced_concrete");
    public static final SlimefunItemId NUCLEAR_BOMB = id("nuclear_bomb");

    private Explosives() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(PYRO_POWDER, "Pyro Powder"));
        bridge.registerBoundItem(items, item(LIQUID_AIR, "Liquid Air"));
        bridge.registerBoundItem(items, item(LIQUID_NITROGEN, "Liquid Nitrogen"));
        bridge.registerBoundItem(items, item(PURIFIED_LIQUID_NITROGEN, "Purified Liquid Nitrogen"));
        bridge.registerBoundItem(items, item(THIOACETONE, "Thioacetone"));
        bridge.registerBoundItem(items, item(NITROGEN_TRIIODIDE, "Nitrogen Triiodide"));
        bridge.registerBoundItem(items, item(AZIDOAZIDE_AZIDE, "Azidoazide Azide"));
        bridge.registerBoundItem(items, item(ARSENIC, "Arsenic"));
        bridge.registerBoundItem(items, item(ENRICHED_URANIUM, "Enriched Uranium"));
        bridge.registerBoundItem(items, item(GRENADE, "Chemical Grenade"));
        bridge.registerBoundItem(items, item(REINFORCED_CONCRETE, "Reinforced Concrete"));
        bridge.registerBoundItem(items, item(NUCLEAR_BOMB, "Nuclear Bomb"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(PYRO_POWDER, RecipeType.GRIND_STONE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LIQUID_AIR, Machines.AIR_LIQUEFIER_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LIQUID_NITROGEN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LIQUID_AIR)));
        recipes.register(new SlimefunRecipe(PURIFIED_LIQUID_NITROGEN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LIQUID_NITROGEN)));
        recipes.register(new SlimefunRecipe(NITROGEN_TRIIODIDE, Machines.EXPLOSIVE_SYNTH_TYPE, List.of(LIQUID_NITROGEN)));
        recipes.register(new SlimefunRecipe(AZIDOAZIDE_AZIDE, Machines.EXPLOSIVE_SYNTH_TYPE, List.of(PURIFIED_LIQUID_NITROGEN)));
        recipes.register(new SlimefunRecipe(ARSENIC, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THIOACETONE, Machines.EXPLOSIVE_SYNTH_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ENRICHED_URANIUM, Machines.BOOMINATOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GRENADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(PYRO_POWDER)));
        recipes.register(new SlimefunRecipe(REINFORCED_CONCRETE, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(NUCLEAR_BOMB, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ENRICHED_URANIUM)));
    }
}
