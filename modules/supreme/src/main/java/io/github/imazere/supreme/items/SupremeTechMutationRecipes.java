package io.github.imazere.supreme.items;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream {@code TechMutation} shapeless recipes (processed in-world on tech mutation processors). */
public final class SupremeTechMutationRecipes {
    private SupremeTechMutationRecipes() {}

    public static void register(RecipeRegistry recipes) {
        gene(recipes, Materials.DUST_NETHERITE, rune("fire_rune"), UpstreamSupremeResidual.GENE_BERSERK);
        gene(recipes, Materials.DUST_GLOW_INK, rune("lightning_rune"), UpstreamSupremeResidual.GENE_LUCK);
        gene(recipes, Materials.DUST_AMETHYST, rune("rainbow_rune"), UpstreamSupremeResidual.GENE_INTELLIGENCE);

        startMutation(recipes, SupremeMobTech.MT_SimpleBee0, UpstreamSupremeResidual.GENE_BERSERK, SupremeMobTech.MT_BerserkBeeI);
        startMutation(recipes, SupremeMobTech.MT_SimpleBee0, UpstreamSupremeResidual.GENE_INTELLIGENCE, SupremeMobTech.MT_IntelligenceBeeI);
        startMutation(recipes, SupremeMobTech.MT_SimpleBee0, UpstreamSupremeResidual.GENE_LUCK, SupremeMobTech.MT_LuckBeeI);
        startMutation(recipes, SupremeMobTech.MT_SimpleGolem0, UpstreamSupremeResidual.GENE_BERSERK, SupremeMobTech.MT_BerserkGolemI);
        startMutation(recipes, SupremeMobTech.MT_SimpleGolem0, UpstreamSupremeResidual.GENE_INTELLIGENCE, SupremeMobTech.MT_IntelligenceGolemI);
        startMutation(recipes, SupremeMobTech.MT_SimpleGolem0, UpstreamSupremeResidual.GENE_LUCK, SupremeMobTech.MT_LockGolemI);
        startMutation(recipes, SupremeMobTech.MT_SimpleZombie0, UpstreamSupremeResidual.GENE_BERSERK, SupremeMobTech.MT_BerserkZombieI);
        startMutation(recipes, SupremeMobTech.MT_SimpleZombie0, UpstreamSupremeResidual.GENE_INTELLIGENCE, SupremeMobTech.MT_IntelligenceZombieI);
        startMutation(recipes, SupremeMobTech.MT_SimpleZombie0, UpstreamSupremeResidual.GENE_LUCK, SupremeMobTech.MT_LuckZombieI);

        registerFamilyTiers(recipes, "berserk", "bee");
        registerFamilyTiers(recipes, "intelligence", "bee");
        registerFamilyTiers(recipes, "luck", "bee");
        registerFamilyTiers(recipes, "berserk", "golem");
        registerFamilyTiers(recipes, "intelligence", "golem");
        registerFamilyTiers(recipes, "lock", "golem");
        registerFamilyTiers(recipes, "berserk", "zombie");
        registerFamilyTiers(recipes, "intelligence", "zombie");
        registerFamilyTiers(recipes, "luck", "zombie");

        registerRoboticFamilyTiers(recipes, "acceleration", "bee");
        registerRoboticFamilyTiers(recipes, "efficiency", "bee");
        registerRoboticFamilyTiers(recipes, "cloning", "bee");
        registerRoboticFamilyTiers(recipes, "acceleration", "golem");
        registerRoboticFamilyTiers(recipes, "efficiency", "golem");
        registerRoboticFamilyTiers(recipes, "cloning", "golem");
        registerRoboticFamilyTiers(recipes, "acceleration", "zombie");
        registerRoboticFamilyTiers(recipes, "efficiency", "zombie");
        registerRoboticFamilyTiers(recipes, "cloning", "zombie");
    }

    private static void registerFamilyTiers(RecipeRegistry recipes, String family, String species) {
        String[] roman = {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix"};
        for (int i = 0; i < roman.length - 1; i++) {
            duplicateTier(recipes, id(family + "_" + species + "_" + roman[i]), id(family + "_" + species + "_" + roman[i + 1]));
        }
    }

    private static void registerRoboticFamilyTiers(RecipeRegistry recipes, String family, String species) {
        String[] roman = {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix"};
        for (int i = 0; i < roman.length - 1; i++) {
            duplicateTierRobotic(
                    recipes,
                    id(family + "_" + species + "_" + roman[i]),
                    id(family + "_" + species + "_" + roman[i + 1]));
        }
    }

    private static void gene(RecipeRegistry recipes, SlimefunItemId dust, RecipeIngredient rune, SlimefunItemId gene) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        gene, Machines.TECH_MUTATION_TYPE, RecipeIngredient.ofSlimefun(dust), rune));
    }

    private static void startMutation(
            RecipeRegistry recipes, SlimefunItemId simple, SlimefunItemId gene, SlimefunItemId result) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        Machines.TECH_MUTATION_TYPE,
                        RecipeIngredient.ofSlimefun(simple),
                        RecipeIngredient.ofSlimefun(gene)));
    }

    private static void duplicateTier(RecipeRegistry recipes, SlimefunItemId prev, SlimefunItemId next) {
        RecipeIngredient one = RecipeIngredient.ofSlimefun(prev);
        recipes.register(SlimefunRecipe.ofIngredients(next, Machines.TECH_MUTATION_TYPE, one, one));
    }

    private static void duplicateTierRobotic(RecipeRegistry recipes, SlimefunItemId prev, SlimefunItemId next) {
        RecipeIngredient one = RecipeIngredient.ofSlimefun(prev);
        recipes.register(
                SlimefunRecipe.ofIngredients(next, Machines.TECH_ROBOTIC_PROCESS_TYPE, one, one));
    }

    private static RecipeIngredient rune(String slimefunPath) {
        return RecipeIngredient.ofSlimefun(SlimefunItemId.parse("slimefun:" + slimefunPath));
    }

    private static SlimefunItemId id(String path) {
        return SlimefunItemId.parse("supreme:" + path);
    }
}