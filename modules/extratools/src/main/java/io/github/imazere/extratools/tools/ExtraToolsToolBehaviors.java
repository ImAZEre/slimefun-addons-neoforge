package io.github.imazere.extratools.tools;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.extratools.items.Materials;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Hammer tool-break parity (upstream {@code Hammer} pulverize map). */
public final class ExtraToolsToolBehaviors {
    public static final AtomicInteger HAMMER_PULVERIZES = new AtomicInteger();

    private static SlimefunItemId goldDust;
    private static SlimefunItemId ironDust;
    private static SlimefunItemId copperDust;

    private ExtraToolsToolBehaviors() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide, IngredientCatalog catalog) {
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(catalog, "catalog");
        goldDust = catalogId(catalog, "gold_dust");
        ironDust = catalogId(catalog, "iron_dust");
        copperDust = catalogId(catalog, "copper_dust");

        listeners.onToolBreak(Materials.HAMMER, ctx -> handleHammer(guide, ctx));
    }

    private static boolean handleHammer(GuideIndex guide, BlockBreakContext ctx) {
        if (!guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Materials.HAMMER)) {
            return false;
        }
        if (HammerLogic.pulverizeDrop(ctx.brokenBlockId(), goldDust, ironDust, copperDust).isPresent()) {
            HAMMER_PULVERIZES.incrementAndGet();
            return true;
        }
        return false;
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}