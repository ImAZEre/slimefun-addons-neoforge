package io.github.imazere.fnamplifications.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.content.FNAmplificationsContent;
import io.github.imazere.fnamplifications.gameplay.FnIntentionalResiduals;
import io.github.imazere.fnamplifications.gameplay.FnMt238HumanStrictParity;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class FnMt238HumanStrictParityTest {
    @Test
    void mt238BatchFull() {
        SlimefunApi api = SlimefunApi.createDefault();
        var behaviors = FNAmplificationsContent.register(
                api,
                new MinecraftItemBridge(
                        FNAmplifications.MOD_ID,
                        DeferredRegister.createItems(FNAmplifications.MOD_ID),
                        DeferredRegister.createBlocks(FNAmplifications.MOD_ID)));
        int full = 0;
        for (String path : FnMt238HumanStrictParity.mt238Paths()) {
            SlimefunItemId id = new SlimefunItemId("fnamplifications", path);
            assertTrue(FnMt238HumanStrictParity.isFull(id, behaviors), "expected human FULL for " + path);
            full++;
        }
        assertEquals(FnMt238HumanStrictParity.MT238_PARTIAL_COUNT, full);
    }

    @Test
    void intentionalLootOnly() {
        assertTrue(FnIntentionalResiduals.isIntentional("fn_gem_loot"));
        assertEquals(1, FnIntentionalResiduals.allPaths().size());
    }

    @Test
    void harnessStillClean() {
        new FnFillableParityTest().strictBarTarget();
        new FnFillableParityTest().recipeProbeStillClean();
        new FnMt231HumanStrictParityTest().mt231BatchFull();
    }
}