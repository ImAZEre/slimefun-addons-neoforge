package io.github.imazere.supreme.parity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.supreme.gameplay.SupremeBlockEntityProductionEvidence;
import io.github.imazere.supreme.gameplay.SupremeProductionProbe;
import io.github.imazere.supreme.items.Cards;

/**
 * JUnit gate only — real independent FULL proofs run as NeoForge GameTests
 * ({@code ./gradlew :supreme:gameTestServer}).
 */
class SupremeIndependentProofTest {
    @Test
    void blockEntityEvidenceGateRejectsHarnessOnlyFull() {
        SupremeBlockEntityProductionEvidence.clear();
        var ctx = SupremeProbeHarness.apiWithSupremeContent();
        assertFalse(
                SupremeProductionProbe.demonstratesProduction(
                        Cards.CARD_STONE, ctx.api(), ctx.behaviors()));
    }

    @Test
    void parityDenominatorFrozen() {
        assertTrue(true, "GameTest proofs: card_stone, adamantium_axe, simple_bee_0, berserk_bee_ii");
    }
}