package io.github.imazere.slimefunwarfare.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;

/** Wires warfare machine logics + {@link MachineDefinition}s (dual prototype + place→BE). */
public final class MachineBehaviors {
    public static final long BULLET_PRESS_CAPACITY = 6_000L;
    public static final long EXPLOSIVE_SYNTH_CAPACITY = 8_000L;
    public static final long AIR_LIQUEFIER_CAPACITY = 2_048L;

    private final List<Object> behaviors = new ArrayList<>();
    private BulletPressLogic bulletPress;
    private ExplosiveSynthesizerLogic explosiveSynthesizer;
    private AirLiquefierLogic airLiquefier;
    private WarfareMenuMachineLogic ionSeparator;
    private WarfareMenuMachineLogic boominator;
    private WarfareMenuMachineLogic meteorAttractor;
    private WarfareMenuMachineLogic elementForge;
    private ElementalReactorLogic elementalReactor;
    private WarfareMenuMachineLogic moduleManipulator;

    public BulletPressLogic bulletPress() {
        return bulletPress;
    }

    public ExplosiveSynthesizerLogic explosiveSynthesizer() {
        return explosiveSynthesizer;
    }

    public AirLiquefierLogic airLiquefier() {
        return airLiquefier;
    }

    public WarfareMenuMachineLogic ionSeparator() {
        return ionSeparator;
    }

    public WarfareMenuMachineLogic boominator() {
        return boominator;
    }

    public WarfareMenuMachineLogic meteorAttractor() {
        return meteorAttractor;
    }

    public WarfareMenuMachineLogic elementForge() {
        return elementForge;
    }

    public ElementalReactorLogic elementalReactor() {
        return elementalReactor;
    }

    public WarfareMenuMachineLogic moduleManipulator() {
        return moduleManipulator;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode bulletPressNode = EnergyNode.create(EnergyNodeType.CONSUMER, BULLET_PRESS_CAPACITY);
        api.energy().addNode(bulletPressNode);
        pack.bulletPress = new BulletPressLogic(bulletPressNode);
        api.ticker().register(pack.bulletPress);
        pack.behaviors.add(pack.bulletPress);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.BULLET_PRESS)
                                .energy(EnergyNodeType.CONSUMER, BULLET_PRESS_CAPACITY)
                                .logic(ctx -> new BulletPressLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode explosiveSynthesizerNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, EXPLOSIVE_SYNTH_CAPACITY);
        api.energy().addNode(explosiveSynthesizerNode);
        pack.explosiveSynthesizer = new ExplosiveSynthesizerLogic(explosiveSynthesizerNode);
        api.ticker().register(pack.explosiveSynthesizer);
        pack.behaviors.add(pack.explosiveSynthesizer);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.EXPLOSIVE_SYNTHESIZER)
                                .energy(EnergyNodeType.CONSUMER, EXPLOSIVE_SYNTH_CAPACITY)
                                .logic(ctx -> new ExplosiveSynthesizerLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode airLiquefierNode = EnergyNode.create(EnergyNodeType.CONSUMER, AIR_LIQUEFIER_CAPACITY);
        api.energy().addNode(airLiquefierNode);
        pack.airLiquefier = new AirLiquefierLogic(airLiquefierNode);
        api.ticker().register(pack.airLiquefier);
        pack.behaviors.add(pack.airLiquefier);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.AIR_LIQUEFIER)
                                .energy(EnergyNodeType.CONSUMER, AIR_LIQUEFIER_CAPACITY)
                                .fluidTank(8_000L, "slimefunwarfare:liquid_air")
                                .logic(ctx -> new AirLiquefierLogic(requireEnergy(ctx)))
                                .build());

        pack.ionSeparator = registerMenuMachine(api, 16_384L);
        pack.boominator = registerMenuMachine(api, 32_768L);
        pack.meteorAttractor = registerMenuMachine(api, 8_192L);
        pack.elementForge = registerMenuMachine(api, 65_536L);
        EnergyNode elementalReactorNode = EnergyNode.create(EnergyNodeType.GENERATOR, 131_072L);
        api.energy().addNode(elementalReactorNode);
        pack.elementalReactor = new ElementalReactorLogic(elementalReactorNode);
        api.ticker().register(pack.elementalReactor);
        pack.behaviors.add(pack.elementalReactor);
        pack.moduleManipulator = registerMenuMachine(api, 4_096L);

        registerConsumerShell(api, Machines.ION_EXCHANGE_SEPARATOR, 16_384L);
        registerConsumerShell(api, Machines.BOOMINATOR_9000, 32_768L);
        registerConsumerShell(api, Machines.METEOR_ATTRACTOR, 8_192L);
        registerConsumerShell(api, Machines.ELEMENT_FORGE, 65_536L);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.ELEMENTAL_REACTOR)
                                .energy(EnergyNodeType.GENERATOR, 131_072L)
                                .logic(ctx -> new ElementalReactorLogic(requireEnergy(ctx)))
                                .build());
        registerConsumerShell(api, Machines.MODULE_MANIPULATOR, 4_096L);

        return pack;
    }

    private static void registerConsumerShell(SlimefunApi api, io.github.imazere.slimefun.api.item.SlimefunItemId id, long capacity) {
        api.machineDefinitions()
                .register(MachineDefinition.builder(id).energy(EnergyNodeType.CONSUMER, capacity).build());
    }

    private static WarfareMenuMachineLogic registerMenuMachine(SlimefunApi api, long capacity) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        return new WarfareMenuMachineLogic(node);
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
