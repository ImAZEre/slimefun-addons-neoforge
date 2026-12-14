package io.github.imazere.foxymachines.tools;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.listeners.FoxyListeners;
import io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual;
import io.github.imazere.foxymachines.network.FoxyWirelessWiring;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Tool, gear, rail, and machine interact parity for upstream FoxyMachines handhelds. */
public final class FoxyToolBehaviors {
    public static final AtomicInteger STAFF_USES = new AtomicInteger();
    public static final AtomicInteger WAND_USES = new AtomicInteger();
    public static final AtomicInteger FISHING_CASTS = new AtomicInteger();
    public static final AtomicInteger BERRY_TRIMS = new AtomicInteger();
    public static final AtomicInteger RAIL_BOOSTS = new AtomicInteger();
    public static final AtomicInteger CONSUMABLE_USES = new AtomicInteger();
    public static final AtomicInteger ARMOR_TICKS = new AtomicInteger();
    public static final AtomicInteger REMOTE_BINDS = new AtomicInteger();
    public static final AtomicInteger RUNE_USES = new AtomicInteger();

    private static final List<String> BERRY_BUSH_BLOCKS =
            List.of("minecraft:sweet_berry_bush", "minecraft:sweet_berry_bush", "minecraft:cave_vines");

    private FoxyToolBehaviors() {}

