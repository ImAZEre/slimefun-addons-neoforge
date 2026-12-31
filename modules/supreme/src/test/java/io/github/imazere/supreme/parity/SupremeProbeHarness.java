package io.github.imazere.supreme.parity;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.bridge.SupremeSurvivalPlacement;
import io.github.imazere.supreme.content.SupremeContent;
import io.github.imazere.supreme.gameplay.SupremeSurvivalProbeSession;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.CoreMachineBehaviors;
import io.github.imazere.slimefun.api.catalog.gameplay.EnergyRegulatorLogic;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Test API: core machine defs without the bootstrap ghost {@link EnergyRegulatorLogic} on the ticker. */
public final class SupremeProbeHarness {
    private SupremeProbeHarness() {}

    public record ApiContext(SlimefunApi api, MachineBehaviors behaviors, int coreRecipeCount) {}

    public static ApiContext apiWithSupremeContent() {
        SlimefunApi api = SlimefunApi.createDefault();
        registerCoreForProbe(api);
        int coreRecipeCount = api.recipes().size();
        MachineBehaviors behaviors =
                SupremeContent.register(
                        api,
                        new MinecraftItemBridge(
                                Supreme.MOD_ID,
                                DeferredRegister.createItems(Supreme.MOD_ID),
                                DeferredRegister.createBlocks(Supreme.MOD_ID)));
        installSurvivalHarness();
        return new ApiContext(api, behaviors, coreRecipeCount);
    }

  /** Level-backed generator env + {@link LivingDeathEvent} mob collection for independent parity. */
  public static void installSurvivalHarness() {
    SupremeSurvivalProbeSession.resetHarness();
    SupremeSurvivalPlacement.clearProbeLevel();
    SupremeSurvivalProbeSession.setMobDeathSimulator(SupremeProbeMobKill.livingDeathSimulator());
  }

    public static SlimefunApi apiWithSupremeContent(MachineBehaviors[] behaviorsOut) {
        ApiContext ctx = apiWithSupremeContent();
        if (behaviorsOut != null && behaviorsOut.length > 0) {
            behaviorsOut[0] = ctx.behaviors();
        }
        return ctx.api();
    }

    public static void registerCoreForProbe(SlimefunApi api) {
        CoreMachineBehaviors core = CoreMachineBehaviors.register(api);
        for (Object behavior : core.behaviors()) {
            if (behavior instanceof EnergyRegulatorLogic logic) {
                api.ticker().unregister(logic);
            }
        }
    }
}