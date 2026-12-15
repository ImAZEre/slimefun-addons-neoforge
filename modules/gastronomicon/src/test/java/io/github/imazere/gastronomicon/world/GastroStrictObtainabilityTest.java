package io.github.imazere.gastronomicon.world;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GastroStrictObtainabilityTest {
    @Test
    void passiveLootRequiresReachableMachine() {
        Set<SlimefunItemId> none = GastroStrictObtainability.passiveProductsForReachableMachines(Set.of());
        assertTrue(none.isEmpty());
        Set<SlimefunItemId> withTrap =
                GastroStrictObtainability.passiveProductsForReachableMachines(Set.of(Machines.HUNTING_TRAP));
        assertFalse(withTrap.isEmpty());
    }

    @Test
    void pendingGastroCraftBootstrapAddsCrossAddonWhenPortInputsReady() {
        SlimefunApi api = api();
        Set<SlimefunItemId> base = Set.of(Tools.STEEL_SPRING);
        Set<SlimefunItemId> pending =
                GastroStrictObtainability.crossAddonIngredientsForPendingGastroCrafts(api, base);
        assertTrue(pending.contains(GastroCrossAddonIds.STEEL_INGOT));
    }

    @Test
    void crossAddonOnlyForReachableGastroResults() {
        SlimefunApi api = api();
        Set<SlimefunItemId> none =
                GastroStrictObtainability.crossAddonIngredientsForReachableRecipes(api, Set.of());
        assertTrue(none.isEmpty());
    }

    private static SlimefunApi api() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));
        return api;
    }
}