package io.github.imazere.mechanization.machines;

import java.util.Objects;
import java.util.UUID;

import io.github.imazere.mechanization.energy.EnergyCableProperties;
import io.github.imazere.mechanization.energy.EnergyTransferResult;
import io.github.imazere.mechanization.energy.MechEnergyWiring;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Energy relay: pulls stored energy from a linked upstream node into this capacitor buffer, then
 * pushes toward a linked downstream sink along {@link MechEnergyWiring} paths.
 */
public final class EnergyRelayLogic implements TickingMachine {
    private final EnergyNode buffer;
    private final MechEnergyWiring wiring;
    private final long energyPerTick;
    private UUID upstream;
    private UUID downstream;
    private long relayed;
    private int cycles;

    public EnergyRelayLogic(EnergyNode buffer, MechEnergyWiring wiring, long energyPerTick) {
        this.buffer = Objects.requireNonNull(buffer, "buffer");
        this.wiring = Objects.requireNonNull(wiring, "wiring");
        this.energyPerTick = energyPerTick;
    }

    public EnergyNode energy() {
        return buffer;
    }

    public long relayed() {
        return relayed;
    }

    public int cycles() {
        return cycles;
    }

    public void linkUpstream(UUID upstreamId) {
        this.upstream = Objects.requireNonNull(upstreamId, "upstreamId");
        wiring.connect(upstream, buffer.id(), EnergyCableProperties.CONDUCTIVE);
    }

    public void linkDownstream(UUID downstreamId) {
        this.downstream = Objects.requireNonNull(downstreamId, "downstreamId");
        wiring.connect(buffer.id(), downstream, EnergyCableProperties.CONDUCTIVE);
    }

    @Override
    public int tick() {
        if (upstream == null || downstream == null) {
            return 0;
        }
        EnergyTransferResult inbound =
                wiring.transferAlongPath(upstream, buffer.id(), energyPerTick);
        EnergyTransferResult outbound =
                wiring.transferAlongPath(buffer.id(), downstream, energyPerTick);
        long moved = inbound.delivered() + outbound.delivered();
        if (moved <= 0) {
            return 0;
        }
        relayed += moved;
        cycles++;
        return 1;
    }
}
