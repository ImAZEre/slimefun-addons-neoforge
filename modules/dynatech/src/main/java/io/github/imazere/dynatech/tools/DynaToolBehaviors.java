package io.github.imazere.dynatech.tools;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.dynatech.guide.DynaResearchGating;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideBookSession;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Item-use behaviors for DynaTech tools (counters + research gates for tests).
 */
public final class DynaToolBehaviors {
    public static final AtomicInteger ANGEL_GEM_USES = new AtomicInteger();
    public static final AtomicInteger STIMULATOR_USES = new AtomicInteger();
    public static final AtomicInteger PICNIC_USES = new AtomicInteger();
    public static final AtomicInteger BAND_USES = new AtomicInteger();
    public static final AtomicInteger RECIPE_BOOK_USES = new AtomicInteger();

    private DynaToolBehaviors() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");

        listeners.onItemUse(Tools.ELECTRICAL_STIMULATOR, DynaToolBehaviors::onStimulator);
        listeners.onItemUse(Tools.ANGEL_GEM, DynaToolBehaviors::onAngelGem);
        listeners.onItemUse(Tools.INVENTORY_FILTER, ctx -> true);
        listeners.onItemUse(Tools.RECIPE_BOOK, ctx -> onRecipeBook(guide, ctx));
        listeners.onItemUse(Tools.PICNIC_BASKET, DynaToolBehaviors::onPicnic);
        listeners.onItemUse(Tools.SOUL_BOUND_PICNIC_BASKET, DynaToolBehaviors::onPicnic);
        listeners.onItemUse(Tools.DIMENSIONAL_HOME, ctx -> true);
        listeners.onItemUse(Tools.ITEM_BAND_HASTE, DynaToolBehaviors::onBand);
        listeners.onItemUse(Tools.ITEM_BAND_HEALTH, DynaToolBehaviors::onBand);
        listeners.onItemUse(
                Tools.TESSERACT_BINDER,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Tools.TESSERACT_BINDER));
        listeners.onItemUse(Tools.WITHER_SKELETON_GOLEM, ctx -> true);
    }

    private static boolean onStimulator(ItemUseContext ctx) {
        STIMULATOR_USES.incrementAndGet();
        return true;
    }

    private static boolean onAngelGem(ItemUseContext ctx) {
        ANGEL_GEM_USES.incrementAndGet();
        return true;
    }

    private static boolean onPicnic(ItemUseContext ctx) {
        PICNIC_USES.incrementAndGet();
        return true;
    }

    private static boolean onBand(ItemUseContext ctx) {
        BAND_USES.incrementAndGet();
        return true;
    }

    private static boolean onRecipeBook(GuideIndex guide, ItemUseContext ctx) {
        RECIPE_BOOK_USES.incrementAndGet();
        new GuideBookSession(ctx.playerId(), guide, guide.progress()).openHome();
        return true;
    }

    public static boolean isTool(SlimefunItemId id) {
        return Tools.ANGEL_GEM.equals(id)
                || Tools.ELECTRICAL_STIMULATOR.equals(id)
                || Tools.PICNIC_BASKET.equals(id)
                || Tools.ITEM_BAND_HASTE.equals(id)
                || Tools.ITEM_BAND_HEALTH.equals(id);
    }
}