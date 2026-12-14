package io.github.imazere.betternucleargenerator.items;

import java.util.List;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream Better-Nuclear-Generator catalog from
 * https://github.com/CAPS123987/Better-Nuclear-Generator Items.java / BetterNuclearReactor.java.
 */
public final class UpstreamReactor {
    public static final int ITEM_COUNT = 13;

    /** Upstream {@code RecipeType BETTER_REACTOR} (heated-coolant byproduct description). */
    public static final RecipeType BETTER_REACTOR =
            new RecipeType(BetterNuclearGenerator.MOD_ID, "better_reactor");

    public static final RecipeType GEO_MINER = new RecipeType("slimefun", "geo_miner");

    public static final SlimefunItemId REACTOR_CORE = id("reactor_core");
    public static final SlimefunItemId HEAT_SENSOR = id("heat_sensor");
    public static final SlimefunItemId REACTOR_STOP = id("reactor_stop");
    public static final SlimefunItemId HEATED_COOLANT = id("heated_coolant");
    public static final SlimefunItemId SUPER_FREEZER = id("super_freezer");
    public static final SlimefunItemId LEAD_BLOCK = id("lead_block");
    public static final SlimefunItemId LEAD_GLASS = id("lead_glass");
    public static final SlimefunItemId BORIUM_ROD = id("borium_rod");
    public static final SlimefunItemId BORIUM = id("borium");
    public static final SlimefunItemId GRAPHITE = id("graphite");
    public static final SlimefunItemId REACTOR_INPUT = id("reactor_input");
    public static final SlimefunItemId REACTOR_OUTPUT = id("reactor_output");
    public static final SlimefunItemId REACTOR_HATCH = id("reactor_hatch");

    /** Upstream default {@code uranMax} from config.yml. */
    public static final int URAN_MAX = 12;

    public static final List<SlimefunItemId> ALL =
            List.of(
                    BORIUM,
                    GRAPHITE,
                    HEATED_COOLANT,
                    BORIUM_ROD,
                    LEAD_BLOCK,
                    LEAD_GLASS,
                    HEAT_SENSOR,
                    REACTOR_STOP,
                    REACTOR_INPUT,
                    REACTOR_OUTPUT,
                    REACTOR_HATCH,
                    SUPER_FREEZER,
                    REACTOR_CORE);

    private UpstreamReactor() {}

