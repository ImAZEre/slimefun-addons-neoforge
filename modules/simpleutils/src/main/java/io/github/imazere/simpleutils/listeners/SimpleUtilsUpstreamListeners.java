package io.github.imazere.simpleutils.listeners;

import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.tools.SimpleWrenchLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;

/** Fillable upstream listeners; sieve / workbench world FX live in {@code SimpleUtilsGameEvents}. */
public final class SimpleUtilsUpstreamListeners {
    private SimpleUtilsUpstreamListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide, SlimefunApi api) {
        listeners.onItemUse(UpstreamUtils.SIMPLE_WRENCH, ctx -> useWrench(api, ctx));
        listeners.onBlockInteract(UpstreamUtils.SIMPLE_SIEVE, ctx -> false);
        listeners.onBlockInteract(UpstreamUtils.SIMPLE_WORKBENCH, ctx -> false);
        listeners.onBlockInteract(UpstreamUtils.SIMPLE_ELEVATOR, ctx -> false);
    }

    private static boolean useWrench(SlimefunApi api, ItemUseContext ctx) {
        StaticWorldEnvironmentView env = new StaticWorldEnvironmentView("minecraft:overworld");
        return SimpleWrenchLogic.onItemUse(api, ctx, java.util.Optional.of(env));
    }
}