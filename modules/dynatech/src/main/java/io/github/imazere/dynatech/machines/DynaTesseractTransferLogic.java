package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.network.DynaTesseractTransferBuffers;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.network.WirelessTransfer;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Transfers mixed payloads across binder-linked tesseract pairs each tick. */
public final class DynaTesseractTransferLogic implements TickingMachine {
    public static final long MAX_PER_TICK = 64L;

    private final SlimefunApi api;
    private final DynaTechRuntime runtime;
    private long transferred;

    public DynaTesseractTransferLogic(SlimefunApi api, DynaTechRuntime runtime) {
        this.api = Objects.requireNonNull(api, "api");
        this.runtime = Objects.requireNonNull(runtime, "runtime");
    }

    public long transferred() {
        return transferred;
    }

    @Override
    public int tick() {
        long moved = 0L;
        for (MachineLocation from : runtime.tesseractPairs().pairSources()) {
            moved += transferPair(from);
        }
        if (moved > 0) {
            transferred += moved;
        }
        return 1;
    }

    public long transferPair(MachineLocation from) {
        Optional<MachineLocation> to = runtime.tesseractPairs().pairTarget(from);
        if (to.isEmpty()) {
            return 0L;
        }
        Optional<UUID> fromEndpoint = endpointId(from);
        Optional<UUID> toEndpoint = endpointId(to.get());
        if (fromEndpoint.isEmpty() || toEndpoint.isEmpty()) {
            return 0L;
        }
        Optional<UUID> channelId = runtime.tesseractPairs().pairChannel(from);
        if (channelId.isEmpty()) {
            return 0L;
        }
        DynaTesseractTransferBuffers buffers = runtime.tesseractBuffers();
        UUID fromId = fromEndpoint.get();
        UUID toId = toEndpoint.get();
        long viaBuffers = buffers.pull(fromId, toId, MAX_PER_TICK);
        if (viaBuffers > 0) {
            return viaBuffers;
        }
        return WirelessTransfer.transferAll(
                api.wireless(),
                channelId.get(),
                (input, output) -> {
                    if (input.equals(fromId) && output.equals(toId)) {
                        return buffers.pull(fromId, toId, MAX_PER_TICK);
                    }
                    if (input.equals(toId) && output.equals(fromId)) {
                        return buffers.pull(toId, fromId, MAX_PER_TICK);
                    }
                    return 0L;
                });
    }

    private Optional<UUID> endpointId(MachineLocation location) {
        Optional<PlacedMachine> placed = api.worldMachines().get(location);
        return placed.flatMap(PlacedMachine::wirelessId);
    }
}