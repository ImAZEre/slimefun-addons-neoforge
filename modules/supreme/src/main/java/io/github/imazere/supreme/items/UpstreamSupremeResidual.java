package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Residual Supreme components from public {@code SupremeComponents} stacks registered in
 * {@code SetupSupremeComponents} / {@code SetupTechComponents}: abstract machine tiers,
 * thornerite, supreme gem, empty mobtech, and genes.
 *
 * <p>Electric/multiblock fabricators + category icons live in {@link UpstreamSupremeFabricators}.
 * Enchant rarity tiers live in {@link ThorniumEnchantTiers}.
 */
public final class UpstreamSupremeResidual {
    public static final int ITEM_COUNT = 14;

    public static final SlimefunItemId THORNERITE = id("thornerite");
    public static final SlimefunItemId SUPREME = id("supreme");
    public static final SlimefunItemId INDUCTIVE_MACHINE = id("inductive_machine");
    public static final SlimefunItemId INDUCTOR_MACHINE = id("inductor_machine");
    public static final SlimefunItemId RUSTLESS_MACHINE = id("rustless_machine");
    public static final SlimefunItemId STAINLESS_MACHINE = id("stainless_machine");
    public static final SlimefunItemId CARRIAGE_MACHINE = id("carriage_machine");
    public static final SlimefunItemId CONVEYANCE_MACHINE = id("conveyance_machine");
    public static final SlimefunItemId PETRIFIER_MACHINE = id("petrifier_machine");
    public static final SlimefunItemId CRYSTALLIZER_MACHINE = id("crystallizer_machine");
    public static final SlimefunItemId EMPTY_MOBTECH = id("empty_mobtech");
    public static final SlimefunItemId GENE_BERSERK = id("gene_berserk");
    public static final SlimefunItemId GENE_INTELLIGENCE = id("gene_intelligence");
    public static final SlimefunItemId GENE_LUCK = id("gene_luck");

    private UpstreamSupremeResidual() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(THORNERITE, "Thornerite"));
        bridge.registerBoundItem(items, item(SUPREME, "Supreme"));
        bridge.registerBoundMachine(items, item(INDUCTIVE_MACHINE, "Inductive Machine"));
        bridge.registerBoundMachine(items, item(INDUCTOR_MACHINE, "Inductor Machine"));
        bridge.registerBoundMachine(items, item(RUSTLESS_MACHINE, "Rustless Machine"));
        bridge.registerBoundMachine(items, item(STAINLESS_MACHINE, "Stainless Machine"));
        bridge.registerBoundMachine(items, item(CARRIAGE_MACHINE, "Carriage Machine"));
        bridge.registerBoundMachine(items, item(CONVEYANCE_MACHINE, "Conveyance Machine"));
        bridge.registerBoundMachine(items, item(PETRIFIER_MACHINE, "Petrifier Machine"));
        bridge.registerBoundMachine(items, item(CRYSTALLIZER_MACHINE, "Crystallizer Machine"));
        bridge.registerBoundItem(items, item(EMPTY_MOBTECH, "Empty Mobtech"));
        bridge.registerBoundItem(items, item(GENE_BERSERK, "Gene Berserk"));
        bridge.registerBoundItem(items, item(GENE_INTELLIGENCE, "Gene Intelligence"));
        bridge.registerBoundItem(items, item(GENE_LUCK, "Gene Luck"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Genes: {@link SupremeTechMutationRecipes} (tech mutation machine).
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
