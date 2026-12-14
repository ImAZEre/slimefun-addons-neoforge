package io.github.imazere.fnamplifications.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.content.FNAmplificationsContent;
import io.github.imazere.fnamplifications.gameplay.FnIntentionalResiduals;
import io.github.imazere.fnamplifications.gameplay.FnPost144HumanStrictParity;
import io.github.imazere.fnamplifications.machines.FnJukeboxPlayback;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class FnPost144HumanStrictParityTest {
    @Test
    void post144BatchFull() {
        SlimefunApi api = SlimefunApi.createDefault();
        var behaviors = FNAmplificationsContent.register(
                api,
                new MinecraftItemBridge(
                        FNAmplifications.MOD_ID,
                        DeferredRegister.createItems(FNAmplifications.MOD_ID),
                        DeferredRegister.createBlocks(FNAmplifications.MOD_ID)));
        int full = 0;
        for (String path : FnPost144HumanStrictParity.post144Paths()) {
            SlimefunItemId id = new SlimefunItemId("fnamplifications", path);
            assertTrue(FnPost144HumanStrictParity.isFull(id, behaviors), "expected human FULL for " + path);
            full++;
        }
        assertEquals(FnPost144HumanStrictParity.POST144_PARTIAL_COUNT, full);
    }

    @Test
    void jukeboxDiscSoundIdMapping() {
        assertEquals(
                Identifier.parse("minecraft:music_disc.13"),
                FnJukeboxPlayback.discSoundIdForItem(Identifier.parse("minecraft:music_disc_13")));
        assertEquals(
                Identifier.parse("minecraft:music_disc.cat"),
                FnJukeboxPlayback.discSoundIdForItem(Identifier.parse("minecraft:music_disc_cat")));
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
        new FnMt238HumanStrictParityTest().mt238BatchFull();
    }
}