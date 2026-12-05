package io.github.imazere.foxymachines.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

public final class MachineBehaviors {
    public static final long ELECTRIC_FURNACE_CAPACITY = 5_000L;
    public static final long IMPROVEMENT_CHAMBER_CAPACITY = 10_000L;
    public static final long ELECTRIC_GOLD_REFINERY_CAPACITY = 12_000L;
    public static final long POTION_MIXER_CAPACITY = 6_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private ElectricFurnaceLogic electricFurnace;
    private ImprovementChamberLogic improvementChamber;
    private ElectricGoldRefineryLogic electricGoldRefinery;
    private PotionMixerLogic potionMixer;

    public ElectricFurnaceLogic electricFurnace() {
        return electricFurnace;
    }

    public ImprovementChamberLogic improvementChamber() {
        return improvementChamber;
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

        EnergyNode electricFurnaceNode = EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_FURNACE_CAPACITY);
        api.energy().addNode(electricFurnaceNode);
        pack.electricFurnace = new ElectricFurnaceLogic(electricFurnaceNode);
        api.ticker().register(pack.electricFurnace);
        pack.behaviors.add(pack.electricFurnace);

        EnergyNode improvementChamberNode = EnergyNode.create(EnergyNodeType.CONSUMER, IMPROVEMENT_CHAMBER_CAPACITY);
        api.energy().addNode(improvementChamberNode);
        pack.improvementChamber = new ImprovementChamberLogic(improvementChamberNode);
        api.ticker().register(pack.improvementChamber);
        pack.behaviors.add(pack.improvementChamber);

        EnergyNode goldRefineryNode = EnergyNode.create(EnergyNodeType.CONSUMER, ELECTRIC_GOLD_REFINERY_CAPACITY);
        api.energy().addNode(goldRefineryNode);
        pack.electricGoldRefinery = new ElectricGoldRefineryLogic(goldRefineryNode);
        api.ticker().register(pack.electricGoldRefinery);
        pack.behaviors.add(pack.electricGoldRefinery);

        EnergyNode potionMixerNode = EnergyNode.create(EnergyNodeType.CONSUMER, POTION_MIXER_CAPACITY);
        api.energy().addNode(potionMixerNode);
        pack.potionMixer = new PotionMixerLogic(potionMixerNode);
        api.ticker().register(pack.potionMixer);
        pack.behaviors.add(pack.potionMixer);

        return pack;
    }
}
