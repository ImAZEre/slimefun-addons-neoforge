package io.github.imazere.betternucleargenerator.listeners;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for betternucleargenerator; researched unlocks gated via guide progress. */
public final class BetterNuclearGeneratorListeners {
    public static final AtomicInteger CORE_OPENS = new AtomicInteger();
    public static final AtomicInteger HOLOGRAM_REQUESTS = new AtomicInteger();

    private BetterNuclearGeneratorListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.NUCLEAR_REACTOR, ctx -> !canUse(guide, ctx.playerId(), Machines.NUCLEAR_REACTOR));
        listeners.onBlockInteract(
                Machines.FUEL_ENRICHER, ctx -> !canUse(guide, ctx.playerId(), Machines.FUEL_ENRICHER));
        listeners.onBlockInteract(Machines.COOLANT_INJECTOR, ctx -> false);

        listeners.onBlockInteract(
                UpstreamReactor.REACTOR_CORE,
                ctx -> {
                    if (!canUse(guide, ctx.playerId(), UpstreamReactor.REACTOR_CORE)) {
                        return true; // cancel
                    }
                    CORE_OPENS.incrementAndGet();
                    // Upstream status slot click shows hologram; interact counts as request.
                    HOLOGRAM_REQUESTS.incrementAndGet();
                    return false;
                });
        listeners.onBlockInteract(
                UpstreamReactor.SUPER_FREEZER,
                ctx -> !canUse(guide, ctx.playerId(), UpstreamReactor.SUPER_FREEZER));
        listeners.onBlockInteract(UpstreamReactor.REACTOR_STOP, ctx -> false);
        listeners.onBlockInteract(UpstreamReactor.REACTOR_INPUT, ctx -> false);
        listeners.onBlockInteract(UpstreamReactor.REACTOR_OUTPUT, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
