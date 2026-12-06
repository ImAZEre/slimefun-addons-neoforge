package io.github.imazere.mechanization.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.mechanization.guide.MechGuide;
import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.machines.ConsumerLogic;
import io.github.imazere.mechanization.machines.GeneratorLogic;
import io.github.imazere.mechanization.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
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

        assertEquals(7, behaviors.generators().size());
        assertEquals(4, behaviors.batteries().size());
        assertTrue(behaviors.consumers().size() >= 30);
        assertEquals(behaviors.behaviors().size(), api.ticker().size());
        assertEquals(behaviors.behaviors().size(), api.energy().nodeCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.SOLAR_PANEL));
        assertTrue(api.machineDefinitions().isRegistered(Machines.QUARRY));
        assertTrue(api.machineDefinitions().isRegistered(Nuclear.REACTOR_CORE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.WOODEN_FLUID_TANK));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FLUID_PIPE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FLUID_ACCUMULATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.LIGHTNING_GENERATOR));
        assertTrue(api.machineDefinitions().get(Machines.WOODEN_FLUID_TANK).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Machines.FLUID_ACCUMULATOR).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Nuclear.HEAT_EXCHANGER).orElseThrow().hasFluidTank());
        assertTrue(api.machineDefinitions().get(Nuclear.STEAM_CONDENSER).orElseThrow().hasFluidTank());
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
        GeneratorLogic reactor = behaviors.generator("reactor_core");
        assertNotNull(solar);
        assertNotNull(reactor);

        final int ticks = 5;
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(solar.energyPerTick() * ticks, solar.energy().stored());
        assertEquals(reactor.energyPerTick() * ticks, reactor.energy().stored());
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

        assertEquals(5, api.fluids().tankCount());
        assertEquals(1, api.storage().size());
        assertEquals(6, api.worldgen().oreCount());
    }

    @Test
    void fluidNetworkPushesWaterThroughPipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        io.github.imazere.mechanization.fluid.MechFluidWiring wiring =
                io.github.imazere.mechanization.fluid.MechFluidWiring.register(api);
        assertEquals(4, api.fluids().edgeCount());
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

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Mechanization.MOD_ID,
                DeferredRegister.createItems(Mechanization.MOD_ID),
                DeferredRegister.createBlocks(Mechanization.MOD_ID));
    }
}
