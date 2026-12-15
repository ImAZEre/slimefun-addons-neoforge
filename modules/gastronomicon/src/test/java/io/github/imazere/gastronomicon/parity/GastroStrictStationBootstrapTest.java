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
    void fermenterReachableAddsYeastFromStationFixture() {
        Set<SlimefunItemId> extra =
                GastroStrictStationBootstrap.ingredientsForReachableWorkstations(Set.of(Machines.FERMENTER));
        assertFalse(extra.isEmpty());
        assertTrue(extra.contains(SlimefunItemId.parse("exoticgarden:yeast")));
    }
}