package io.github.imazere.supreme.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.content.SupremeContent;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.world.SupremeObtainabilityExpansion;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class TechGeneratorObtainabilityTest {
    @Test
    void techGeneratorReachableInRecipeBfs() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        SupremeContent.register(
                api,
                new MinecraftItemBridge(
                        Supreme.MOD_ID,
                        DeferredRegister.createItems(Supreme.MOD_ID),
                        DeferredRegister.createBlocks(Supreme.MOD_ID)));
        Set<SlimefunItemId> have = new LinkedHashSet<>(SupremeSurvivalSources.bootstrap(api));
        List<SlimefunRecipe> all = api.recipes().recipes();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = core; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!recipe.result().equals(Machines.TECH_GENERATOR) && have.contains(recipe.result())) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                boolean ok = true;
                for (RecipeIngredient ing : recipe.ingredients()) {
                    if (ing.isEmptySlot()) {
                        continue;
                    }
                    var sf = ing.slimefunId();
                    if (sf.isEmpty()) {
                        continue;
                    }
                    String ns = sf.get().namespace();
                    if ("slimefun".equals(ns)) {
                        continue;
                    }
                    if (ns.equals(Supreme.MOD_ID) && !have.contains(sf.get())) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
            if (SupremeObtainabilityExpansion.expand(have)) {
                changed = true;
            }
        }
        if (!have.contains(Machines.TECH_GENERATOR)) {
            List<String> missingIngs = new ArrayList<>();
            for (SlimefunRecipe recipe : all) {
                if (!Machines.TECH_GENERATOR.equals(recipe.result())) {
                    continue;
                }
                for (RecipeIngredient ing : recipe.ingredients()) {
                    ing.slimefunId()
                            .filter(id -> Supreme.MOD_ID.equals(id.namespace()))
                            .filter(id -> !have.contains(id))
                            .ifPresent(id -> missingIngs.add(id.toString()));
                }
            }
            System.out.println("tech_generator blocked by supreme ingredients: " + missingIngs);
        }
        assertTrue(have.contains(Machines.TECH_GENERATOR), "tech_generator should be BFS reachable");
    }

    @Test
    void techGeneratorInRecipeAudit() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        SupremeContent.register(
                api,
                new MinecraftItemBridge(
                        Supreme.MOD_ID,
                        DeferredRegister.createItems(Supreme.MOD_ID),
                        DeferredRegister.createBlocks(Supreme.MOD_ID)));
        SupremeRecipeAudit.Result result = SupremeRecipeAudit.analyze(api, core);
        assertTrue(
                !result.unobtainableFillable().contains(Machines.TECH_GENERATOR),
                "shadowed=" + result.shadowedResults().contains(Machines.TECH_GENERATOR)
                        + " unobtainable=" + result.unobtainableFillable().contains(Machines.TECH_GENERATOR));
    }
}