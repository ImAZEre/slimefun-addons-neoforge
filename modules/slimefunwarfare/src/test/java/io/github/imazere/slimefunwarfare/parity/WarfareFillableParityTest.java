package io.github.imazere.slimefunwarfare.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.content.WarfareFillableBar;
import io.github.imazere.slimefunwarfare.gameplay.WarfareProductionDemonstration;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareFillableParityTest {
    @Test
    void frozenFillableBarIs96() {
        assertEquals(96, WarfareFillableBar.FILLABLE_COUNT);
        assertEquals(96, WarfareFillableBar.ALL.size());
    }

    @Test
    void recipeProbePrintsParityLine() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        MachineBehaviors behaviors = WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));
        WarfareProductionDemonstration.demonstrateAll(api, api.guide());

        WarfareFillableParity.Snapshot snapshot = WarfareFillableParity.analyze(api, behaviors, core);
        System.out.println("WARFARE_PARITY " + snapshot.summary());
        if (!snapshot.partialIds().isEmpty()) {
            System.out.println("PARTIAL sample: " + snapshot.partialIds().subList(0, Math.min(8, snapshot.partialIds().size())));
        }
        if (!snapshot.missingIds().isEmpty()) {
            System.out.println("MISSING sample: " + snapshot.missingIds().subList(0, Math.min(8, snapshot.missingIds().size())));
        }
        assertTrue(snapshot.full() + snapshot.partial() + snapshot.missing() == WarfareFillableBar.FILLABLE_COUNT);
        assertEquals(0, snapshot.partial(), "strict PARTIAL after production demonstration: " + snapshot.partialIds());
    }
}