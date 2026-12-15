package io.github.imazere.geneticchickengineering.tools;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.geneticchickengineering.chicken.GceChickenCodec;
import io.github.imazere.geneticchickengineering.genetics.Dna;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.catalog.gameplay.WorldActionHooks;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Pocket chicken release and resource-egg fluid placement (logical + world hooks). */
public final class GceItemBehaviors {
    public static final AtomicInteger CHICKEN_SPAWNS = new AtomicInteger();
    public static final AtomicInteger FLUID_PLACEMENTS = new AtomicInteger();

    private GceItemBehaviors() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(UpstreamGce.POCKET_CHICKEN, GceItemBehaviors::releasePocketChicken);
        listeners.onItemUse(UpstreamGce.WATER_EGG, ctx -> placeFluid(ctx, "minecraft:water"));
        listeners.onItemUse(UpstreamGce.LAVA_EGG, ctx -> placeFluid(ctx, "minecraft:lava"));
        listeners.onItemUse(UpstreamGce.CHICKEN_NET, ctx -> {
            // World entity capture is handled in {@link GceGameplayHooks}; cancel air-use.
            return true;
        });
    }

    private static boolean releasePocketChicken(ItemUseContext context) {
        if (!context.hasTargetBlock()) {
            return true;
        }
        MachineLocation origin =
                MachineLocation.of(
                        "gce:player",
                        context.targetX().orElse(0),
                        context.targetY().orElse(64),
                        context.targetZ().orElse(0));
        boolean spawned =
                WorldActionHooks.entitySpawn()
                        .spawn(origin, "minecraft:chicken");
        if (spawned) {
            CHICKEN_SPAWNS.incrementAndGet();
        }
        return true;
    }

    private static boolean placeFluid(ItemUseContext context, String fluidBlockId) {
        if (!context.hasTargetBlock()) {
            return true;
        }
        MachineLocation origin =
                MachineLocation.of(
                        "gce:player",
                        context.targetX().orElse(0),
                        context.targetY().orElse(64) + 1,
                        context.targetZ().orElse(0));
        boolean placed =
                WorldActionHooks.blockPlacer()
                        .place(origin, io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofVanilla(fluidBlockId, 1));
        if (placed) {
            FLUID_PLACEMENTS.incrementAndGet();
        }
        return true;
    }

    /** Logical capture used by tests and {@link io.github.imazere.geneticchickengineering.bridge.GceGameplayHooks}. */
    public static io.github.imazere.slimefun.api.inventory.LogicalItemStack captureWildChicken() {
        return GceChickenCodec.freshCapture(1);
    }

    public static io.github.imazere.slimefun.api.inventory.LogicalItemStack typedChicken(
            int typing, boolean baby) {
        return GceChickenCodec.withDna(new Dna(typing), baby, GceChickenCodec.DEFAULT_HEALTH, 1);
    }
}