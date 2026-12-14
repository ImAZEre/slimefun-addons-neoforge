package io.github.imazere.advancedtech.listeners;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.advancedtech.machines.CommandHubLogic;
import io.github.imazere.advancedtech.tools.HandheldDiggerLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;

/**
 * Block-interact / tool-break / item-use listeners for AdvancedTech.
 *
 * <p>Fire-cake and digger world FX also live in NeoForge bridge event classes; these API listeners
 * gate research + drive logical parity tests.
 */
public final class AdvancedTechListeners {
    /** Counts logical digger area activations (unit tests / diagnostics). */
    public static final AtomicInteger DIG_ACTIVATIONS = new AtomicInteger();

    /** Counts fire-cake right-clicks that apply fire. */
    public static final AtomicInteger FIRE_CAKE_USES = new AtomicInteger();

    private AdvancedTechListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide, SlimefunApi api) {
        listeners.onBlockInteract(
                Machines.ADVANCED_ASSEMBLER, ctx -> !canUse(guide, ctx.playerId(), Machines.ADVANCED_ASSEMBLER));
        listeners.onBlockInteract(
                Machines.MATTER_FABRICATOR, ctx -> !canUse(guide, ctx.playerId(), Machines.MATTER_FABRICATOR));
        listeners.onBlockInteract(Machines.QUANTUM_GENERATOR, ctx -> false);

        listeners.onBlockInteract(UpstreamBaseItems.COMMAND_HUB, ctx -> handleCommandHub(api, ctx));
        // Upstream cancels right-click on the solar gen (daylight-sensor toggle prevention).
        listeners.onBlockInteract(UpstreamBaseItems.ADVANCED_SOLAR_GEN, ctx -> true);
        listeners.onBlockInteract(UpstreamBaseItems.FIRE_CAKE, ctx -> {
            FIRE_CAKE_USES.incrementAndGet();
            return true;
        });

        listeners.onToolBreak(UpstreamBaseItems.HANDHELD_DIGGER_1, AdvancedTechListeners::handleDigger);
        listeners.onToolBreak(UpstreamBaseItems.HANDHELD_DIGGER_2, AdvancedTechListeners::handleDigger);
        listeners.onToolBreak(UpstreamBaseItems.HANDHELD_DIGGER_3, AdvancedTechListeners::handleDigger);

        listeners.onItemUse(UpstreamBaseItems.HANDHELD_DIGGER_1, ctx -> true);
        listeners.onItemUse(UpstreamBaseItems.HANDHELD_DIGGER_2, ctx -> true);
        listeners.onItemUse(UpstreamBaseItems.HANDHELD_DIGGER_3, ctx -> true);
    }

    /**
     * Returns {@code false} when the hub is ready (engine adjacent) so NeoForge can open the Active
     * Devices menu; {@code true} cancels the interact when the engine is missing.
     */
    private static boolean handleCommandHub(SlimefunApi api, BlockInteractContext ctx) {
        MachineLocation loc = MachineLocation.of("overworld", ctx.x(), ctx.y(), ctx.z());
        return api.worldMachines()
                .get(loc)
                .flatMap(PlacedMachine::logic)
                .filter(CommandHubLogic.class::isInstance)
                .map(CommandHubLogic.class::cast)
                .map(hub -> !hub.engineConnected())
                .orElseGet(() -> !scanEngineNearby(api, loc));
    }

    private static boolean scanEngineNearby(SlimefunApi api, MachineLocation loc) {
        for (MachineLocation neighbor : loc.cardinalNeighbors()) {
            if (api.worldMachines()
                    .get(neighbor)
                    .map(PlacedMachine::itemId)
                    .filter(UpstreamBaseItems.COMMAND_HUB_ENGINE::equals)
                    .isPresent()) {
                return true;
            }
        }
        return false;
    }

    private static boolean handleDigger(BlockBreakContext ctx) {
        SlimefunItemId tool = ctx.toolSlimefunId().orElse(null);
        if (tool == null || !HandheldDiggerLogic.isDigger(tool)) {
            return false;
        }
        DIG_ACTIVATIONS.incrementAndGet();
        // Offsets consumed by AdvancedTechToolEvents for world breaks; logical side just records.
        HandheldDiggerLogic.offsets(tool);
        return false;
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
