package io.github.imazere.galactifun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: bound galactifun recipes win shaped/shapeless {@link io.github.imazere.slimefun.api.recipe.RecipeMatcher}
 * and survival obtainability graph reaches every bound id (102 bindings).
 */
class GalParityProbeTest {
    private static final int EXPECTED_BOUND = 102;

    @Test
    void boundRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        GalactifunContent.register(
                api,
                new MinecraftItemBridge(
                        Galactifun.MOD_ID,
                        DeferredRegister.createItems(Galactifun.MOD_ID),
                        DeferredRegister.createBlocks(Galactifun.MOD_ID)));

        GalParityProbe.Result result = GalParityProbe.analyze(api);
        System.out.println(result.line());
        if (!result.unobtainable().isEmpty()) {
            System.out.println("unobtainable=" + result.unobtainable());
        }
        assertEquals(
                0,
                result.partial(),
                () ->
                        result.line()
                                + " matcherFails="
                                + result.matcherFails()
                                + " shadowed="
                                + result.shadowedResults());
        assertEquals(0, result.missing(), () -> result.line() + " unobtainable=" + result.unobtainable());
        assertEquals(EXPECTED_BOUND, result.bound());
        assertEquals(EXPECTED_BOUND, result.obtainable());
    }
}