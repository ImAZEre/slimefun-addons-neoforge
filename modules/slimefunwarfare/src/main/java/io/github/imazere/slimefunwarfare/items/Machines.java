package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.List;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Machines {
    public static final RecipeType BULLET_PRESS_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "bullet_press");
    public static final RecipeType EXPLOSIVE_SYNTH_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "explosive_synthesizer");
    public static final RecipeType AIR_LIQUEFIER_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "air_liquefier");
    public static final RecipeType BOOMINATOR_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "boominator_9000");
    public static final RecipeType ION_SEPARATOR_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "ion_exchange_separator");
    public static final RecipeType METEOR_ATTRACTOR_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "meteor_attractor");
    public static final RecipeType ELEMENT_FORGE_TYPE = new RecipeType(SlimefunWarfare.MOD_ID, "element_forge");

    public static final SlimefunItemId BULLET_PRESS = id("bullet_press");
    public static final SlimefunItemId EXPLOSIVE_SYNTHESIZER = id("explosive_synthesizer");
    public static final SlimefunItemId ARMORY_BENCH = id("armory_bench");
    public static final SlimefunItemId AIR_LIQUEFIER = id("air_liquefier");
    public static final SlimefunItemId BOOMINATOR_9000 = id("boominator_9000");
    public static final SlimefunItemId ION_EXCHANGE_SEPARATOR = id("ion_exchange_separator");
    public static final SlimefunItemId METEOR_ATTRACTOR = id("meteor_attractor");
    public static final SlimefunItemId ELEMENTAL_REACTOR = id("elemental_reactor");
    public static final SlimefunItemId ELEMENT_FORGE = id("element_forge");
    public static final SlimefunItemId MODULE_MANIPULATOR = id("module_manipulator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(BULLET_PRESS_TYPE);
        recipes.registerType(EXPLOSIVE_SYNTH_TYPE);
        recipes.registerType(AIR_LIQUEFIER_TYPE);
        recipes.registerType(BOOMINATOR_TYPE);
        recipes.registerType(ION_SEPARATOR_TYPE);
        recipes.registerType(METEOR_ATTRACTOR_TYPE);
        recipes.registerType(ELEMENT_FORGE_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(BULLET_PRESS, "Bullet Press"));
        bridge.registerBoundMachine(items, item(EXPLOSIVE_SYNTHESIZER, "Explosive Synthesizer"));
        bridge.registerBoundMachine(items, item(ARMORY_BENCH, "Armory Bench"));
        bridge.registerBoundMachine(items, item(AIR_LIQUEFIER, "Air Liquefier"));
        bridge.registerBoundMachine(items, item(BOOMINATOR_9000, "Boominator 9000"));
        bridge.registerBoundMachine(items, item(ION_EXCHANGE_SEPARATOR, "Ion Exchange Separator"));
        bridge.registerBoundMachine(items, item(METEOR_ATTRACTOR, "Meteor Attractor"));
        bridge.registerBoundMachine(items, item(ELEMENTAL_REACTOR, "Elemental Reactor"));
        bridge.registerBoundMachine(items, item(ELEMENT_FORGE, "Element Forge"));
        bridge.registerBoundMachine(items, item(MODULE_MANIPULATOR, "Module Manipulator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(BULLET_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE, Materials.GUN_BARREL)));
        recipes.register(new SlimefunRecipe(EXPLOSIVE_SYNTHESIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE, Materials.EXPLOSIVE_DUST)));
        recipes.register(new SlimefunRecipe(ARMORY_BENCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE, Materials.REINFORCED_CLOTH)));
        recipes.register(new SlimefunRecipe(AIR_LIQUEFIER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STEEL_PLATE)));
        recipes.register(new SlimefunRecipe(BOOMINATOR_9000, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Explosives.ENRICHED_URANIUM)));
        recipes.register(new SlimefunRecipe(ION_EXCHANGE_SEPARATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(RareEarths.MONAZITE)));
        recipes.register(new SlimefunRecipe(METEOR_ATTRACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.ULTRA_MAGNET)));
        recipes.register(new SlimefunRecipe(ELEMENTAL_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(PowerSuits.UNPATENTABLIUM)));
        recipes.register(new SlimefunRecipe(ELEMENT_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.OSMIUM_SUPERALLOY)));
        recipes.register(new SlimefunRecipe(MODULE_MANIPULATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(PowerSuits.MODULE_CASE)));
    }
}