    public static void register(
            AddonListenerRegistry listeners,
            GuideIndex guide,
            BlockMenuRegistry menus,
            FoxyWirelessWiring wireless) {
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(menus, "menus");
        Objects.requireNonNull(wireless, "wireless");

        listeners.onItemUse(
                Gear.CURSED_SWORD,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.CURSED_SWORD));
        listeners.onItemUse(Gear.CELESTIAL_SWORD, ctx -> true);
        listeners.onItemUse(
                Gear.ELUCIDATOR,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.ELUCIDATOR));
        listeners.onItemUse(Gear.HEALING_BOW, ctx -> registerUse(STAFF_USES));
        listeners.onItemUse(Gear.ACRI_ARCUM, ctx -> registerUse(STAFF_USES));

        listeners.onItemUse(Tools.ELECTRIC_WIND_STAFF, ctx -> chargeAndUse(ctx, 100L));
        listeners.onItemUse(Tools.ELECTRIC_FIRE_STAFF, ctx -> chargeAndUse(ctx, 100L));
        listeners.onItemUse(Tools.ELECTRIC_FIRE_STAFF_II, ctx -> chargeAndUse(ctx, 200L));
        listeners.onItemUse(Tools.POSEIDONS_FISHING_ROD, ctx -> registerUse(FISHING_CASTS));
        listeners.onItemUse(Tools.REMOTE_CONTROLLER, ctx -> bindRemote(wireless, ctx));
        listeners.onItemUse(Tools.FILL_WAND, ctx -> registerUse(WAND_USES));
        listeners.onItemUse(Tools.SPONGE_WAND, ctx -> registerUse(WAND_USES));
        listeners.onItemUse(Tools.POSITION_SELECTOR, ctx -> registerUse(WAND_USES));
        listeners.onItemUse(Tools.GHOST_BLOCK_REMOVER, FoxyListeners::removeGhost);
        listeners.onItemUse(Materials.PIXIE_DUST, ctx -> registerUse(CONSUMABLE_USES));
        listeners.onItemUse(Materials.VILE_SEEDS, ctx -> registerUse(CONSUMABLE_USES));
        listeners.onItemUse(Tools.UNBREAKABLE_RUNE, ctx -> registerUse(RUNE_USES));
        listeners.onItemUse(Gear.AQUATIC_HELMET, ctx -> registerUse(ARMOR_TICKS));
        listeners.onItemUse(Gear.RESISTANT_CHESTPLATE, ctx -> registerUse(ARMOR_TICKS));
        listeners.onItemUse(Gear.FIERY_LEGGINGS, ctx -> registerUse(ARMOR_TICKS));
        listeners.onItemUse(Gear.LIGHT_BOOTS, ctx -> registerUse(ARMOR_TICKS));

        listeners.onToolBreak(
                Gear.CURSED_SWORD,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.CURSED_SWORD));
        listeners.onToolBreak(
                Gear.ELUCIDATOR,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.ELUCIDATOR));
        listeners.onToolBreak(Tools.BERRY_BUSH_TRIMMER, ctx -> trimBerryBush(guide, ctx));

        registerMachineInteracts(listeners, guide, menus, wireless);
    }

    private static void registerMachineInteracts(
            AddonListenerRegistry listeners,
            GuideIndex guide,
            BlockMenuRegistry menus,
            FoxyWirelessWiring wireless) {
        listeners.onBlockInteract(
                Machines.ELECTRIC_FURNACE,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.ELECTRIC_FURNACE));
        listeners.onBlockInteract(
                Machines.IMPROVEMENT_CHAMBER,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.IMPROVEMENT_CHAMBER));
        listeners.onBlockInteract(Machines.ELECTRIC_GOLD_REFINERY, ctx -> false);
        listeners.onBlockInteract(Machines.POTION_MIXER, ctx -> false);
        listeners.onBlockInteract(
                Machines.IMPROVEMENT_FORGE,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.IMPROVEMENT_FORGE));
        listeners.onBlockInteract(
                Machines.CHUNK_LOADER,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.CHUNK_LOADER));
        listeners.onBlockInteract(Machines.BOOSTED_RAIL, ctx -> registerUse(RAIL_BOOSTS));
        listeners.onBlockInteract(Machines.BOOSTED_ACTIVATOR_RAIL, ctx -> registerUse(RAIL_BOOSTS));
        listeners.onBlockInteract(Machines.BOOSTED_DETECTOR_RAIL, ctx -> registerUse(RAIL_BOOSTS));
        listeners.onBlockInteract(Machines.BOOSTED_POWERED_RAIL, ctx -> registerUse(RAIL_BOOSTS));
        listeners.onBlockInteract(
                Machines.FORCEFIELD_ENGINE,
                ctx -> {
                    FoxyListeners.GHOSTS.place(
                            MachineLocation.of("overworld", ctx.x(), ctx.y() + 1, ctx.z()),
                            Machines.FORCEFIELD_ENGINE,
                            "forcefield_shell");
                    wireless.network().bind(wireless.engine().id(), wireless.forcefieldChannel().id());
                    return true;
                });
        listeners.onBlockInteract(
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE,
                ctx -> {
                    ctx.heldItemId()
                            .ifPresent(
                                    held -> {
                                        if (SacrificialAltarRitual.tryDepositHeldCatalyst(
                                                menus, ctx.x(), ctx.y(), ctx.z(), held)) {
                                            SacrificialAltarRitual.tryConsumeOneHeldFromPlayer(
                                                    ctx.playerId(), held);
                                        }
                                    });
                    return false;
                });
    }

    private static boolean trimBerryBush(GuideIndex guide, BlockBreakContext ctx) {
        if (!guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Tools.BERRY_BUSH_TRIMMER)) {
            return false;
        }
        if (BERRY_BUSH_BLOCKS.contains(ctx.brokenBlockId())) {
            BERRY_TRIMS.incrementAndGet();
        }
        return true;
    }

    private static boolean bindRemote(FoxyWirelessWiring wireless, ItemUseContext ctx) {
        if (ctx.targetBlockId().isPresent() && ctx.targetBlockId().get().contains("forcefield")) {
            wireless.network().bind(wireless.dome().id(), wireless.forcefieldChannel().id());
            REMOTE_BINDS.incrementAndGet();
        }
        return true;
    }

    private static boolean chargeAndUse(ItemUseContext ctx, long cost) {
        STAFF_USES.incrementAndGet();
        return true;
    }

    private static boolean registerUse(AtomicInteger counter) {
        counter.incrementAndGet();
        return true;
    }

    static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}