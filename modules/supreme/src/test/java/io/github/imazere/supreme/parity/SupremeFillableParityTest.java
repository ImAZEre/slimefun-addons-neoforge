package io.github.imazere.supreme.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.content.SupremeContent;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Frozen denominator 510 — NOT CLEAN; logs authoritative FULL/PARTIAL/MISSING for orchestrator. */
class SupremeFillableParityTest {
    @Test
    void frozenFillableBarIs510() {
        assertEquals(510, UpstreamSupreme.FILLABLE_COUNT);
        assertEquals(510, UpstreamSupreme.ALL.size());
        assertEquals(345, UpstreamSupreme.NAMED_COUNT);
        assertEquals(165, UpstreamSupreme.MOBTECH_COUNT);
    }

    @Test
    void recipeProbePrintsParityLine() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        MachineBehaviors behaviors =
                SupremeContent.register(
                        api,
                        new MinecraftItemBridge(
                                Supreme.MOD_ID,
                                DeferredRegister.createItems(Supreme.MOD_ID),
                                DeferredRegister.createBlocks(Supreme.MOD_ID)));
        SupremeFillableParity.Snapshot snapshot = SupremeFillableParity.analyze(api, behaviors, core);
        System.out.println("SUPREME_PARITY " + snapshot.summary() + " denominator=" + UpstreamSupreme.FILLABLE_COUNT);
        if (!snapshot.partialIds().isEmpty()) {
            System.out.println(SupremePartialFamilies.format(SupremePartialFamilies.group(snapshot.partialIds())));
            System.out.println(
                    "PARTIAL sample: "
                            + snapshot.partialIds().subList(0, Math.min(12, snapshot.partialIds().size())));
        }
        if (!snapshot.missingIds().isEmpty()) {
            System.out.println(
                    "MISSING sample: "
                            + snapshot.missingIds().subList(0, Math.min(12, snapshot.missingIds().size())));
            System.out.println("MISSING_ALL " + snapshot.missingIds());
        }
        assertEquals(
                UpstreamSupreme.FILLABLE_COUNT,
                snapshot.full() + snapshot.partial() + snapshot.missing());
        assertTrue(snapshot.full() < UpstreamSupreme.FILLABLE_COUNT, "P0 remains NOT CLEAN");
    }
}