package io.github.imazere.foxymachines.network;

import java.util.Objects;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.network.NetworkChannel;
import io.github.imazere.slimefun.api.network.NetworkChannelType;
import io.github.imazere.slimefun.api.network.WirelessEndpoint;
import io.github.imazere.slimefun.api.network.WirelessNetwork;

/**
 * Binds FoxyMachines forcefield blocks onto core {@link WirelessNetwork} and registers place→BE
 * {@link MachineDefinition#wireless} bindings.
 */
public final class FoxyWirelessWiring {
    public static final String FORCEFIELD_CHANNEL = "foxymachines:forcefield";

    private final WirelessNetwork network;
    private final NetworkChannel forcefieldChannel;
    private final WirelessEndpoint engine;
    private final WirelessEndpoint stabilizer;
    private final WirelessEndpoint dome;

    private FoxyWirelessWiring(
            WirelessNetwork network,
            NetworkChannel forcefieldChannel,
            WirelessEndpoint engine,
            WirelessEndpoint stabilizer,
            WirelessEndpoint dome) {
        this.network = network;
        this.forcefieldChannel = forcefieldChannel;
        this.engine = engine;
        this.stabilizer = stabilizer;
        this.dome = dome;
    }

    public static FoxyWirelessWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WirelessNetwork wireless = api.wireless();

        NetworkChannel channel =
                wireless.createChannel(FORCEFIELD_CHANNEL, NetworkChannelType.ENERGY);

        WirelessEndpoint engine =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 0, 70, 0),
                                NetworkChannelType.ENERGY,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        WirelessEndpoint stabilizer =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 2, 70, 0),
                                NetworkChannelType.ENERGY,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        WirelessEndpoint dome =
                wireless.addEndpoint(
                        WirelessEndpoint.create(
                                MachineLocation.of("minecraft:overworld", 4, 70, 0),
                                NetworkChannelType.ENERGY,
                                WirelessEndpoint.Role.BIDIRECTIONAL));
        wireless.bind(engine.id(), channel.id());
        wireless.bind(stabilizer.id(), channel.id());
        wireless.bind(dome.id(), channel.id());

        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.FORCEFIELD_ENGINE)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.FORCEFIELD_STABILIZER)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.FORCEFIELD_DOME)
                                .wireless(NetworkChannelType.ENERGY, WirelessEndpoint.Role.BIDIRECTIONAL)
                                .build());

        return new FoxyWirelessWiring(wireless, channel, engine, stabilizer, dome);
    }

    public WirelessNetwork network() {
        return network;
    }

    public NetworkChannel forcefieldChannel() {
        return forcefieldChannel;
    }

    public WirelessEndpoint engine() {
        return engine;
    }

    public WirelessEndpoint stabilizer() {
        return stabilizer;
    }

    public WirelessEndpoint dome() {
        return dome;
    }
}
