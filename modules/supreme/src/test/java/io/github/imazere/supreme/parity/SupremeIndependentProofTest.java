package io.github.imazere.supreme.parity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.bridge.SupremeSurvivalPlacement;
import io.github.imazere.supreme.gameplay.SupremeEnhancedCraftingProbe;
import io.github.imazere.supreme.gameplay.SupremeProductionProbe;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Three independent-shaped FULL proofs before wider family walks. */
class SupremeIndependentProofTest {
    @Test
    void cardStoneViaPlacedTechGeneratorNotEctOnly() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        assertTrue(SupremeProductionProbe.demonstratesProduction(Cards.CARD_STONE, ctx.api(), ctx.behaviors()));
        assertFalse(
                SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(Cards.CARD_STONE, ctx.api())
                        && !SupremeProductionProbe.demonstratesProduction(
                                Cards.CARD_STONE, ctx.api(), ctx.behaviors()));
    }

    @Test
    void adamantiumAxeViaGearFabricatorNotEctOnly() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        assertTrue(SupremeEnhancedCraftingProbe.demonstratesWinningRecipe(BasicTools.ADAMANTIUM_AXE, ctx.api()));
        assertTrue(
                SupremeProductionProbe.demonstratesProduction(
                        BasicTools.ADAMANTIUM_AXE, ctx.api(), ctx.behaviors()));
    }

    @Test
    void simpleBee0ViaLivingDeathNotDirectCollectFromKill() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        assertTrue(
                SupremeProductionProbe.demonstratesProduction(
                        SupremeMobTech.MT_SimpleBee0, ctx.api(), ctx.behaviors()));
    }

    @Test
    void berserkBeeIiViaTechMutationProcessor() {
        var ctx = setup();
        SupremeMachineProduction.resetProbeWorld(ctx.api());
        assertTrue(
                SupremeProductionProbe.demonstratesProduction(
                        SupremeMobTech.MT_BerserkBeeIi, ctx.api(), ctx.behaviors()));
    }

    private record Ctx(SlimefunApi api, MachineBehaviors behaviors) {}

    private static Ctx setup() {
        SupremeProbeHarness.ApiContext ctx = SupremeProbeHarness.apiWithSupremeContent();
        return new Ctx(ctx.api(), ctx.behaviors());
    }
}