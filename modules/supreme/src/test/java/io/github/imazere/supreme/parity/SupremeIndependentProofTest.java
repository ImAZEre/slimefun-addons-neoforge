package io.github.imazere.supreme.parity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.bridge.SupremeBlockEntityPlacement;
import io.github.imazere.supreme.gameplay.SupremeBlockEntityProductionEvidence;
import io.github.imazere.supreme.gameplay.SupremeEnhancedCraftingProbe;
import io.github.imazere.supreme.gameplay.SupremeProductionProbe;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;

/** Three independent FULL proofs on MachineBlockEntity bar before wider family walks. */
class SupremeIndependentProofTest {
    @Test
    void cardStoneViaPlacedTechGeneratorNotEctOnly() {
        assumeTrue(SupremeBlockEntityPlacement.serverAvailable(), "integrated server required for BE bar");
        var ctx = modContext();
        SupremeBlockEntityParityBar.resetWorld();
        assertTrue(SupremeBlockEntityParityBar.proveCardStone());
        assertTrue(SupremeProductionProbe.demonstratesProduction(Cards.CARD_STONE, ctx.api(), ctx.behaviors()));
        assertFalse(
                SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(Cards.CARD_STONE, ctx.api())
                        && !SupremeProductionProbe.demonstratesProduction(
                                Cards.CARD_STONE, ctx.api(), ctx.behaviors()));
    }

    @Test
    void adamantiumAxeViaGearFabricatorNotEctOnly() {
        assumeTrue(SupremeBlockEntityPlacement.serverAvailable(), "integrated server required for BE bar");
        var ctx = modContext();
        SupremeBlockEntityParityBar.resetWorld();
        assertTrue(SupremeBlockEntityParityBar.proveAdamantiumAxe());
        assertTrue(SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(BasicTools.ADAMANTIUM_AXE, ctx.api()));
        assertTrue(
                SupremeProductionProbe.demonstratesProduction(
                        BasicTools.ADAMANTIUM_AXE, ctx.api(), ctx.behaviors()));
    }

    @Test
    void simpleBee0ViaLivingDeathNotDirectCollectFromKill() {
        assumeTrue(SupremeBlockEntityPlacement.serverAvailable(), "integrated server required for BE bar");
        var ctx = modContext();
        SupremeBlockEntityParityBar.resetWorld();
        assertTrue(SupremeBlockEntityParityBar.proveSimpleBee0LivingDeath());
        assertTrue(
                SupremeProductionProbe.demonstratesProduction(
                        SupremeMobTech.MT_SimpleBee0, ctx.api(), ctx.behaviors()));
    }

    @Test
    void berserkBeeIiViaTechMutationProcessor() {
        assumeTrue(SupremeBlockEntityPlacement.serverAvailable(), "integrated server required for BE bar");
        var ctx = modContext();
        SupremeBlockEntityParityBar.resetWorld();
        assertTrue(SupremeBlockEntityParityBar.proveBerserkBeeIiMutation());
        assertTrue(
                SupremeProductionProbe.demonstratesProduction(
                        SupremeMobTech.MT_BerserkBeeIi, ctx.api(), ctx.behaviors()));
    }

    @Test
    void blockEntityEvidenceGateRejectsHarnessOnlyFull() {
        SupremeBlockEntityProductionEvidence.clear();
        var ctx = SupremeProbeHarness.apiWithSupremeContent();
        assertFalse(
                SupremeProductionProbe.demonstratesProduction(
                        Cards.CARD_STONE, ctx.api(), ctx.behaviors()));
    }

    private record ModContext(SlimefunApi api, MachineBehaviors behaviors) {}

    private static ModContext modContext() {
        return new ModContext(Slimefun.api(), Supreme.getInstance().machineBehaviors());
    }
}