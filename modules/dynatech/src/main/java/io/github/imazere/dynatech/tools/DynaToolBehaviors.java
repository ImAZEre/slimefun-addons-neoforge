package io.github.imazere.dynatech.tools;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.guide.DynaResearchGating;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideBookSession;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Item-use behaviors for DynaTech tools (counters + research gates for tests).
 */
public final class DynaToolBehaviors {
    public static final AtomicInteger ANGEL_GEM_USES = new AtomicInteger();
    public static final AtomicInteger STIMULATOR_USES = new AtomicInteger();
    public static final AtomicInteger PICNIC_USES = new AtomicInteger();
    public static final AtomicInteger BAND_USES = new AtomicInteger();
    public static final AtomicInteger RECIPE_BOOK_USES = new AtomicInteger();
    public static final AtomicInteger FILTER_USES = new AtomicInteger();
    public static final AtomicInteger DIMENSIONAL_HOME_USES = new AtomicInteger();
    public static final AtomicInteger AUTO_INPUT_USES = new AtomicInteger();
    public static final AtomicInteger AUTO_OUTPUT_USES = new AtomicInteger();

    private DynaToolBehaviors() {}

    public static void register(
            SlimefunApi api, DynaTechRuntime runtime, AddonListenerRegistry listeners, GuideIndex guide) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(runtime, "runtime");
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");

        listeners.onItemUse(Tools.ELECTRICAL_STIMULATOR, DynaToolBehaviors::onStimulator);
        listeners.onItemUse(Tools.ANGEL_GEM, DynaToolBehaviors::onAngelGem);
        listeners.onItemUse(Tools.INVENTORY_FILTER, ctx -> onInventoryFilter(runtime, ctx));
        listeners.onItemUse(Tools.RECIPE_BOOK, ctx -> onRecipeBook(guide, ctx));
        listeners.onItemUse(Tools.PICNIC_BASKET, DynaToolBehaviors::onPicnic);
        listeners.onItemUse(Tools.SOUL_BOUND_PICNIC_BASKET, DynaToolBehaviors::onPicnic);
        listeners.onItemUse(Tools.DIMENSIONAL_HOME, ctx -> onDimensionalHome(runtime, ctx));
        listeners.onItemUse(Tools.ITEM_BAND_HASTE, DynaToolBehaviors::onBand);
        listeners.onItemUse(Tools.ITEM_BAND_HEALTH, DynaToolBehaviors::onBand);
        listeners.onItemUse(
                Tools.AUTO_INPUT_UPGRADE,
                ctx -> applyUpgrade(api, runtime, ctx, "auto_input", AUTO_INPUT_USES));
        listeners.onItemUse(
                Tools.AUTO_OUTPUT_UPGRADE,
                ctx -> applyUpgrade(api, runtime, ctx, "auto_output", AUTO_OUTPUT_USES));
        listeners.onItemUse(
                Tools.TESSERACT_BINDER,
                ctx ->
                        DynaTesseractBinderLogic.onUse(
                                api,
                                runtime,
                                guide,
                                ctx,
                                DynaTesseractBinderLogic.logicalSneaking(),
                                runtime.tesseractPairs().binderStashOf(ctx.playerId()).map(DynaTesseractBinderLogic::encodeLocation)));
        listeners.onItemUse(Tools.WITHER_SKELETON_GOLEM, ctx -> true);
    }

    private static boolean applyUpgrade(
            SlimefunApi api,
            DynaTechRuntime runtime,
            ItemUseContext ctx,
            String upgradeId,
            AtomicInteger counter) {
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        MachineLocation loc =
                MachineLocation.of(
                        "dynatech",
                        ctx.targetX().orElse(0),
                        ctx.targetY().orElse(64),
                        ctx.targetZ().orElse(0));
        SlimefunItemId target =
                targetMachineId(api, ctx).orElse(null);
        if (target == null || !api.menus().hasPreset(target)) {
            return false;
        }
        if (!runtime.upgrades().apply(loc, upgradeId, "north")) {
            return false;
        }
        api.menus().create(loc, target);
        counter.incrementAndGet();
        return true;
    }

    private static java.util.Optional<SlimefunItemId> targetMachineId(SlimefunApi api, ItemUseContext ctx) {
        if (ctx.targetBlockId().isEmpty()) {
            return java.util.Optional.empty();
        }
        String raw = ctx.targetBlockId().get();
        int colon = raw.indexOf(':');
        if (colon < 0) {
            return java.util.Optional.empty();
        }
        SlimefunItemId id = new SlimefunItemId(raw.substring(0, colon), raw.substring(colon + 1));
        if (!api.items().contains(id)) {
            return java.util.Optional.empty();
        }
        return java.util.Optional.of(id);
    }

    private static boolean onInventoryFilter(DynaTechRuntime runtime, ItemUseContext ctx) {
        FILTER_USES.incrementAndGet();
        runtime.filterBackpacks().openOrCreate(ctx.playerId());
        return true;
    }

    private static boolean onDimensionalHome(DynaTechRuntime runtime, ItemUseContext ctx) {
        DIMENSIONAL_HOME_USES.incrementAndGet();
        var home = runtime.dimensionalHome();
        if (home.chunkId(ctx.playerId()) <= 0) {
            home.assignChunk(ctx.playerId());
        }
        if (home.toggleHome(ctx.playerId())) {
            home.rememberReturn(
                    ctx.playerId(), new DynaDimensionalHomeState.ReturnPosition("minecraft:overworld", 0, 64, 0));
        }
        return true;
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

    /** Logical scoop simulation when entity interact is unavailable (unit tests). */
    public static boolean captureBeeLogical(DynaTechRuntime runtime, LogicalItemStack scoop) {
        if (scoop.slimefunId().filter(io.github.imazere.dynatech.items.Materials.SCOOP::equals).isEmpty()) {
            return false;
        }
        float value = (float) scoop.itemCharge().orElse(512D);
        if (value < 8F) {
            return false;
        }
        runtime.scoopCaptures().incrementAndGet();
        return true;
    }
}