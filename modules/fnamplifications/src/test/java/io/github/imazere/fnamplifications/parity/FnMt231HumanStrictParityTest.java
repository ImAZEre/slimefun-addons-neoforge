package io.github.imazere.fnamplifications.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.content.FNAmplificationsContent;
import io.github.imazere.fnamplifications.gameplay.FnIntentionalResiduals;
import io.github.imazere.fnamplifications.gameplay.FnMt231HumanStrictParity;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class FnMt231HumanStrictParityTest {
    @Test
    void mt231BatchFull() {
        SlimefunApi api = SlimefunApi.createDefault();
        var behaviors = FNAmplificationsContent.register(
                api,
                new MinecraftItemBridge(
                        FNAmplifications.MOD_ID,
                        DeferredRegister.createItems(FNAmplifications.MOD_ID),
                        DeferredRegister.createBlocks(FNAmplifications.MOD_ID)));
        int full = 0;
        for (String path : FnMt231HumanStrictParity.mt231Paths()) {
            SlimefunItemId id = new SlimefunItemId("fnamplifications", path);
            assertTrue(
                    FnMt231HumanStrictParity.isFull(id, behaviors),
                    "expected human FULL for " + path);
            full++;
        }
        assertEquals(FnMt231HumanStrictParity.MT231_PARTIAL_COUNT, full);
    }

    @Test
    void intentionalLootUnchanged() {
        assertTrue(FnIntentionalResiduals.isIntentional("fn_gem_loot"));
        assertEquals(1, FnIntentionalResiduals.allPaths().size());
    }

    @Test
    void recipeProbeStillClean() {
        new FnFillableParityTest().recipeProbeStillClean();
        new FnIndependentConfirmTest().intentionalResidualsDocumented();
    }
}