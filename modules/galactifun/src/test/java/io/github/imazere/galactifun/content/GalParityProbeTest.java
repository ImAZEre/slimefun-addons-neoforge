package io.github.imazere.galactifun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GalParityProbeTest {
    @Test
    void recipesMatchAndFillableIdsAreObtainable() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        GalactifunContent.register(api, bridge());

        GalParityProbe.Result result = GalParityProbe.analyze(api, core);
        System.out.println("GalParityProbe " + result.summary());
        System.out.println("unobtainable=" + result.unobtainable());
        assertEquals(
                0,
                result.matcherFailures(),
                () -> "matcher failures: " + result.matcherFailIds() + " " + result.summary());
        assertEquals(
                0,
                result.shadowed(),
                () -> "shadowed: " + result.shadowedIds() + " " + result.summary());
        assertEquals(
                0,
                result.partial(),
                () -> "PARTIAL=" + result.partial() + " " + result.summary());
        assertEquals(
                0,
                result.missing(),
                () ->
                        "fillable MISSING: "
                                + result.unobtainable()
                                + " "
                                + result.summary());
        assertEquals(
                List.of(),
                result.unobtainable(),
                () -> "unobtainable=" + result.unobtainable() + " " + result.summary());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}
