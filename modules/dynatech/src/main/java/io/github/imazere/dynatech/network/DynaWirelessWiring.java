package io.github.imazere.dynatech.network;

import java.util.Objects;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.network.NetworkChannel;
import io.github.imazere.slimefun.api.network.NetworkChannelType;
import io.github.imazere.slimefun.api.network.WirelessEndpoint;
import io.github.imazere.slimefun.api.network.WirelessNetwork;

/**
 * Binds DynaTech tesseract / wireless energy+item points onto core {@link WirelessNetwork}.
 */
public final class DynaWirelessWiring {
    public static final String ENERGY_CHANNEL = "dynatech:wireless_energy";
    public static final String ITEM_CHANNEL = "dynatech:wireless_item";
    public static final String TESSERACT_CHANNEL = "dynatech:tesseract";

    private final NetworkChannel energyChannel;
    private final NetworkChannel itemChannel;
    private final NetworkChannel tesseractChannel;
    private final WirelessEndpoint energyPoint;
    private final WirelessEndpoint energyBank;
    private final WirelessEndpoint itemInput;
    private final WirelessEndpoint itemOutput;
    private final WirelessEndpoint tesseractA;
    private final WirelessEndpoint tesseractB;

    private DynaWirelessWiring(
            NetworkChannel energyChannel,
            NetworkChannel itemChannel,
            NetworkChannel tesseractChannel,
            WirelessEndpoint energyPoint,
            WirelessEndpoint energyBank,
            WirelessEndpoint itemInput,
            WirelessEndpoint itemOutput,
            WirelessEndpoint tesseractA,
            WirelessEndpoint tesseractB) {
        this.energyChannel = energyChannel;
        this.itemChannel = itemChannel;
        this.tesseractChannel = tesseractChannel;
        this.energyPoint = energyPoint;
        this.energyBank = energyBank;
        this.itemInput = itemInput;
        this.itemOutput = itemOutput;
        this.tesseractA = tesseractA;
        this.tesseractB = tesseractB;
    }

    public static DynaWirelessWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WirelessNetwork wireless = api.wireless();

        NetworkChannel energy = wireless.createChannel(ENERGY_CHANNEL, NetworkChannelType.ENERGY);
        NetworkChannel item = wireless.createChannel(ITEM_CHANNEL, NetworkChannelType.ITEM);
        NetworkChannel tesseract =
                wireless.createChannel(TESSERACT_CHANNEL, NetworkChannelType.MIXED);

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

        // Touch catalog ids so wiring stays tied to registered machines.
        Objects.requireNonNull(Machines.WIRELESS_ENERGY_POINT);
        Objects.requireNonNull(Machines.WIRELESS_ENERGY_BANK);
        Objects.requireNonNull(Machines.WIRELESS_ITEM_INPUT);
        Objects.requireNonNull(Machines.WIRELESS_ITEM_OUTPUT);
        Objects.requireNonNull(Machines.TESSERACT);

        return new DynaWirelessWiring(
                energy,
                item,
                tesseract,
                energyPoint,
                energyBank,
                itemInput,
                itemOutput,
                tesseractA,
                tesseractB);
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
}
