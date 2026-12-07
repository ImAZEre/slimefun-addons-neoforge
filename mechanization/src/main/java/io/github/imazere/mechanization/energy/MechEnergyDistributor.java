package io.github.imazere.mechanization.energy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Periodic multi-hop energy push from registered generators into reachable capacitors / consumers.
 *
 * <p>Uses {@link MechEnergyWiring#transferAlongPath} (datapack rate + resistance) so Mechanization
 * can distribute without relying on a full node-enumeration API on core {@code EnergyNetwork}.
 */
public final class MechEnergyDistributor implements TickingMachine {
    private final MechEnergyWiring wiring;
    private final List<EnergyNode> sources = new ArrayList<>();
    private final List<EnergyNode> sinks = new ArrayList<>();
    private long deliveredTotal;
    private int distributeTicks;

    public MechEnergyDistributor(MechEnergyWiring wiring) {
        this.wiring = Objects.requireNonNull(wiring, "wiring");
        // Demo topology sinks always participate.
        sinks.add(wiring.battery());
        sinks.add(wiring.consumer());
    }

    public long deliveredTotal() {
        return deliveredTotal;
    }

    public int distributeTicks() {
        return distributeTicks;
    }

    public void addSource(EnergyNode generator) {
        sources.add(Objects.requireNonNull(generator, "generator"));
    }

    public void addSink(EnergyNode sink) {
        sinks.add(Objects.requireNonNull(sink, "sink"));
    }

    /**
     * Attaches a generator energy node onto the Mechanization copper cable so the BFS path can
     * reach batteries and consumers, and registers it as a distribute source.
     */
    public void linkGenerator(EnergyNode generator) {
        Objects.requireNonNull(generator, "generator");
        wiring.connect(generator.id(), wiring.copper().id(), EnergyCableProperties.COPPER);
        addSource(generator);
    }

    @Override
    public int tick() {
        long moved = 0;
        for (EnergyNode source : sources) {
            for (EnergyNode sink : sinks) {
                long available = source.stored();
                if (available <= 0) {
                    break;
                }
                long want = Math.min(available, sink.freeCapacity());
                if (want <= 0) {
                    continue;
                }
                if (!wiring.areReachable(source.id(), sink.id())) {
                    continue;
                }
                EnergyTransferResult result =
                        wiring.transferAlongPath(source.id(), sink.id(), want);
                if (result.delivered() > 0) {
                    moved += result.delivered();
                }
            }
        }
        // Also drain the wiring's built-in demo generator when seeded.
        EnergyNode demoGen = wiring.generator();
        if (demoGen.stored() > 0) {
            for (EnergyNode sink : sinks) {
                long want = Math.min(demoGen.stored(), sink.freeCapacity());
                if (want <= 0) {
                    continue;
                }
                EnergyTransferResult result =
                        wiring.transferAlongPath(demoGen.id(), sink.id(), want);
                if (result.delivered() > 0) {
                    moved += result.delivered();
                }
            }
        }
        if (moved <= 0) {
            return 0;
        }
        deliveredTotal += moved;
        distributeTicks++;
        return 1;
    }
}