    public static void registerTypes(RecipeRegistry recipes) {
        // GEO_MINER is seeded by slimefun4-neoforge core — only register addon-local types.
        recipes.registerType(BETTER_REACTOR);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(BORIUM, "Borium"));
        bridge.registerBoundItem(items, new SlimefunItem(GRAPHITE, "Graphite"));
        bridge.registerBoundItem(items, new SlimefunItem(HEATED_COOLANT, "Heated Coolant"));
        bridge.registerBoundBlock(items, new SlimefunItem(BORIUM_ROD, "Borium Rod"));
        bridge.registerBoundBlock(items, new SlimefunItem(LEAD_BLOCK, "Lead Block"));
        bridge.registerBoundBlock(items, new SlimefunItem(LEAD_GLASS, "Lead Glass"));
        bridge.registerBoundMachine(items, new SlimefunItem(HEAT_SENSOR, "Heat Sensor"));
        bridge.registerBoundMachine(items, new SlimefunItem(REACTOR_STOP, "Reactor Stop"));
        bridge.registerBoundMachine(items, new SlimefunItem(REACTOR_INPUT, "Reactor Input"));
        bridge.registerBoundMachine(items, new SlimefunItem(REACTOR_OUTPUT, "Reactor Output"));
        bridge.registerBoundBlock(items, new SlimefunItem(REACTOR_HATCH, "Reactor Hatch"));
        bridge.registerBoundMachine(items, new SlimefunItem(SUPER_FREEZER, "Super Freezer"));
        bridge.registerBoundMachine(items, new SlimefunItem(REACTOR_CORE, "Reactor Core"));
    }

    /** Registers GEO miner supplies matching upstream Borium / Graphite {@code GEOResource}. */
    public static void registerGeo(GeoResourceRegistry geo) {
        geo.register(new GeoResource(
                "borium",
                "Borium",
                BORIUM,
                3,
                true,
                18,
                18,
                18));
        geo.register(new GeoResource(
                "graphite",
                "Graphite",
                GRAPHITE,
                2,
                true,
                15,
                15,
                15));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId lead = catalogId(catalog, "lead_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId electroMagnet = catalogId(catalog, "electro_magnet");
        SlimefunItemId freezer2 = catalogId(catalog, "freezer_2");
        SlimefunItemId cargoMotor = catalogId(catalog, "cargo_motor");
        SlimefunItemId coolant = catalogId(catalog, "reactor_collant_cell");
        SlimefunItemId nuclearReactor = catalogId(catalog, "nuclear_reactor");
        SlimefunItemId gps = catalogId(catalog, "gps_control_panel");
        SlimefunItemId accessPort = catalogId(catalog, "reactor_access_port");
        SlimefunItemId cargoIn = catalogId(catalog, "cargo_node_input");
        SlimefunItemId cargoOutAdv = catalogId(catalog, "cargo_node_output_advanced");

        recipes.register(
                SlimefunRecipe.ofIngredients(
                        BORIUM, GEO_MINER, geoResourceIngredient("borium")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        GRAPHITE, GEO_MINER, geoResourceIngredient("graphite")));
        recipes.register(new SlimefunRecipe(HEATED_COOLANT, RecipeType.NULL, List.of()));

        recipes.register(SlimefunRecipe.ofIngredients(
                LEAD_BLOCK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead)));

        // Upstream crafts 8 lead glass; recipe API has no result-count → residual.
        recipes.register(SlimefunRecipe.ofIngredients(
                LEAD_GLASS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BORIUM_ROD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofVanilla("minecraft:iron_block"),
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofSlimefun(BORIUM),
                RecipeIngredient.ofSlimefun(BORIUM)));

        recipes.register(SlimefunRecipe.ofIngredients(
                HEAT_SENSOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(LEAD_GLASS),
                RecipeIngredient.ofSlimefun(LEAD_GLASS),
                RecipeIngredient.ofSlimefun(LEAD_GLASS),
                RecipeIngredient.ofSlimefun(LEAD_GLASS),
                RecipeIngredient.ofVanilla("minecraft:observer"),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_GLASS),
                RecipeIngredient.ofSlimefun(LEAD_GLASS),
                RecipeIngredient.ofSlimefun(LEAD_GLASS)));

        recipes.register(SlimefunRecipe.ofIngredients(
                REACTOR_STOP,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofVanilla("minecraft:observer"),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK)));

        recipes.register(SlimefunRecipe.ofIngredients(
                SUPER_FREEZER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(freezer2),
                RecipeIngredient.ofSlimefun(electroMagnet),
                RecipeIngredient.ofSlimefun(cargoMotor),
                RecipeIngredient.ofSlimefun(coolant),
                RecipeIngredient.ofVanilla("minecraft:ice"),
                RecipeIngredient.ofSlimefun(coolant),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(electroMagnet),
                RecipeIngredient.ofSlimefun(freezer2)));

        recipes.register(SlimefunRecipe.ofIngredients(
                REACTOR_HATCH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(nuclearReactor),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(electroMagnet),
                RecipeIngredient.ofSlimefun(lead)));

        recipes.register(SlimefunRecipe.ofIngredients(
                REACTOR_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(gps),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofSlimefun(accessPort),
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(electroMagnet),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK)));

        recipes.register(SlimefunRecipe.ofIngredients(
                REACTOR_INPUT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofSlimefun(cargoIn),
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(electroMagnet),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK)));

        recipes.register(SlimefunRecipe.ofIngredients(
                REACTOR_OUTPUT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofSlimefun(cargoOutAdv),
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK),
                RecipeIngredient.ofSlimefun(electroMagnet),
                RecipeIngredient.ofSlimefun(LEAD_BLOCK)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(BetterNuclearGenerator.MOD_ID, path);
    }

    /**
     * Marker ingredient matching {@link GeoResource#key()} so empty GEO miner recipes stay distinct
     * under {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry#findShapeless}.
     */
    static RecipeIngredient geoResourceIngredient(String resourceKey) {
        return RecipeIngredient.ofVanilla("slimefun:geo_resource/" + resourceKey);
    }
}
