package io.github.imazere.galactifun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GalParityProbeTest {
    @Test
    void recipesMatchAndFillableIdsAreObtainableExceptPr3MunpowderTree() {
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
                result.unobtainableExcludingPr3().size(),
                () ->
                        "fillable MISSING (excluding PR3 munpowder tree): "
                                + result.unobtainableExcludingPr3()
                                + " allUnobtainable="
                                + result.unobtainable()
                                + " "
                                + result.summary());
        assertTrue(
                GalParityProbe.PR3_MUNPOWDER_TREE.containsAll(result.unobtainable()),
                () -> "unexpected unobtainable outside PR3 tree: " + result.unobtainable());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}
