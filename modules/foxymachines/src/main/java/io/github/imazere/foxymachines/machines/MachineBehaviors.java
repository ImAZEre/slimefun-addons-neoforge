package io.github.imazere.foxymachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;

/** Wires FoxyMachines logics + {@link MachineDefinition}s (dual prototype + place→BE). */
public final class MachineBehaviors {
    public static final long ELECTRIC_FURNACE_CAPACITY = 5_000L;
    public static final long IMPROVEMENT_CHAMBER_CAPACITY = 10_000L;
    public static final long IMPROVEMENT_FORGE_CAPACITY = 15_000L;
    public static final long ELECTRIC_GOLD_REFINERY_CAPACITY = 12_000L;
    public static final long POTION_MIXER_CAPACITY = 6_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private ElectricFurnaceLogic electricFurnace;
    private ImprovementChamberLogic improvementChamber;
    private ImprovementForgeLogic improvementForge;
    private ElectricGoldRefineryLogic electricGoldRefinery;
    private PotionMixerLogic potionMixer;

    public ElectricFurnaceLogic electricFurnace() {
        return electricFurnace;
    }

    public ImprovementChamberLogic improvementChamber() {
        return improvementChamber;
    }

    public ImprovementForgeLogic improvementForge() {
        return improvementForge;
    }

    public ElectricGoldRefineryLogic electricGoldRefinery() {
        return electricGoldRefinery;
    }

    public PotionMixerLogic potionMixer() {
        return potionMixer;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode electricFurnaceNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_FURNACE_CAPACITY);
        api.energy().addNode(electricFurnaceNode);
        pack.electricFurnace = new ElectricFurnaceLogic(electricFurnaceNode);
        api.ticker().register(pack.electricFurnace);
        pack.behaviors.add(pack.electricFurnace);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.ELECTRIC_FURNACE)
                                .energy(EnergyNodeType.CONSUMER, ELECTRIC_FURNACE_CAPACITY)
                                .logic(ctx -> new ElectricFurnaceLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode improvementChamberNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, IMPROVEMENT_CHAMBER_CAPACITY);
        api.energy().addNode(improvementChamberNode);
        pack.improvementChamber = new ImprovementChamberLogic(improvementChamberNode);
        api.ticker().register(pack.improvementChamber);
        pack.behaviors.add(pack.improvementChamber);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.IMPROVEMENT_CHAMBER)
                                .energy(EnergyNodeType.CONSUMER, IMPROVEMENT_CHAMBER_CAPACITY)
                                .logic(ctx -> new ImprovementChamberLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode improvementForgeNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, IMPROVEMENT_FORGE_CAPACITY);
        api.energy().addNode(improvementForgeNode);
        pack.improvementForge = new ImprovementForgeLogic(improvementForgeNode);
        api.ticker().register(pack.improvementForge);
        pack.behaviors.add(pack.improvementForge);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.IMPROVEMENT_FORGE)
                                .energy(EnergyNodeType.CONSUMER, IMPROVEMENT_FORGE_CAPACITY)
                                .logic(ctx -> new ImprovementForgeLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode goldRefineryNode =
                EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_GOLD_REFINERY_CAPACITY);
        api.energy().addNode(goldRefineryNode);
        pack.electricGoldRefinery = new ElectricGoldRefineryLogic(goldRefineryNode);
        api.ticker().register(pack.electricGoldRefinery);
        pack.behaviors.add(pack.electricGoldRefinery);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.ELECTRIC_GOLD_REFINERY)
                                .energy(EnergyNodeType.CONSUMER, ELECTRIC_GOLD_REFINERY_CAPACITY)
                                .logic(ctx -> new ElectricGoldRefineryLogic(requireEnergy(ctx)))
                                .build());

        EnergyNode potionMixerNode = EnergyNode.create(EnergyNodeType.CONSUMER, POTION_MIXER_CAPACITY);
        api.energy().addNode(potionMixerNode);
        pack.potionMixer = new PotionMixerLogic(potionMixerNode);
        api.ticker().register(pack.potionMixer);
        pack.behaviors.add(pack.potionMixer);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.POTION_MIXER)
                                .energy(EnergyNodeType.CONSUMER, POTION_MIXER_CAPACITY)
                                .logic(ctx -> new PotionMixerLogic(requireEnergy(ctx)))
                                .build());

        // Sacrificial mat + ring-brick pedestals: inventory via BlockMenu presets; MD attaches
        // place→BE tracker (idle ticker) so menus/ItemHandlers stay world-bound.
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                                .logic(ctx -> () -> 0)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS)
                                .logic(ctx -> () -> 0)
                                .build());

        return pack;
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
