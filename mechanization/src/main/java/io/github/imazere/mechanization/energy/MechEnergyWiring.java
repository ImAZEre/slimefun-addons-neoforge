package io.github.imazere.mechanization.energy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNetwork;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.machine.MachineDefinition;

/**
 * Registers Mechanization copper / conductive / super-conductive cables as energy
 * {@link EnergyNodeType#CONNECTOR}s and provides datapack-rate multi-hop transfer with loss.
 *
 * <p>Core {@link EnergyNetwork} still only does direct hops; pathfinding + throughput caps live
 * here so Mechanization can deepen cable parity without a core API bump.
 */
public final class MechEnergyWiring {
    /** Datapack {@code #machines.cf.copper_cable.transfer_rate}. */
    public static final long COPPER_RATE = 256L;
    /** Datapack {@code #machines.cf.conductive_cable.transfer_rate}. */
    public static final long CONDUCTIVE_RATE = 2_048L;
    /** Datapack {@code #machines.cf.super_conductive_cable.transfer_rate} (max int). */
    public static final long SUPER_RATE = Integer.MAX_VALUE;

    private final EnergyNetwork network;
    private final Map<EdgeKey, EnergyCableProperties> edges = new HashMap<>();
    private final EnergyNode generator;
    private final EnergyNode copper;
    private final EnergyNode conductive;
    private final EnergyNode battery;
    private final EnergyNode superCable;
    private final EnergyNode consumer;
    private EnergyTransferResult lastTransfer = EnergyTransferResult.NONE;

    private MechEnergyWiring(
            EnergyNetwork network,
            EnergyNode generator,
            EnergyNode copper,
            EnergyNode conductive,
            EnergyNode battery,
            EnergyNode superCable,
            EnergyNode consumer) {
        this.network = network;
        this.generator = generator;
        this.copper = copper;
        this.conductive = conductive;
        this.battery = battery;
        this.superCable = superCable;
        this.consumer = consumer;
    }

    public static MechEnergyWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        EnergyNetwork energy = api.energy();

        EnergyNode generator = energy.addNode(EnergyNode.create(EnergyNodeType.GENERATOR, 16_000L));
        EnergyNode copper = energy.addNode(EnergyNode.create(EnergyNodeType.CONNECTOR, COPPER_RATE));
        EnergyNode conductive =
                energy.addNode(EnergyNode.create(EnergyNodeType.CONNECTOR, CONDUCTIVE_RATE));
        EnergyNode battery = energy.addNode(EnergyNode.create(EnergyNodeType.CAPACITOR, 50_000L));
        EnergyNode superCable =
                energy.addNode(EnergyNode.create(EnergyNodeType.CONNECTOR, SUPER_RATE));
        EnergyNode consumer = energy.addNode(EnergyNode.create(EnergyNodeType.CONSUMER, 8_000L));

