package io.github.imazere.dynatech.network;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiFunction;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.network.NetworkChannel;
import io.github.imazere.slimefun.api.network.NetworkChannelType;
import io.github.imazere.slimefun.api.network.WirelessEndpoint;
import io.github.imazere.slimefun.api.network.WirelessNetwork;
import io.github.imazere.slimefun.api.network.WirelessTransfer;

/**
 * Binds DynaTech tesseract / wireless energy+item points onto core {@link WirelessNetwork},
 * registers place→BE {@link MachineDefinition#wireless} bindings, and exposes caller-owned
 * {@link WirelessTransfer#transferAll} helpers.
 */
public final class DynaWirelessWiring {
    public static final String ENERGY_CHANNEL = "dynatech:wireless_energy";
    public static final String ITEM_CHANNEL = "dynatech:wireless_item";
    public static final String TESSERACT_CHANNEL = "dynatech:tesseract";
    public static final String CHARGER_CHANNEL = "dynatech:wireless_charger";

    private final WirelessNetwork network;
    private final NetworkChannel energyChannel;
    private final NetworkChannel itemChannel;
    private final NetworkChannel tesseractChannel;
    private final NetworkChannel chargerChannel;
    private final WirelessEndpoint energyPoint;
    private final WirelessEndpoint energyBank;
    private final WirelessEndpoint itemInput;
    private final WirelessEndpoint itemOutput;
    private final WirelessEndpoint tesseractA;
    private final WirelessEndpoint tesseractB;
    private final WirelessEndpoint charger;
    private final ConcurrentHashMap<java.util.UUID, AtomicLong> buffers = new ConcurrentHashMap<>();

    private DynaWirelessWiring(
            WirelessNetwork network,
            NetworkChannel energyChannel,
            NetworkChannel itemChannel,
            NetworkChannel tesseractChannel,
            NetworkChannel chargerChannel,
            WirelessEndpoint energyPoint,
            WirelessEndpoint energyBank,
            WirelessEndpoint itemInput,
            WirelessEndpoint itemOutput,
            WirelessEndpoint tesseractA,
            WirelessEndpoint tesseractB,
            WirelessEndpoint charger) {
        this.network = network;
        this.energyChannel = energyChannel;
        this.itemChannel = itemChannel;
        this.tesseractChannel = tesseractChannel;
        this.chargerChannel = chargerChannel;
        this.energyPoint = energyPoint;
        this.energyBank = energyBank;
        this.itemInput = itemInput;
        this.itemOutput = itemOutput;
        this.tesseractA = tesseractA;
        this.tesseractB = tesseractB;
        this.charger = charger;
    }

    public static DynaWirelessWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WirelessNetwork wireless = api.wireless();

        NetworkChannel energy = wireless.createChannel(ENERGY_CHANNEL, NetworkChannelType.ENERGY);
        NetworkChannel item = wireless.createChannel(ITEM_CHANNEL, NetworkChannelType.ITEM);
        NetworkChannel tesseract =
                wireless.createChannel(TESSERACT_CHANNEL, NetworkChannelType.MIXED);
        NetworkChannel chargerChannel =
                wireless.createChannel(CHARGER_CHANNEL, NetworkChannelType.ENERGY);

