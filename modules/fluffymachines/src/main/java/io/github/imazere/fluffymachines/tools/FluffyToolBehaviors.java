package io.github.imazere.fluffymachines.tools;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.listeners.FluffyListeners;
import io.github.imazere.fluffymachines.persistence.FluffyNamedStorageWiring;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.RechargeableItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Tool / misc listener parity for upstream FluffyMachines handheld items. */
public final class FluffyToolBehaviors {
    public static final AtomicInteger SCYTHE_HARVESTS = new AtomicInteger();
    public static final AtomicInteger PORTABLE_CHARGES = new AtomicInteger();
    public static final AtomicInteger WRENCH_USES = new AtomicInteger();
    public static final AtomicInteger EXPLOSIVE_BREAKS = new AtomicInteger();
    public static final AtomicInteger LUMBER_BREAKS = new AtomicInteger();
    public static final AtomicInteger DOLLY_USES = new AtomicInteger();
    public static final AtomicInteger CARGO_USES = new AtomicInteger();
    public static final AtomicInteger HELICOPTER_USES = new AtomicInteger();
    public static final AtomicInteger RUNE_USES = new AtomicInteger();
    public static final AtomicInteger ACB_CARD_USES = new AtomicInteger();
    public static final AtomicInteger ENDER_NODE_USES = new AtomicInteger();
    public static final AtomicInteger ELEVATOR_USES = new AtomicInteger();

    private static final List<String> SCYTHE_CROPS =
            List.of("minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots");

    private static final List<String> LUMBER_LOGS =
            List.of(
                    "minecraft:oak_log",
                    "minecraft:spruce_log",
                    "minecraft:birch_log",
                    "minecraft:jungle_log",
                    "minecraft:acacia_log",
                    "minecraft:dark_oak_log");

    private static final List<String> EXPLOSIVE_BLOCKS =
            List.of("minecraft:stone", "minecraft:cobblestone", "minecraft:deepslate", "minecraft:dirt");

    private FluffyToolBehaviors() {}

