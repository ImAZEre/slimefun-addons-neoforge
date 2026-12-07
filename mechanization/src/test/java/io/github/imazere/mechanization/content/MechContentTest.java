package io.github.imazere.mechanization.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.mechanization.energy.EnergyCableProperties;
import io.github.imazere.mechanization.energy.MechCableAutoLink;
import io.github.imazere.mechanization.energy.MechEnergyWiring;
import io.github.imazere.mechanization.fluid.MechFluidWiring;
import io.github.imazere.mechanization.fluid.MechVialWiring;
import io.github.imazere.mechanization.gadgets.MechDrillLogic;
import io.github.imazere.mechanization.gadgets.MechEpacLogic;
import io.github.imazere.mechanization.gadgets.MechJetpackLogic;
import io.github.imazere.mechanization.guide.MechGuide;
import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.machines.ConsumerLogic;
import io.github.imazere.mechanization.machines.GeneratorLogic;
import io.github.imazere.mechanization.machines.MachineBehaviors;
import io.github.imazere.mechanization.machines.SteamGeneratorLogic;
import io.github.imazere.mechanization.menu.MechMenuSync;
import io.github.imazere.mechanization.nuclear.ReactorExplosionConfig;
import io.github.imazere.mechanization.nuclear.ReactorHeatLogic;
import io.github.imazere.mechanization.nuclear.ReactorHeatRingLogic;
import io.github.imazere.mechanization.recipes.MechRecipeBooks;
import io.github.imazere.mechanization.storage.MechStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class MechContentTest {
    @Test
    void registersFullCatalogAcrossAllFamilies() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge = bridge();
        MachineBehaviors behaviors = MechContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.STEEL_INGOT));
        assertTrue(api.items().contains(Materials.TIER3_MACHINE_FRAME));
        assertTrue(api.items().contains(Materials.URANIUM_ORE));
        assertTrue(api.items().contains(Machines.SOLAR_PANEL));
        assertTrue(api.items().contains(Machines.QUARRY));
        assertTrue(api.items().contains(Machines.CREATIVE_BATTERY));
        assertTrue(api.items().contains(Gadgets.EPAC));
        assertTrue(api.items().contains(Gadgets.TINKER_TABLE));
        assertTrue(api.items().contains(Nuclear.REACTOR_CORE));
        assertTrue(api.items().contains(Assembly.MSS_TERMINAL));

        int expected = MechContent.expectedItemCount();
        assertEquals(expected + api.catalog().size(), api.items().size());
        assertEquals(expected, bridge.size());
        assertTrue(api.recipes().size() >= expected);

        assertEquals(5, behaviors.generators().size());
        assertEquals(1, behaviors.steamGenerators().size());
        assertEquals(1, behaviors.reactors().size());
        assertEquals(4, behaviors.batteries().size());
        assertNotNull(behaviors.chargingStation());
        assertNotNull(behaviors.energyRelay());
        assertNotNull(behaviors.energyDistributor());
        assertTrue(behaviors.consumers().size() >= 23);
        assertEquals(5, behaviors.processors().size());
        assertEquals(behaviors.behaviors().size(), api.ticker().size());
        assertTrue(api.menus().hasPreset(Machines.ARC_FURNACE));
        assertTrue(api.menus().hasPreset(Machines.CASTING_BASIN));
        // Demo cable graph nodes (6) sit beside per-machine behavior nodes; distributor has no node.
        assertEquals(
                behaviors.behaviors().size() + 5, api.energy().nodeCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.SOLAR_PANEL));
        assertTrue(api.machineDefinitions().isRegistered(Machines.QUARRY));
        assertTrue(api.machineDefinitions().isRegistered(Nuclear.REACTOR_CORE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.WOODEN_FLUID_TANK));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FLUID_PIPE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FLUID_ACCUMULATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.LIGHTNING_GENERATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.COPPER_CABLE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.CONDUCTIVE_CABLE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.SUPER_CONDUCTIVE_CABLE));
        assertTrue(api.machineDefinitions().isRegistered(Assembly.ITEM_PIPE));
        assertTrue(api.machineDefinitions().get(Machines.WOODEN_FLUID_TANK).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Machines.FLUID_ACCUMULATOR).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Nuclear.HEAT_EXCHANGER).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Nuclear.STEAM_CONDENSER).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Nuclear.REACTOR_CORE).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Machines.LIGHTNING_GENERATOR).orElseThrow().hasLogic());
        assertTrue(api.machineDefinitions().get(Assembly.MSS_TERMINAL).orElseThrow().hasStorage());
        assertTrue(api.machineDefinitions().get(Assembly.MSS_DRIVE_BAY).orElseThrow().hasStorage());
        assertTrue(api.menus().hasPreset(Machines.ELECTRIC_FURNACE));
        assertTrue(api.menus().hasPreset(Assembly.MSS_TERMINAL));
        assertTrue(api.multiblocks().isRegistered(Nuclear.REACTOR_CORE));
        assertTrue(api.guide().itemGroups().get(MechGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(MechGuide.RESEARCH_NUCLEAR).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertEquals(6, api.worldgen().oreCount());
    }

    @Test
    void generatorsProduceEnergyAcrossTicks() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = MechContent.register(api, bridge());

        GeneratorLogic solar = behaviors.generator("solar_panel");
        ReactorHeatLogic reactor = behaviors.reactor("reactor_core");
        assertNotNull(solar);
        assertNotNull(reactor);

        reactor.fillCoolant(FluidStack.water(2_000));
        final int ticks = 5;
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        // Distributor drains generators into the cable graph each tick — assert generated totals.
        assertEquals(solar.energyPerTick() * ticks, solar.generated());
        assertTrue(behaviors.energyDistributor().deliveredTotal() > 0);
        assertTrue(reactor.heat() >= 0);
        assertTrue(reactor.steamProducedMb() > 0 || reactor.coolant().storedMb() < 2_000);
    }

    @Test
    void consumerMachinesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = MechContent.register(api, bridge());

        ConsumerLogic quarry = behaviors.consumer("quarry");
        assertNotNull(quarry);
        assertEquals(0, quarry.cycles());

        long needed = quarry.energyPerTick() * quarry.ticksPerCycle();
        quarry.energy().insert(needed);
        for (int i = 0; i < quarry.ticksPerCycle(); i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, quarry.cycles());
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.GRINDER));
        assertEquals(1, api.menus().liveMenuCount());

        ItemUseContext use = ItemUseContext.inAir(
                Gadgets.DRILL,
                UUID.fromString("00000000-0000-0000-0000-000000000042"),
                "tester",
                true);
        assertTrue(api.listeners().dispatchItemUse(use));

        // 5 tank/pipe demo + heat exchanger + steam condenser + reactor coolant/steam + steam generator
        assertEquals(10, api.fluids().tankCount());
        assertEquals(1, api.storage().size());
        assertEquals(6, api.worldgen().oreCount());
    }

    @Test
    void fluidNetworkPushesWaterThroughPipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechFluidWiring wiring = MechFluidWiring.register(api);
        // 4 tank/pipe edges + heat-exchanger↔steam-condenser
        assertEquals(5, api.fluids().edgeCount());
        assertEquals(
                io.github.imazere.slimefun.api.fluid.FluidPipeProperties.PIPE,
                api.fluids().edgeProperties(wiring.wooden().id(), wiring.pipe().id()).orElseThrow());
        assertEquals(
                io.github.imazere.slimefun.api.fluid.FluidPipeProperties.PRESSURIZED,
                api.fluids()
                        .edgeProperties(wiring.pipeX2().id(), wiring.pressurized().id())
                        .orElseThrow());
        assertTrue(wiring.pushWater(500) > 0);
        assertTrue(wiring.lastTransfer().hops() >= 2);
        assertTrue(wiring.pressurized().storedMb() > 0 || wiring.hardened().storedMb() > 0);

        var portable = io.github.imazere.slimefun.api.fluid.PortableFluidContents.create(1_000);
        portable.insert(io.github.imazere.slimefun.api.fluid.FluidStack.water(400));
        assertTrue(wiring.drainPortableIntoWooden(portable, 400) > 0);

        wiring.heatExchanger().insert(FluidStack.water(500));
        assertTrue(wiring.exchangeSteam(200) > 0);
        assertTrue(wiring.steamCondenser().storedMb() > 0);
        assertEquals(ReactorHeatLogic.STEAM_FLUID_ID, wiring.steamCondenser().content().fluidId());
        assertTrue(wiring.condenseSteam(100) > 0);
    }

    @Test
    void adjacentFluidMachinesAutoLinkWithTypedEdges() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.register(api, bridge());

        var woodenDef = api.machineDefinitions().get(Machines.WOODEN_FLUID_TANK).orElseThrow();
        var pipeDef = api.machineDefinitions().get(Machines.FLUID_PIPE).orElseThrow();
        var pressDef = api.machineDefinitions().get(Machines.PRESSURIZED_FLUID_TANK).orElseThrow();

        MachineLocation woodenLoc = MachineLocation.of("overworld", 0, 64, 0);
        MachineLocation pipeLoc = MachineLocation.of("overworld", 1, 64, 0);
        MachineLocation pressLoc = MachineLocation.of("overworld", 2, 64, 0);

        var wooden = api.worldMachines().place(woodenDef, woodenLoc);
        var pipe = api.worldMachines().place(pipeDef, pipeLoc);
        var press = api.worldMachines().place(pressDef, pressLoc);

        int linked = io.github.imazere.mechanization.fluid.MechPipeAutoLink.linkAll(api.worldMachines());
        assertTrue(linked >= 2);
        assertTrue(
                api.fluids()
                        .areReachable(
                                wooden.fluidTankId().orElseThrow(), press.fluidTankId().orElseThrow()));
        assertEquals(
                io.github.imazere.slimefun.api.fluid.FluidPipeProperties.PIPE,
                api.fluids()
                        .edgeProperties(
                                wooden.fluidTankId().orElseThrow(), pipe.fluidTankId().orElseThrow())
                        .orElseThrow());
        assertEquals(
                io.github.imazere.slimefun.api.fluid.FluidPipeProperties.PRESSURIZED,
                api.fluids()
                        .edgeProperties(
                                pipe.fluidTankId().orElseThrow(), press.fluidTankId().orElseThrow())
                        .orElseThrow());

        wooden.fluidTank().orElseThrow().insert(io.github.imazere.slimefun.api.fluid.FluidStack.water(800));
        var transfer =
                api.fluids()
                        .transferAlongPath(
                                wooden.fluidTankId().orElseThrow(),
                                press.fluidTankId().orElseThrow(),
                                500);
        assertTrue(transfer.deliveredMb() > 0);
        assertTrue(press.fluidTank().orElseThrow().storedMb() > 0);

        // Interact path also triggers auto-link (idempotent).
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertTrue(
                !api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.FLUID_PIPE, player, "tester", 1, 64, 0, true, null)));
    }

    @Test
    void fluidInteractAutoLinkFindsLiveMinecraftOverworldKeys() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.register(api, bridge());

        var woodenDef = api.machineDefinitions().get(Machines.WOODEN_FLUID_TANK).orElseThrow();
        var pipeDef = api.machineDefinitions().get(Machines.FLUID_PIPE).orElseThrow();

        // Live BEs key as minecraft:overworld — interact must fan out dimension candidates.
        MachineLocation woodenLoc = MachineLocation.of("minecraft:overworld", 10, 64, 10);
        MachineLocation pipeLoc = MachineLocation.of("minecraft:overworld", 11, 64, 10);
        var wooden = api.worldMachines().place(woodenDef, woodenLoc);
        var pipe = api.worldMachines().place(pipeDef, pipeLoc);

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertTrue(
                !api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.FLUID_PIPE, player, "tester", 11, 64, 10, true, null)));

        assertEquals(
                io.github.imazere.slimefun.api.fluid.FluidPipeProperties.PIPE,
                api.fluids()
                        .edgeProperties(
                                wooden.fluidTankId().orElseThrow(), pipe.fluidTankId().orElseThrow())
                        .orElseThrow());
    }

    @Test
    void energyCablesTransferWithDatapackRatesAndLoss() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechEnergyWiring wiring = MechEnergyWiring.register(api);

        assertEquals(5, wiring.edgeCount());
        assertEquals(
                EnergyCableProperties.COPPER,
                wiring.edgeProperties(wiring.generator().id(), wiring.copper().id()).orElseThrow());
        assertEquals(
                EnergyCableProperties.SUPER,
                wiring.edgeProperties(wiring.battery().id(), wiring.superCable().id()).orElseThrow());

        var result = wiring.pushEnergy(200);
        assertTrue(result.moved());
        assertTrue(result.hops() >= 2);
        assertTrue(result.delivered() > 0);
        assertTrue(result.delivered() <= result.extracted());
        // Copper 256 throughput caps a 200 request; resistance may eat a few units.
        assertTrue(result.delivered() <= MechEnergyWiring.COPPER_RATE);
        assertTrue(wiring.consumer().stored() > 0);
    }

    @Test
    void adjacentEnergyCablesAutoLinkWithTypedEdges() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.MechRuntime runtime = MechContent.registerAll(api, bridge());

        // BIO_GENERATOR (not solar) — place without WorldEnvironmentView.
        var genDef = api.machineDefinitions().get(Machines.BIO_GENERATOR).orElseThrow();
        var copperDef = api.machineDefinitions().get(Machines.COPPER_CABLE).orElseThrow();
        var batteryDef = api.machineDefinitions().get(Machines.TIER1_BATTERY).orElseThrow();

        MachineLocation genLoc = MachineLocation.of("overworld", 0, 70, 0);
        MachineLocation copperLoc = MachineLocation.of("overworld", 1, 70, 0);
        MachineLocation batteryLoc = MachineLocation.of("overworld", 2, 70, 0);

        var gen = api.worldMachines().place(genDef, genLoc);
        var copper = api.worldMachines().place(copperDef, copperLoc);
        var battery = api.worldMachines().place(batteryDef, batteryLoc);

        int linked = MechCableAutoLink.linkAll(api.worldMachines(), runtime.energy());
        assertTrue(linked >= 2);
        assertTrue(
                runtime.energy()
                        .areReachable(
                                gen.energyId().orElseThrow(), battery.energyId().orElseThrow()));
        assertEquals(
                EnergyCableProperties.COPPER,
                runtime.energy()
                        .edgeProperties(gen.energyId().orElseThrow(), copper.energyId().orElseThrow())
                        .orElseThrow());

        gen.energy().orElseThrow().insert(100);
        var transfer =
                runtime.energy()
                        .transferAlongPath(
                                gen.energyId().orElseThrow(),
                                battery.energyId().orElseThrow(),
                                80);
        assertTrue(transfer.delivered() > 0);
        assertTrue(battery.energy().orElseThrow().stored() > 0);

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        Machines.COPPER_CABLE, player, "tester", 1, 70, 0, true, null)));
    }

    @Test
    void mssTerminalRoutesItemsThroughPipesWithFilter() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.MechRuntime runtime = MechContent.registerAll(api, bridge());
        MechStorageWiring storage = runtime.storage();

        var bayDef = api.machineDefinitions().get(Assembly.MSS_DRIVE_BAY).orElseThrow();
        var pipeDef = api.machineDefinitions().get(Assembly.ITEM_PIPE).orElseThrow();
        var terminalDef = api.machineDefinitions().get(Assembly.MSS_TERMINAL).orElseThrow();

        MachineLocation bayLoc = MachineLocation.of("overworld", 0, 60, 0);
        MachineLocation pipeLoc = MachineLocation.of("overworld", 1, 60, 0);
        MachineLocation terminalLoc = MachineLocation.of("overworld", 2, 60, 0);

        // Drive bay + terminal share one MSS pool (datapack drive-bay ↔ terminal).
        var shared =
                io.github.imazere.slimefun.api.machine.PlacementExtras.EMPTY.withStorage(
                        storage.network().id());
        var bay =
                api.worldMachines()
                        .place(bayDef, bayLoc, null, 0L, null, shared);
        api.worldMachines().place(pipeDef, pipeLoc);
        var terminal =
                api.worldMachines()
                        .place(terminalDef, terminalLoc, null, 0L, null, shared);

        storage.pipes().linkAll(api.worldMachines());
        assertTrue(storage.pipes().areReachable(bayLoc, terminalLoc));
        assertTrue(storage.pipes().findStorage(api.worldMachines(), pipeLoc).isPresent());
        assertEquals(storage.network().id(), bay.storageId().orElseThrow());
        assertEquals(storage.network().id(), terminal.storageId().orElseThrow());

        storage.mountDrive();
        assertEquals(
                MechStorageWiring.MSS_CAPACITY + MechStorageWiring.DRIVE_CAPACITY,
                storage.effectiveCapacity());

        LogicalItemStack steel = LogicalItemStack.ofSlimefun(Materials.STEEL_INGOT, 16);
        storage.allowFilter(Materials.STEEL_INGOT);
        assertEquals(0, storage.insert(LogicalItemStack.ofSlimefun(Materials.TIN_INGOT, 4)));
        assertEquals(16, storage.insertViaPipes(api.worldMachines(), pipeLoc, steel));

        LogicalItemStack extracted =
                storage.extractViaPipes(
                        api.worldMachines(),
                        terminalLoc,
                        LogicalItemStack.ofSlimefun(Materials.STEEL_INGOT, 1),
                        8);
        assertEquals(8, extracted.count());
        assertEquals(8, storage.network().stored());
    }

    @Test
    void reactorHeatProducesSteamAndCanTripWithoutCoolant() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = MechContent.register(api, bridge());
        ReactorHeatLogic reactor = behaviors.reactor("reactor_core");
        assertNotNull(reactor);

        reactor.setControlRodsInserted(false);
        reactor.setFuelRod(Nuclear.PLUTONIUM_FUEL_ROD);
        // No coolant — heat climbs toward trip.
        for (int i = 0; i < 30; i++) {
            api.ticker().runTick();
        }
        assertTrue(reactor.heat() >= ReactorHeatLogic.RADIATION_HEAT_THRESHOLD);
        assertTrue(reactor.radiation() > 0);

        reactor.fillCoolant(FluidStack.water(5_000));
        long beforeSteam = reactor.steamProducedMb();
        for (int i = 0; i < 10; i++) {
            api.ticker().runTick();
        }
        assertTrue(reactor.steamProducedMb() > beforeSteam);

        // Burn through fuel lifetime.
        reactor.setFuelRod(Nuclear.URANIUM_FUEL_ROD);
        reactor.setControlRodsInserted(true);
        reactor.fillCoolant(FluidStack.water(8_000));
        for (int i = 0; i < ReactorHeatLogic.FUEL_LIFETIME_TICKS + 5; i++) {
            api.ticker().runTick();
        }
        assertEquals(Nuclear.SPENT_FUEL_ROD, reactor.fuelRod());
        assertEquals(0, reactor.fuelRemaining());
    }

    @Test
    void teleporterInteractPersistsWarps() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.register(api, bridge());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        BlockInteractContext first =
                new BlockInteractContext(Machines.TELEPORTER, player, "tester", 8, 70, 8, true, null);
        assertTrue(api.listeners().dispatchBlockInteract(first));
        assertEquals(
                "overworld@8,70,8",
                api.namedStorage().loadWarp("mechanization:" + player).orElseThrow());
        assertTrue(api.namedStorage().loadWarp("mechanization:pad:overworld@8,70,8").isPresent());

        BlockInteractContext second =
                new BlockInteractContext(Machines.TELEPORTER, player, "tester", 20, 80, 20, true, null);
        assertTrue(api.listeners().dispatchBlockInteract(second));
        assertEquals(
                "overworld@8,70,8",
                api.namedStorage().loadWarp("mechanization:" + player).orElseThrow());
    }

    @Test
    void recipeBooksAndProcessorsCraftGrinderAndArc() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.MechRuntime runtime = MechContent.registerAll(api, bridge());

        assertTrue(runtime.recipeBooks().recipeCount() >= 20);
        assertTrue(api.recipes().byType(MechRecipeBooks.GRINDER).size() >= 6);

        var grinder = runtime.behaviors().processor("grinder");
        assertNotNull(grinder);
        assertTrue(grinder.offer(Materials.TIN_ORE));
        grinder.energy().insert(grinder.energyPerTick() * 20L);
        for (int i = 0; i < 20; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, grinder.crafts());
        assertEquals(Materials.TIN_RAW, grinder.lastOutput().orElseThrow());

        var arc = runtime.behaviors().processor("arc_furnace");
        assertNotNull(arc);
        assertTrue(arc.offer(Materials.TIN_RAW));
        arc.energy().insert(arc.energyPerTick() * 20L);
        for (int i = 0; i < 20; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, arc.crafts());
        assertEquals(Materials.TIN_INGOT, arc.lastOutput().orElseThrow());
    }

    @Test
    void moltenVialsCapAtOneThousandMbAndDrainIntoTanks() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.MechRuntime runtime = MechContent.registerAll(api, bridge());

        assertTrue(runtime.vials().vialCount() >= 20);
        var vial = runtime.vials().get(Materials.VIAL_OF_MOLTEN_IRON).orElseThrow();
        assertEquals(MechVialWiring.VIAL_CAPACITY_MB, vial.capacityMb());
        assertEquals(MechVialWiring.VIAL_CAPACITY_MB, vial.storedMb());

        FluidTank tank = api.fluids().addTank(FluidTank.create(8_000L, "mechanization:molten_iron"));
        assertEquals(1_000L, runtime.vials().drainInto(Materials.VIAL_OF_MOLTEN_IRON, tank, 1_000L));
        assertEquals(1_000L, tank.storedMb());
        assertEquals(0L, vial.storedMb());
    }

    @Test
    void jetpackDrillAndEpacDrainCharge() {
        assertTrue(MechJetpackLogic.tryThrust(MechJetpackLogic.fullCharge()).isPresent());
        assertEquals(0f, MechDrillLogic.tryBreak(new ItemCharge(MechDrillLogic.CAPACITY, 0.1f)));
        assertTrue(MechDrillLogic.tryBreak(MechDrillLogic.fullCharge()) > 0f);
        assertEquals(4, MechDrillLogic.tryAreaMine(MechDrillLogic.fullCharge()));
        assertTrue(MechEpacLogic.tryShoot(MechEpacLogic.fullCharge()).isPresent());
        assertTrue(MechEpacLogic.tryShoot(new ItemCharge(MechEpacLogic.CAPACITY, 1f)).isEmpty());
    }

    @Test
    void energyDistributorSteamChargingAndRelayTicks() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.MechRuntime runtime = MechContent.registerAll(api, bridge());
        MachineBehaviors behaviors = runtime.behaviors();

        var steam = behaviors.steamGenerator("steam_generator");
        assertNotNull(steam);
        assertEquals(0, steam.tick());
        steam.seedSteam(SteamGeneratorLogic.STEAM_PER_TICK_MB * 3);
        assertEquals(1, steam.tick());
        assertEquals(64L, steam.generated());
        assertEquals(SteamGeneratorLogic.STEAM_PER_TICK_MB, steam.steamConsumedMb());

        var distributor = behaviors.energyDistributor();
        assertNotNull(distributor);
        long before = runtime.energy().consumer().stored();
        // Bio generator already linked; force stored energy then distribute.
        behaviors.generator("bio_generator").energy().insert(128L);
        assertEquals(1, distributor.tick());
        assertTrue(distributor.deliveredTotal() > 0);
        assertTrue(runtime.energy().battery().stored() + runtime.energy().consumer().stored() > before);

        var relay = behaviors.energyRelay();
        assertNotNull(relay);
        relay.linkUpstream(behaviors.generator("bio_generator").energy().id());
        relay.linkDownstream(runtime.energy().consumer().id());
        behaviors.generator("bio_generator").energy().insert(200L);
        assertEquals(1, relay.tick());
        assertTrue(relay.relayed() > 0);

        MachineLocation chargeLoc = MachineLocation.of("mechanization", 0, 64, 0);
        var menu = api.menus().create(chargeLoc, Gadgets.CHARGING_STATION);
        menu.set(11, LogicalItemStack.ofSlimefun(Gadgets.JETPACK, 1).withCharge(0f));
        var station = behaviors.chargingStation();
        assertNotNull(station);
        station.energy().insert(station.energy().capacity());
        assertEquals(1, station.tick());
        assertEquals(1, station.chargedTicks());
        assertTrue(menu.get(11).itemCharge().orElse(0d) > 0d);
    }

    @Test
    void reactorHeatRingsNeutronsAndMeltdown() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = MechContent.register(api, bridge());
        ReactorHeatLogic reactor = behaviors.reactor("reactor_core");
        assertNotNull(reactor);

        reactor.setControlRodsInserted(false);
        reactor.setFuelRod(Nuclear.PLUTONIUM_FUEL_ROD);
        reactor.seedNeutronFlux(9);
        for (int i = 0; i < ReactorHeatLogic.FUEL_LIFETIME_TICKS + 5; i++) {
            api.ticker().runTick();
            if (reactor.meltedDown()) {
                break;
            }
        }
        assertTrue(reactor.heatRings().ring1Dumped() > 0);
        assertTrue(reactor.neutrons().neutronsEmitted() > 0);
        assertTrue(reactor.meltedDown() || reactor.heat() >= ReactorHeatRingLogic.RING2_THRESHOLD);

        reactor.explosion().setSmallExplosion(true);
        assertEquals(ReactorExplosionConfig.SMALL_EXPLOSION_RADIUS, reactor.explosion().explosionRadius());
        assertEquals(3, reactor.heatRings().activeRingCount(ReactorHeatRingLogic.RING3_THRESHOLD));
    }

    @Test
    void oreChunkScanAndMenuSync() {
        SlimefunApi api = SlimefunApi.createDefault();
        MechContent.MechRuntime runtime = MechContent.registerAll(api, bridge());

        int placed = runtime.oreScan().scanChunkDeterministic(2, 3);
        assertEquals(6, placed);
        assertEquals(6, runtime.oreScan().placementCount());
        assertEquals(-16, api.worldgen().getOre(Materials.TIN_ORE).orElseThrow().minY());
        assertEquals(32, api.worldgen().getOre(Materials.TIN_ORE).orElseThrow().maxY());
        assertEquals(-60, api.worldgen().getOre(Materials.TITANIUM_ORE).orElseThrow().minY());

        MachineLocation a = MachineLocation.of("overworld", 4, 64, 4);
        MachineLocation b = MachineLocation.of("overworld", 5, 64, 4);
        var menu = MechMenuSync.open(api.menus(), a, Machines.GRINDER);
        int inputSlot =
                MechMenuSync.insertInput(menu, LogicalItemStack.ofSlimefun(Materials.TIN_ORE, 4));
        assertTrue(inputSlot >= 0);
        menu.clear(inputSlot);
        menu.set(15, LogicalItemStack.ofSlimefun(Materials.TIN_RAW, 2));
        var mirror = MechMenuSync.open(api.menus(), b, Machines.GRINDER);
        assertTrue(MechMenuSync.syncSlots(menu, mirror) > 0);
        assertEquals(Materials.TIN_RAW, MechMenuSync.extractOutput(mirror).slimefunId().orElseThrow());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Mechanization.MOD_ID,
                DeferredRegister.createItems(Mechanization.MOD_ID),
                DeferredRegister.createBlocks(Mechanization.MOD_ID));
    }
}
