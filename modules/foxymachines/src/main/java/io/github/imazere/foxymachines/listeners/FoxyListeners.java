package io.github.imazere.foxymachines.listeners;

import io.github.imazere.foxymachines.ghost.GhostBlockStore;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.multiblock.SacrificialAltarRitual;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Registers item-use / block-interact listeners for FoxyMachines gear, tools, and machines.
 *
 * <p>Combat damage modifiers and forcefield wireless MDs are wired via {@code FoxyCombatWiring} /
 * {@code FoxyWirelessWiring}; listeners claim use/interact events for research gates + wiring tests.
 * Block interacts on menu machines return {@code false} (or cancel only when research is denied) so
 * NeoForge does not skip {@code MachineBlock.openMenu}. Sacrificial mat deposits catalysts then
 * returns {@code false} for the same reason. Forcefield engines seed gameplay ghosts into {@link
 * GhostBlockStore}; {@code ghost_block_remover} clears targeted ghosts (dynamic {@code
 * GHOST_BLOCK_*} / {@code _UI_*} catalog markers stay intentional skips).
 */
public final class FoxyListeners {
    /** Shared gameplay ghost registry (forcefield shells, etc.). */
    public static final GhostBlockStore GHOSTS = new GhostBlockStore();

    private FoxyListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide, BlockMenuRegistry menus) {
        java.util.Objects.requireNonNull(guide, "guide");
        java.util.Objects.requireNonNull(menus, "menus");
        listeners.onItemUse(
                Gear.CURSED_SWORD,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.CURSED_SWORD));
        listeners.onItemUse(Gear.CELESTIAL_SWORD, ctx -> true);
        listeners.onItemUse(
                Gear.ELUCIDATOR,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.ELUCIDATOR));
        listeners.onItemUse(Gear.HEALING_BOW, ctx -> true);
        listeners.onItemUse(Gear.ACRI_ARCUM, ctx -> true);

        listeners.onItemUse(Tools.ELECTRIC_WIND_STAFF, ctx -> true);
        listeners.onItemUse(Tools.ELECTRIC_FIRE_STAFF, ctx -> true);
        listeners.onItemUse(Tools.ELECTRIC_FIRE_STAFF_II, ctx -> true);
        listeners.onItemUse(Tools.POSEIDONS_FISHING_ROD, ctx -> true);
        listeners.onItemUse(Tools.REMOTE_CONTROLLER, ctx -> true);
        listeners.onItemUse(Tools.FILL_WAND, ctx -> true);
        listeners.onItemUse(Tools.SPONGE_WAND, ctx -> true);
        listeners.onItemUse(Tools.GHOST_BLOCK_REMOVER, FoxyListeners::removeGhost);

        listeners.onToolBreak(
                Gear.CURSED_SWORD,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.CURSED_SWORD));
        listeners.onToolBreak(
                Gear.ELUCIDATOR,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.ELUCIDATOR));
        listeners.onToolBreak(Tools.BERRY_BUSH_TRIMMER, ctx -> true);

        listeners.onBlockInteract(Machines.ELECTRIC_FURNACE,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.ELECTRIC_FURNACE));
        listeners.onBlockInteract(Machines.IMPROVEMENT_CHAMBER,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.IMPROVEMENT_CHAMBER));
        listeners.onBlockInteract(Machines.ELECTRIC_GOLD_REFINERY, ctx -> false);
        listeners.onBlockInteract(Machines.POTION_MIXER, ctx -> false);
        listeners.onBlockInteract(Machines.IMPROVEMENT_FORGE,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.IMPROVEMENT_FORGE));
        listeners.onBlockInteract(
                Machines.FORCEFIELD_ENGINE,
                ctx -> {
                    // Seed a gameplay ghost shell above the engine for remover tests / UX.
                    GHOSTS.place(
                            MachineLocation.of("overworld", ctx.x(), ctx.y() + 1, ctx.z()),
                            Machines.FORCEFIELD_ENGINE,
                            "forcefield_shell");
                    return true;
                });
        listeners.onBlockInteract(
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE,
                ctx -> {
                    ctx.heldItemId()
                            .ifPresent(
                                    held -> {
                                        if (SacrificialAltarRitual.tryDepositHeldCatalyst(
                                                menus,
                                                ctx.x(),
                                                ctx.y(),
                                                ctx.z(),
                                                held)) {
                                            SacrificialAltarRitual.tryConsumeOneHeldFromPlayer(
                                                    ctx.playerId(), held);
                                        }
                                    });
                    // false → do not cancel useBlock so BoundMachine menus still open.
                    return false;
                });
    }

    static boolean removeGhost(ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return true;
        }
        MachineLocation target =
                MachineLocation.of(
                        "overworld",
                        ctx.targetX().orElseThrow(),
                        ctx.targetY().orElseThrow(),
                        ctx.targetZ().orElseThrow());
        GHOSTS.remove(target);
        return true;
    }
}