        MechEnergyWiring wiring =
                new MechEnergyWiring(energy, generator, copper, conductive, battery, superCable, consumer);
        wiring.connect(generator.id(), copper.id(), EnergyCableProperties.COPPER);
        wiring.connect(copper.id(), conductive.id(), EnergyCableProperties.CONDUCTIVE);
        wiring.connect(conductive.id(), battery.id(), EnergyCableProperties.CONDUCTIVE);
        wiring.connect(battery.id(), superCable.id(), EnergyCableProperties.SUPER);
        wiring.connect(superCable.id(), consumer.id(), EnergyCableProperties.SUPER);

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.COPPER_CABLE)
                                .energy(EnergyNodeType.CONNECTOR, COPPER_RATE)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.CONDUCTIVE_CABLE)
                                .energy(EnergyNodeType.CONNECTOR, CONDUCTIVE_RATE)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SUPER_CONDUCTIVE_CABLE)
                                .energy(EnergyNodeType.CONNECTOR, SUPER_RATE)
                                .build());

        return wiring;
    }

    /** Records a typed cable edge and mirrors adjacency onto the core {@link EnergyNetwork}. */
    public void connect(UUID a, UUID b, EnergyCableProperties properties) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        Objects.requireNonNull(properties, "properties");
        if (a.equals(b)) {
            return;
        }
        network.connect(a, b);
        edges.put(EdgeKey.of(a, b), properties);
    }

    public Optional<EnergyCableProperties> edgeProperties(UUID a, UUID b) {
        return Optional.ofNullable(edges.get(EdgeKey.of(a, b)));
    }

    public int edgeCount() {
        return edges.size();
    }

    /**
     * Seeds the demo generator and pushes energy along the shortest cable path into the consumer.
     */
    public EnergyTransferResult pushEnergy(long amount) {
        generator.insert(amount);
        lastTransfer = transferAlongPath(generator.id(), consumer.id(), amount);
        return lastTransfer;
    }

    /**
     * Multi-hop transfer along the shortest path with per-edge resistance loss and throughput caps.
     */
    public EnergyTransferResult transferAlongPath(UUID from, UUID to, long amount) {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be >= 0");
        }
        if (amount == 0) {
            return EnergyTransferResult.NONE;
        }
        Optional<List<UUID>> pathOpt = findShortestPath(from, to);
        if (pathOpt.isEmpty()) {
            return new EnergyTransferResult(amount, 0, 0, 0, 0);
        }
        List<UUID> nodes = pathOpt.get();
        int hops = Math.max(0, nodes.size() - 1);
        long capped = amount;
        for (int i = 0; i < hops; i++) {
            EnergyCableProperties props =
                    edges.getOrDefault(EdgeKey.of(nodes.get(i), nodes.get(i + 1)), EnergyCableProperties.DIRECT);
            capped = Math.min(capped, props.throughput());
        }
        if (capped <= 0) {
            return new EnergyTransferResult(amount, 0, 0, 0, hops);
        }

        EnergyNode source = network.getNode(from).orElseThrow();
        EnergyNode sink = network.getNode(to).orElseThrow();
        long extracted = source.extract(capped);
        if (extracted <= 0) {
            return new EnergyTransferResult(amount, 0, 0, 0, hops);
        }

        double survive = 1.0;
        for (int i = 0; i < hops; i++) {
            EnergyCableProperties props =
                    edges.getOrDefault(EdgeKey.of(nodes.get(i), nodes.get(i + 1)), EnergyCableProperties.DIRECT);
            survive *= (1.0 - props.resistance());
        }
        long deliveredTarget = Math.max(0L, Math.round(extracted * survive));
        long delivered = sink.insert(deliveredTarget);
        long lost = extracted - delivered;
        // Refund sink overflow so loss only accounts for cable resistance / capacity miss.
        long undelivered = deliveredTarget - delivered;
        if (undelivered > 0) {
            source.insert(undelivered);
            lost = extracted - delivered - undelivered;
            extracted -= undelivered;
        }
        lastTransfer = new EnergyTransferResult(amount, extracted, delivered, Math.max(0, lost), hops);
        return lastTransfer;
    }

    /** BFS shortest path over core adjacency. */
    public Optional<List<UUID>> findShortestPath(UUID from, UUID to) {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        if (network.getNode(from).isEmpty() || network.getNode(to).isEmpty()) {
            return Optional.empty();
        }
        if (from.equals(to)) {
            return Optional.of(List.of(from));
        }
        Map<UUID, UUID> prev = new HashMap<>();
        ArrayDeque<UUID> queue = new ArrayDeque<>();
        queue.add(from);
        prev.put(from, from);
        while (!queue.isEmpty()) {
            UUID current = queue.removeFirst();
            if (current.equals(to)) {
                break;
            }
            for (UUID next : network.neighbours(current)) {
                if (!prev.containsKey(next)) {
                    prev.put(next, current);
                    queue.addLast(next);
                }
            }
        }
        if (!prev.containsKey(to)) {
            return Optional.empty();
        }
        List<UUID> nodes = new ArrayList<>();
        for (UUID at = to; ; at = prev.get(at)) {
            nodes.add(at);
            if (at.equals(from)) {
                break;
            }
        }
        Collections.reverse(nodes);
        return Optional.of(List.copyOf(nodes));
    }

    public boolean areReachable(UUID a, UUID b) {
        return findShortestPath(a, b).isPresent();
    }

    public EnergyTransferResult lastTransfer() {
        return lastTransfer;
    }

    public EnergyNetwork network() {
        return network;
    }

    public EnergyNode generator() {
        return generator;
    }

    public EnergyNode copper() {
        return copper;
    }

    public EnergyNode conductive() {
        return conductive;
    }

    public EnergyNode battery() {
        return battery;
    }

    public EnergyNode superCable() {
        return superCable;
    }

    public EnergyNode consumer() {
        return consumer;
    }

    private record EdgeKey(UUID lo, UUID hi) {
        static EdgeKey of(UUID a, UUID b) {
            int cmp = a.compareTo(b);
            return cmp <= 0 ? new EdgeKey(a, b) : new EdgeKey(b, a);
        }
    }
}
