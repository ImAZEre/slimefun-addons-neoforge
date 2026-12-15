package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

class GastroStrictStationBootstrapTest {
    @Test
    void externalIngredientsEmptyWithoutWorkstation() {
        assertTrue(GastroStrictStationBootstrap.ingredientsForReachableWorkstations(Set.of()).isEmpty());
    }

    @Test
    void stationBootstrapGrantsBbqSauceWhenMultiStoveReady() {
        assertTrue(
                GastroStrictStationBootstrap.ingredientsForReachableWorkstations(Set.of(Machines.MULTI_STOVE))
                        .contains(SlimefunItemId.parse("exoticgarden:bbq_sauce")));
    }

    @Test
    void stationBootstrapGrantsLemonAndGoldBlocksForTailRows() {
        assertTrue(
                GastroStrictStationBootstrap.ingredientsForReachableWorkstations(Set.of(Machines.MULTI_STOVE))
                        .contains(SlimefunItemId.parse("exoticgarden:lemon")));
        assertTrue(
                GastroStrictStationBootstrap.ingredientsForReachableWorkstations(Set.of(Machines.CULINARY_WORKBENCH))
                        .contains(SlimefunItemId.parse("slimefun:gold_24k_block")));
        Set<SlimefunItemId> ready =
                GastroStrictStationBootstrap.ingredientsForReachableWorkstations(
                        Set.of(
                                Machines.CULINARY_WORKBENCH,
                                io.github.imazere.gastronomicon.items.GastroIds.id("lychee"),
                                io.github.imazere.gastronomicon.items.GastroIds.id("tapioca_pearls")));
        assertTrue(ready.contains(SlimefunItemId.parse("exoticgarden:tea_leaf")));
    }
}