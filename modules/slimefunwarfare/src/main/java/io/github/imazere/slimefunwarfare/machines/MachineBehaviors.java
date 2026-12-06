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

    public BulletPressLogic bulletPress() {
        return bulletPress;
    }

    public ExplosiveSynthesizerLogic explosiveSynthesizer() {
        return explosiveSynthesizer;
    }

    public AirLiquefierLogic airLiquefier() {
        return airLiquefier;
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

        return pack;
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