        WirelessEndpoint energyPoint =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 0, 64, 0),
                                NetworkChannelType.ENERGY,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        WirelessEndpoint energyBank =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 2, 64, 0),
                                NetworkChannelType.ENERGY,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        wireless.bind(energyPoint.id(), energy.id());
        wireless.bind(energyBank.id(), energy.id());

        WirelessEndpoint itemInput =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 4, 64, 0),
                                NetworkChannelType.ITEM,
                                WirelessEndpoint.Role.INPUT));
        WirelessEndpoint itemOutput =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 6, 64, 0),
                                NetworkChannelType.ITEM,
                                WirelessEndpoint.Role.OUTPUT));
        wireless.bind(itemInput.id(), item.id());
        wireless.bind(itemOutput.id(), item.id());

        WirelessEndpoint tesseractA =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 8, 64, 0),
                                NetworkChannelType.MIXED,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        WirelessEndpoint tesseractB =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 10, 64, 0),
                                NetworkChannelType.MIXED,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        wireless.bind(tesseractA.id(), tesseract.id());
        wireless.bind(tesseractB.id(), tesseract.id());

        WirelessEndpoint charger =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 12, 64, 0),
                                NetworkChannelType.ENERGY,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        wireless.bind(charger.id(), chargerChannel.id());

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WIRELESS_ENERGY_POINT)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WIRELESS_ENERGY_BANK)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WIRELESS_ITEM_INPUT)
                                .wireless(NetworkChannelType.ITEM, WirelessEndpoint.Role.INPUT)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.WIRELESS_ITEM_OUTPUT)
                                .wireless(NetworkChannelType.ITEM, WirelessEndpoint.Role.OUTPUT)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.TESSERACT)
                                .wireless(NetworkChannelType.MIXED, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .build());
        // WIRELESS_CHARGER MD (energy + wireless) is registered in MachineBehaviors.

        return new DynaWirelessWiring(
                wireless,
                energy,
                item,
                tesseract,
                chargerChannel,
                energyPoint,
                energyBank,
                itemInput,
                itemOutput,
                tesseractA,
                tesseractB,
                charger);
    }

    /**
     * Seeds the energy point with {@code amount} and pushes to the energy bank via
     * {@link WirelessTransfer#transferAll}.
     */
    public long transferEnergy(long amount) {
        buffer(energyPoint.id()).addAndGet(amount);
        return WirelessTransfer.transferAll(
                network, energyChannel.id(), directed(energyPoint.id(), energyBank.id(), amount));
    }

    /** Pushes caller-owned units into the wireless charger endpoint buffer. */
    public long depositCharger(long amount) {
        if (amount <= 0) {
            return 0L;
        }
        return buffer(charger.id()).addAndGet(amount);
    }

    /** Attempts an energy-point → energy-bank pull (used by {@link io.github.imazere.dynatech.machines.WirelessTickLogic}). */
    public long distributeEnergyTick(long amount) {
        return transferEnergy(amount);
    }

    /** Moves caller-owned item units across the item channel (input → output). */
    public long transferItems(long amount) {
        buffer(itemInput.id()).addAndGet(amount);
        return WirelessTransfer.transferAll(
                network, itemChannel.id(), directed(itemInput.id(), itemOutput.id(), amount));
    }

    /** Moves caller-owned mixed payload across the tesseract channel (A → B). */
    public long transferTesseract(long amount) {
        buffer(tesseractA.id()).addAndGet(amount);
        return WirelessTransfer.transferAll(
                network, tesseractChannel.id(), directed(tesseractA.id(), tesseractB.id(), amount));
    }

    private BiFunction<java.util.UUID, java.util.UUID, Long> directed(
            java.util.UUID fromId, java.util.UUID toId, long maxPerPair) {
        return (from, to) -> {
            if (!from.equals(fromId) || !to.equals(toId)) {
                return 0L;
            }
            AtomicLong source = buffer(from);
            long available = Math.min(maxPerPair, source.get());
            if (available <= 0) {
                return 0L;
            }
            source.addAndGet(-available);
            buffer(to).addAndGet(available);
            return available;
        };
    }

    private AtomicLong buffer(java.util.UUID endpointId) {
        return buffers.computeIfAbsent(endpointId, id -> new AtomicLong());
    }

    public long bufferOf(java.util.UUID endpointId) {
        AtomicLong value = buffers.get(endpointId);
        return value == null ? 0L : value.get();
    }

    public NetworkChannel energyChannel() {
        return energyChannel;
    }

    public NetworkChannel itemChannel() {
        return itemChannel;
    }

    public NetworkChannel tesseractChannel() {
        return tesseractChannel;
    }

    public NetworkChannel chargerChannel() {
        return chargerChannel;
    }

    public WirelessEndpoint energyPoint() {
        return energyPoint;
    }

    public WirelessEndpoint energyBank() {
        return energyBank;
    }

    public WirelessEndpoint itemInput() {
        return itemInput;
    }

    public WirelessEndpoint itemOutput() {
        return itemOutput;
    }

    public WirelessEndpoint tesseractA() {
        return tesseractA;
    }

    public WirelessEndpoint tesseractB() {
        return tesseractB;
    }

    public WirelessEndpoint charger() {
        return charger;
    }
}
