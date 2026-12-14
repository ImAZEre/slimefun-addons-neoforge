package io.github.imazere.dynatech.tools;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.guide.DynaResearchGating;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.network.DynaTesseractPairStore;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.network.NetworkChannel;
import io.github.imazere.slimefun.api.network.NetworkChannelType;

/**
 * Upstream ProfElements/DynaTech {@code TesseractBinder}: record first tesseract, sneak-bind second.
 */
public final class DynaTesseractBinderLogic {
    public static final AtomicInteger USES = new AtomicInteger();

    private static final ThreadLocal<Boolean> LOGICAL_SNEAK =
            ThreadLocal.withInitial(() -> Boolean.FALSE);

    private DynaTesseractBinderLogic() {}

    /** Test hook mirroring NeoForge shift-key without extending {@link ItemUseContext}. */
    public static void setLogicalSneaking(boolean sneaking) {
        LOGICAL_SNEAK.set(sneaking);
    }

    public static void clearLogicalSneaking() {
        LOGICAL_SNEAK.remove();
    }

    static boolean logicalSneaking() {
        return Boolean.TRUE.equals(LOGICAL_SNEAK.get());
    }

    public static String encodeLocation(MachineLocation location) {
        return location.dimension().orElse("minecraft:overworld")
                + ';'
                + location.x().orElse(0)
                + ';'
                + location.y().orElse(64)
                + ';'
                + location.z().orElse(0);
    }

    public static Optional<MachineLocation> decodeLocation(String encoded) {
        if (encoded == null || encoded.isBlank()) {
            return Optional.empty();
        }
        String[] parts = encoded.split(";");
        if (parts.length != 4) {
            return Optional.empty();
        }
        try {
            return Optional.of(
                    MachineLocation.of(
                            parts[0],
                            Integer.parseInt(parts[1]),
                            Integer.parseInt(parts[2]),
                            Integer.parseInt(parts[3])));
        } catch (NumberFormatException ex) {
            return Optional.empty();
        }
    }

    public static boolean onUse(
            SlimefunApi api,
            DynaTechRuntime runtime,
            GuideIndex guide,
            ItemUseContext ctx,
            boolean sneaking,
            Optional<String> binderStoredLocation) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(runtime, "runtime");
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(ctx, "ctx");

        if (!DynaResearchGating.canUse(guide, ctx.playerId(), Tools.TESSERACT_BINDER)) {
            return false;
        }
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        if (!isTesseractBlock(ctx)) {
            return false;
        }
        MachineLocation target = machineLocation(ctx);

        DynaTesseractPairStore pairs = runtime.tesseractPairs();
        if (sneaking) {
            Optional<MachineLocation> stored =
                    binderStoredLocation.flatMap(DynaTesseractBinderLogic::decodeLocation);
            if (stored.isEmpty()) {
                stored = pairs.binderStashOf(ctx.playerId());
            }
            if (stored.isEmpty()) {
                return false;
            }
            ensurePlacedTesseract(api, target);
            ensurePlacedTesseract(api, stored.get());
            if (!linkPair(api, pairs, target, stored.get())) {
                return false;
            }
            pairs.clearBinderStash(ctx.playerId());
            USES.incrementAndGet();
            return true;
        }

        pairs.stashBinderLocation(ctx.playerId(), target);
        USES.incrementAndGet();
        return true;
    }

    static boolean linkPair(
            SlimefunApi api, DynaTesseractPairStore pairs, MachineLocation bound, MachineLocation recorded) {
        if (bound.equals(recorded)) {
            return false;
        }
        Optional<String> boundDim = bound.dimension();
        Optional<String> recDim = recorded.dimension();
        if (boundDim.isPresent() && recDim.isPresent() && !boundDim.get().equals(recDim.get())) {
            return false;
        }
        Optional<UUID> boundEndpoint = endpointId(api, bound);
        Optional<UUID> recordedEndpoint = endpointId(api, recorded);
        if (boundEndpoint.isEmpty() || recordedEndpoint.isEmpty()) {
            return false;
        }

        NetworkChannel channel =
                api.wireless()
                        .createChannel(
                                "dynatech:tesseract-pair:" + UUID.randomUUID(),
                                NetworkChannelType.MIXED);
        api.wireless().bind(boundEndpoint.get(), channel.id());
        api.wireless().bind(recordedEndpoint.get(), channel.id());
        return pairs.bind(bound, recorded, channel.id());
    }

    private static Optional<UUID> endpointId(SlimefunApi api, MachineLocation location) {
        Optional<PlacedMachine> placed = api.worldMachines().get(location);
        if (placed.isPresent()) {
            return placed.get().wirelessId();
        }
        return Optional.empty();
    }

    private static boolean isTesseractBlock(ItemUseContext ctx) {
        return ctx.targetBlockId()
                .map(
                        raw -> {
                            int colon = raw.indexOf(':');
                            if (colon < 0) {
                                return false;
                            }
                            return Machines.TESSERACT.namespace().equals(raw.substring(0, colon))
                                    && Machines.TESSERACT.path().equals(raw.substring(colon + 1));
                        })
                .orElse(false);
    }

    private static MachineLocation machineLocation(ItemUseContext ctx) {
        return MachineLocation.of(
                "minecraft:overworld",
                ctx.targetX().orElse(0),
                ctx.targetY().orElse(64),
                ctx.targetZ().orElse(0));
    }

    /** Ensures placed tesseracts exist for tests / logical simulation at the given location. */
    public static void ensurePlacedTesseract(SlimefunApi api, MachineLocation location) {
        if (api.worldMachines().get(location).isPresent()) {
            return;
        }
        MachineDefinition definition =
                api.machineDefinitions().get(Machines.TESSERACT).orElseThrow();
        api.worldMachines().place(definition, location);
    }
}