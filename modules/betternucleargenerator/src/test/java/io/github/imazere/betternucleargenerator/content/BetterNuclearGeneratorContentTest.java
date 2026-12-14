package io.github.imazere.betternucleargenerator.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.betternucleargenerator.guide.BetterNuclearGeneratorGuide;
import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.Materials;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.betternucleargenerator.listeners.BetterNuclearGeneratorListeners;
import io.github.imazere.betternucleargenerator.machines.HeatSensorLogic;
import io.github.imazere.betternucleargenerator.machines.ElectricConsumerLogic;
import io.github.imazere.betternucleargenerator.machines.GeneratorLogic;
import io.github.imazere.betternucleargenerator.machines.MachineBehaviors;
import io.github.imazere.betternucleargenerator.machines.ReactorCargoLogic;
import io.github.imazere.betternucleargenerator.machines.ReactorCoreLogic;
import io.github.imazere.betternucleargenerator.machines.ReactorStopLogic;
import io.github.imazere.betternucleargenerator.machines.SuperFreezerLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class BetterNuclearGeneratorContentTest {
    @BeforeEach
    void resetCounters() {
        ReactorCoreLogic.EXPLOSIONS.set(0);
        ReactorCoreLogic.LEAKS.set(0);
        ReactorStopLogic.STOPS.set(0);
        BetterNuclearGeneratorListeners.CORE_OPENS.set(0);
        BetterNuclearGeneratorListeners.HOLOGRAM_REQUESTS.set(0);
    }

    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge itemBridge = bridge();
        MachineBehaviors behaviors = BetterNuclearGeneratorContent.register(api, itemBridge);

        for (var id : UpstreamReactor.ALL) {
            assertTrue(api.items().contains(id), "missing " + id);
        }
        assertTrue(api.items().contains(Materials.URANIUM_PELLET));
        assertTrue(api.items().contains(Machines.NUCLEAR_REACTOR));

        // 5 demo materials + 3 demo machines + 13 upstream = 21 Bound*
        assertEquals(21, itemBridge.size());
        assertTrue(api.recipes().size() >= 21);

        assertEquals(2, behaviors.consumerCount());
        assertEquals(1, behaviors.generatorCount());
        assertEquals(1, behaviors.freezerCount());
        assertEquals(1, behaviors.coreCount());
        assertEquals(1, behaviors.stopCount());
        assertEquals(2, behaviors.cargoCount());

        assertTrue(api.machineDefinitions().isRegistered(UpstreamReactor.REACTOR_CORE));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamReactor.SUPER_FREEZER));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamReactor.REACTOR_STOP));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamReactor.REACTOR_INPUT));
        assertTrue(api.menus().hasPreset(UpstreamReactor.REACTOR_CORE));
        assertTrue(api.menus().hasPreset(UpstreamReactor.SUPER_FREEZER));
        assertTrue(api.multiblocks().isRegistered(UpstreamReactor.REACTOR_CORE));
        assertTrue(api.multiblocks().isRegistered(Machines.NUCLEAR_REACTOR));
        assertTrue(api.guide().researches().get(BetterNuclearGeneratorGuide.RESEARCH_REACTOR).isPresent());
        assertTrue(api.guide().itemGroups().get(BetterNuclearGeneratorGuide.GROUP_UPSTREAM).isPresent());
        assertEquals(
                13,
                api.guide()
                        .itemGroups()
                        .get(BetterNuclearGeneratorGuide.GROUP_UPSTREAM)
                        .orElseThrow()
                        .items()
                        .size());

        assertTrue(api.geo().get("borium").isPresent());
        assertTrue(api.geo().get("graphite").isPresent());
        assertEquals(18, api.geo().get("borium").orElseThrow().defaultSupply(GeoResource.Dimension.OVERWORLD));
        assertEquals(15, api.geo().get("graphite").orElseThrow().defaultSupply(GeoResource.Dimension.OVERWORLD));
        assertEquals(3, api.geo().get("borium").orElseThrow().maxDeviation());
        assertEquals(2, api.geo().get("graphite").orElseThrow().maxDeviation());
    }

    @Test
    void reactorCoreBurnsFuelProducesPowerAndHeatedCoolant() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = BetterNuclearGeneratorContent.register(api, bridge());

        MachineLocation coreLoc = MachineLocation.of("overworld", 10, 64, 10);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_CORE).orElseThrow(),
                        coreLoc);
        api.menus().create(coreLoc, UpstreamReactor.REACTOR_CORE);

        ReactorCoreLogic core =
                (ReactorCoreLogic)
                        api.worldMachines().get(coreLoc).orElseThrow().logic().orElseThrow();
        assertEquals(4, core.addUranium(4));
        assertEquals(16, core.addCoolant(16));
        core.setUranPer(2);
        core.setCoolantPer(2);
        core.setBuildComplete(true);

        // First tick ignites (sets burnTicks=BURN_TIME); power is produced on subsequent ticks.
        assertEquals(1, core.tick());
        assertTrue(core.running());
        assertEquals(ReactorCoreLogic.BURN_TIME, core.burnTicks());
        assertEquals(2, core.uran()); // 4 - uranPer 2

        long before = core.energy().stored();
        assertEquals(1, core.tick());
        assertEquals(ReactorCoreLogic.BURN_TIME - 1, core.burnTicks());
        assertEquals(2L * ReactorCoreLogic.POWER_PER, core.energy().stored() - before);

        // Drive to a coolant-consumption tick (burnTicks % 8 == 0).
        while (core.burnTicks() % ReactorCoreLogic.COOLANT_TIME != 0 && core.running()) {
            core.tick();
        }
        int coolantBefore = core.coolant();
        core.tick();
        var menu = api.menus().get(coreLoc).orElseThrow();
        boolean hasHeated =
                java.util.stream.IntStream.range(0, menu.size())
                        .mapToObj(menu::get)
                        .anyMatch(
                                s ->
                                        s.slimefunId()
                                                .filter(UpstreamReactor.HEATED_COOLANT::equals)
                                                .isPresent());
        assertTrue(hasHeated || core.coolant() < coolantBefore);

        assertTrue(behaviors.core("reactor_core") != null);
    }

    @Test
    void heatSensorOutputsRedstoneWhenCoreIsHot() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());
        MachineLocation coreLoc = MachineLocation.of("overworld", 70, 64, 70);
        MachineLocation sensorLoc = MachineLocation.of("overworld", 71, 64, 70);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_CORE).orElseThrow(),
                        coreLoc);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.HEAT_SENSOR).orElseThrow(),
                        sensorLoc);
        ReactorCoreLogic core =
                (ReactorCoreLogic)
                        api.worldMachines().get(coreLoc).orElseThrow().logic().orElseThrow();
        HeatSensorLogic sensor =
                (HeatSensorLogic)
                        api.worldMachines().get(sensorLoc).orElseThrow().logic().orElseThrow();
        core.setBuildComplete(true);
        core.addUranium(8);
        core.setCoolantPer(1);
        core.setUranPer(8);
        core.tick();
        for (int i = 0; i < 25 && core.temperature() <= HeatSensorLogic.HEAT_THRESHOLD; i++) {
            core.tick();
        }
        assertTrue(core.temperature() > HeatSensorLogic.HEAT_THRESHOLD);
        sensor.tick();
        assertEquals(15, sensor.redstoneOutput());
    }

    @Test
    void reactorCoreLeaksWhenStructureBrokenWhileRunning() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());
        MachineLocation coreLoc = MachineLocation.of("overworld", 20, 64, 20);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_CORE).orElseThrow(),
                        coreLoc);
        ReactorCoreLogic core =
                (ReactorCoreLogic)
                        api.worldMachines().get(coreLoc).orElseThrow().logic().orElseThrow();
        core.addUranium(4);
        core.addCoolant(8);
        core.setBuildComplete(true);
        core.tick();
        assertTrue(core.running());
        core.setBuildComplete(false);
        core.tick();
        assertFalse(core.running());
        assertEquals(1, ReactorCoreLogic.LEAKS.get());
    }

    @Test
    void reactorCoreExplodesOnOverheat() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());
        MachineLocation coreLoc = MachineLocation.of("overworld", 30, 64, 30);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_CORE).orElseThrow(),
                        coreLoc);
        api.menus().create(coreLoc, UpstreamReactor.REACTOR_CORE);
        ReactorCoreLogic core =
                (ReactorCoreLogic)
                        api.worldMachines().get(coreLoc).orElseThrow().logic().orElseThrow();
        core.addUranium(8);
        core.setCoolantPer(1);
        core.setUranPer(8);
        core.setBuildComplete(true);
        // No coolant → heat climbs +200/t while running
        core.tick();
        assertTrue(core.running());
        for (int i = 0; i < 20 && !core.exploded(); i++) {
            core.tick();
        }
        assertTrue(core.exploded());
        assertEquals(1, ReactorCoreLogic.EXPLOSIONS.get());
    }

    @Test
    void reactorStopConsumesGraphiteWhenPowered() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());
        MachineLocation stopLoc = MachineLocation.of("overworld", 40, 64, 40);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_STOP).orElseThrow(),
                        stopLoc);
        api.menus().create(stopLoc, UpstreamReactor.REACTOR_STOP);
        ReactorStopLogic stop =
                (ReactorStopLogic)
                        api.worldMachines().get(stopLoc).orElseThrow().logic().orElseThrow();
        var menu = api.menus().get(stopLoc).orElseThrow();
        menu.set(12, LogicalItemStack.ofSlimefun(UpstreamReactor.GRAPHITE, 64));
        menu.set(14, LogicalItemStack.ofSlimefun(UpstreamReactor.GRAPHITE, 64));
        stop.setPowered(true);
        // uniqueTick gate: act on phase == 1
        stop.tick();
        stop.tick();
        assertEquals(ReactorStopLogic.STATUS_OFF, stop.status());
        assertTrue(stop.isStopping());
        assertTrue(menu.get(12).isEmpty());
        assertTrue(menu.get(14).isEmpty());
        assertEquals(1, ReactorStopLogic.STOPS.get());
    }

    @Test
    void superFreezerConvertsIceToCoolant() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("overworld", 50, 64, 50);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.SUPER_FREEZER).orElseThrow(),
                        loc);
        api.menus().create(loc, UpstreamReactor.SUPER_FREEZER);
        SuperFreezerLogic freezer =
                (SuperFreezerLogic) api.worldMachines().get(loc).orElseThrow().logic().orElseThrow();
        freezer.energy().insert(200L);
        var menu = api.menus().get(loc).orElseThrow();
        menu.set(19, LogicalItemStack.ofVanilla("minecraft:ice", 2));
        assertEquals(1, freezer.tick());
        assertEquals(1, freezer.conversions());
        assertEquals(1, menu.get(19).count());
        assertTrue(
                menu.get(24).slimefunId().filter(SuperFreezerLogic.COOLANT_CELL::equals).isPresent()
                        || menu.get(25)
                                .slimefunId()
                                .filter(SuperFreezerLogic.COOLANT_CELL::equals)
                                .isPresent());
        assertEquals(150L, freezer.energy().stored());
    }

    @Test
    void reactorCargoInputTransfersUraniumToCore() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());

        MachineLocation coreLoc = MachineLocation.of("overworld", 60, 64, 60);
        MachineLocation inLoc = MachineLocation.of("overworld", 61, 64, 60);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_CORE).orElseThrow(),
                        coreLoc);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamReactor.REACTOR_INPUT).orElseThrow(),
                        inLoc);
        api.menus().create(coreLoc, UpstreamReactor.REACTOR_CORE);
        api.menus().create(inLoc, UpstreamReactor.REACTOR_INPUT);

        ReactorCargoLogic cargo =
                (ReactorCargoLogic)
                        api.worldMachines().get(inLoc).orElseThrow().logic().orElseThrow();
        assertTrue(cargo.relink());
        var inMenu = api.menus().get(inLoc).orElseThrow();
        inMenu.set(10, LogicalItemStack.ofSlimefun(ReactorCoreLogic.URANIUM, 3));
        assertEquals(1, cargo.tick());
        assertTrue(cargo.transfers() >= 1);
        assertTrue(inMenu.get(10).isEmpty() || inMenu.get(10).count() < 3);
        var coreMenu = api.menus().get(coreLoc).orElseThrow();
        boolean hasUran =
                java.util.stream.IntStream.range(0, coreMenu.size())
                        .mapToObj(coreMenu::get)
                        .anyMatch(
                                s ->
                                        s.slimefunId()
                                                .filter(ReactorCoreLogic.URANIUM::equals)
                                                .isPresent());
        assertTrue(hasUran);
    }

    @Test
    void reactorCoreInteractIncrementsCounter() {
        SlimefunApi api = SlimefunApi.createDefault();
        BetterNuclearGeneratorContent.register(api, bridge());
        // Unlock research so interact is allowed
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        api.guide().progress().of(player).grant(BetterNuclearGeneratorGuide.RESEARCH_REACTOR);
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        UpstreamReactor.REACTOR_CORE,
                                        player,
                                        "tester",
                                        0,
                                        64,
                                        0,
                                        true,
                                        null)));
        assertEquals(1, BetterNuclearGeneratorListeners.CORE_OPENS.get());
        assertEquals(1, BetterNuclearGeneratorListeners.HOLOGRAM_REQUESTS.get());
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors =
                BetterNuclearGeneratorContent.register(api, bridge());

        ElectricConsumerLogic logic = behaviors.consumer("fuel_enricher");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors =
                BetterNuclearGeneratorContent.register(api, bridge());

        GeneratorLogic gen = behaviors.generator("nuclear_reactor");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                BetterNuclearGenerator.MOD_ID,
                DeferredRegister.createItems(BetterNuclearGenerator.MOD_ID),
                DeferredRegister.createBlocks(BetterNuclearGenerator.MOD_ID));
    }
}
