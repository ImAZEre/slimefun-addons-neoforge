package io.github.imazere.foxymachines.listeners;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Registers item-use / block-interact listeners for FoxyMachines gear, tools, and machines.
 *
 * <p>Combat damage modifiers and forcefield wireless MDs are wired via {@code FoxyCombatWiring} /
 * {@code FoxyWirelessWiring}; listeners claim use/interact events for research gates + wiring tests.
 * Sacrificial mat/brick pedestals do not register interact handlers so {@code MachineBlock} menus open.
 */
public final class FoxyListeners {
    private FoxyListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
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
        listeners.onItemUse(Tools.GHOST_BLOCK_REMOVER, ctx -> true);

        listeners.onToolBreak(
                Gear.CURSED_SWORD,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.CURSED_SWORD));
        listeners.onToolBreak(
                Gear.ELUCIDATOR,
                ctx -> guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Gear.ELUCIDATOR));
        listeners.onToolBreak(Tools.BERRY_BUSH_TRIMMER, ctx -> true);

        listeners.onBlockInteract(
                Machines.ELECTRIC_FURNACE,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.ELECTRIC_FURNACE));
        listeners.onBlockInteract(
                Machines.IMPROVEMENT_CHAMBER,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.IMPROVEMENT_CHAMBER));
        listeners.onBlockInteract(Machines.ELECTRIC_GOLD_REFINERY, ctx -> true);
        listeners.onBlockInteract(Machines.POTION_MIXER, ctx -> true);
        listeners.onBlockInteract(
                Machines.IMPROVEMENT_FORGE,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.IMPROVEMENT_FORGE));
        listeners.onBlockInteract(Machines.FORCEFIELD_ENGINE, ctx -> true);
        // Sacrificial mat / ring-brick pedestals intentionally omit onBlockInteract handlers:
        // returning true cancels NeoForge useBlock and skips MachineBlock.openMenu. Ritual craft
        // stays on the multiblock handler; menus open via MachineBlock place→BE.
    }
}
