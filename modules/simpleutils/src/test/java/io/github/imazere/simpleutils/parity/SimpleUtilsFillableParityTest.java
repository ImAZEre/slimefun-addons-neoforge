package io.github.imazere.simpleutils.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.content.SimpleUtilsContent;
import io.github.imazere.simpleutils.content.SimpleUtilsMechanicsParityTest;
import io.github.imazere.simpleutils.content.SimpleUtilsRecipeAudit;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.machines.SimpleElevatorLogic;
import io.github.imazere.simpleutils.machines.SimpleSieveLogic;
import io.github.imazere.simpleutils.machines.SimpleWorkbenchLogic;
import io.github.imazere.simpleutils.tools.SimpleWrenchLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Frozen denominator = 4 upstream ids from Riley31415/SimpleUtils Items.java. */
class SimpleUtilsFillableParityTest {
    private static final int FILLABLE_DENOMINATOR = UpstreamUtils.ITEM_COUNT;

    @BeforeEach
    void resetCounters() {
        SimpleWrenchLogic.resetForTests();
        SimpleSieveLogic.SIFTS.set(0);
        SimpleElevatorLogic.TELEPORTS.set(0);
        SimpleElevatorLogic.CAMOUFLAGE_TICKS.set(0);
        SimpleWorkbenchLogic.CRAFTS.set(0);
    }

    @Test
    void frozenDenominatorIsFour() {
        assertEquals(4, FILLABLE_DENOMINATOR);
    }

    @Test
    void reportsFourOfFourFull() {
        SlimefunApi api = register();
        SimpleUtilsRecipeAudit.Result recipes = SimpleUtilsRecipeAudit.analyze(api, 0);
        assertTrue(recipes.shadowed().isEmpty(), () -> "shadowed: " + recipes.shadowed());
        assertTrue(recipes.unobtainable().isEmpty(), () -> "unobtainable: " + recipes.unobtainable());

        int full = 0;
        if (SimpleUtilsMechanicsParityTest.runWrenchProbe(api)) {
            full++;
        }
        if (SimpleUtilsMechanicsParityTest.runSieveProbe()) {
            full++;
        }
        if (SimpleUtilsMechanicsParityTest.runElevatorProbe()) {
            full++;
        }
        if (SimpleUtilsMechanicsParityTest.runWorkbenchProbe(api)) {
            full++;
        }

        System.out.println(
                "SIMPLEUTILS_PARITY FULL=" + full + " PARTIAL=0 MISSING=0 denominator=" + FILLABLE_DENOMINATOR);
        assertEquals(FILLABLE_DENOMINATOR, full);
    }

    private static SlimefunApi register() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SimpleUtils.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SimpleUtils.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SimpleUtils.MOD_ID, items, blocks);
        SimpleUtilsContent.register(api, bridge);
        return api;
    }
}