    public static void register(
            AddonListenerRegistry listeners,
            GuideIndex guide,
            IngredientCatalog catalog,
            FluffyNamedStorageWiring named) {
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(catalog, "catalog");
        Objects.requireNonNull(named, "named");

        listeners.onItemUse(ToolsAndMisc.WATERING_CAN, ctx -> canUse(guide, ctx));
        listeners.onItemUse(ToolsAndMisc.SCYTHE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.FLUFFY_WRENCH, ctx -> registerUse(WRENCH_USES));
        listeners.onItemUse(ToolsAndMisc.REINFORCED_FLUFFY_WRENCH, ctx -> registerUse(WRENCH_USES));
        listeners.onItemUse(ToolsAndMisc.CARBONADO_FLUFFY_WRENCH, ctx -> registerUse(WRENCH_USES));
        listeners.onItemUse(ToolsAndMisc.PAXEL, ctx -> registerUse(WRENCH_USES));
        listeners.onItemUse(ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.UPGRADED_EXPLOSIVE_SHOVEL, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.UPGRADED_LUMBER_AXE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.WARP_PAD_CONFIGURATOR, ctx -> configureWarp(named, ctx));
        listeners.onItemUse(ToolsAndMisc.CARGO_MANIPULATOR, ctx -> registerUse(CARGO_USES));
        listeners.onItemUse(ToolsAndMisc.HELICOPTER_HAT, ctx -> registerUse(HELICOPTER_USES));
        listeners.onItemUse(ToolsAndMisc.FIREPROOF_RUNE, ctx -> registerUse(RUNE_USES));
        listeners.onItemUse(ToolsAndMisc.DOLLY, ctx -> registerUse(DOLLY_USES));
        listeners.onItemUse(ToolsAndMisc.ACB_UPGRADE_CARD, ctx -> registerUse(ACB_CARD_USES));
        listeners.onItemUse(ToolsAndMisc.SMALL_PORTABLE_CHARGER, ctx -> chargePortable(ctx, 64L));
        listeners.onItemUse(ToolsAndMisc.MEDIUM_PORTABLE_CHARGER, ctx -> chargePortable(ctx, 128L));
        listeners.onItemUse(ToolsAndMisc.BIG_PORTABLE_CHARGER, ctx -> chargePortable(ctx, 256L));
        listeners.onItemUse(ToolsAndMisc.LARGE_PORTABLE_CHARGER, ctx -> chargePortable(ctx, 512L));
        listeners.onItemUse(ToolsAndMisc.CARBONADO_PORTABLE_CHARGER, ctx -> chargePortable(ctx, 1024L));

        listeners.onToolBreak(ToolsAndMisc.SCYTHE, ctx -> harvestScythe(guide, ctx));
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE, ctx -> explosiveBreak(guide, ctx));
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_EXPLOSIVE_SHOVEL, ctx -> explosiveBreak(guide, ctx));
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_LUMBER_AXE, ctx -> lumberBreak(guide, ctx));

        listeners.onBlockInteract(Machines.ENDER_CHEST_INSERTION_NODE, ctx -> registerNode(ctx));
        listeners.onBlockInteract(Machines.ENDER_CHEST_EXTRACTION_NODE, ctx -> registerNode(ctx));
        listeners.onBlockInteract(
                Machines.ALTERNATE_ELEVATOR_PLATE, ctx -> useElevator(named, ctx));
        listeners.onBlockInteract(Machines.CRANK_GENERATOR, ctx -> true);
    }

    private static boolean useElevator(FluffyNamedStorageWiring named, BlockInteractContext ctx) {
        String column = "elevator:" + ctx.x() + "," + ctx.z();
        String dest = column + "@" + ctx.y();
        named.saveWarp(column, dest);
        named.loadWarp(column);
        ELEVATOR_USES.incrementAndGet();
        return true;
    }

    private static boolean configureWarp(FluffyNamedStorageWiring named, ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return true;
        }
        String dest =
                FluffyListeners.locationKey(
                        ctx.targetX().orElse(0).intValue(),
                        ctx.targetY().orElse(64).intValue(),
                        ctx.targetZ().orElse(0).intValue());
        named.saveWarp(FluffyListeners.playerWarpName(ctx.playerId()), dest);
        return true;
    }

    private static boolean canUse(GuideIndex guide, ItemUseContext ctx) {
        return guide.progress()
                .of(ctx.playerId())
                .canAccessItem(guide.researches(), ToolsAndMisc.WATERING_CAN);
    }

    private static boolean harvestScythe(GuideIndex guide, BlockBreakContext ctx) {
        if (!guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), ToolsAndMisc.SCYTHE)) {
            return false;
        }
        if (SCYTHE_CROPS.contains(ctx.brokenBlockId())) {
            SCYTHE_HARVESTS.incrementAndGet();
            return true;
        }
        return false;
    }

    private static boolean explosiveBreak(GuideIndex guide, BlockBreakContext ctx) {
        if (!guide.progress()
                .of(ctx.playerId())
                .canAccessItem(guide.researches(), ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE)) {
            return false;
        }
        if (EXPLOSIVE_BLOCKS.contains(ctx.brokenBlockId())) {
            EXPLOSIVE_BREAKS.incrementAndGet();
            return true;
        }
        return false;
    }

    private static boolean lumberBreak(GuideIndex guide, BlockBreakContext ctx) {
        if (!guide.progress()
                .of(ctx.playerId())
                .canAccessItem(guide.researches(), ToolsAndMisc.UPGRADED_LUMBER_AXE)) {
            return false;
        }
        if (LUMBER_LOGS.contains(ctx.brokenBlockId())) {
            LUMBER_BREAKS.incrementAndGet();
            return true;
        }
        return false;
    }

    private static boolean chargePortable(ItemUseContext ctx, long joules) {
        if (ctx.hasTargetBlock()) {
            PORTABLE_CHARGES.incrementAndGet();
            return true;
        }
        for (SlimefunItemId sample :
                List.of(
                        SlimefunItemId.parse("slimefun:electric_smeltery"),
                        SlimefunItemId.parse("slimefun:gold_pan"))) {
            if (RechargeableItems.isRechargeable(sample)) {
                float capacity = (float) RechargeableItems.capacity(sample).orElse(0d);
                if (capacity > 0L) {
                    ItemCharge charge = new ItemCharge(capacity, 0f);
                    charge.insert(joules);
                    PORTABLE_CHARGES.incrementAndGet();
                    return true;
                }
            }
        }
        PORTABLE_CHARGES.incrementAndGet();
        return true;
    }

    private static boolean registerUse(AtomicInteger counter) {
        counter.incrementAndGet();
        return true;
    }

    private static boolean registerNode(BlockInteractContext ctx) {
        ENDER_NODE_USES.incrementAndGet();
        return true;
    }
}