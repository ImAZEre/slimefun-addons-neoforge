package io.github.imazere.advancedtech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.guide.AdvancedTechGuide;
import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.Materials;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.advancedtech.listeners.AdvancedTechListeners;
import io.github.imazere.advancedtech.machines.AdvancedSolarGenLogic;
import io.github.imazere.advancedtech.machines.CommandHubLogic;
import io.github.imazere.advancedtech.machines.ElectricConsumerLogic;
import io.github.imazere.advancedtech.machines.GeneratorLogic;
import io.github.imazere.advancedtech.machines.MachineBehaviors;
import io.github.imazere.advancedtech.tools.HandheldDiggerLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class AdvancedTechContentTest {
    @BeforeEach
    void resetCounters() {
        AdvancedTechListeners.DIG_ACTIVATIONS.set(0);
        AdvancedTechListeners.FIRE_CAKE_USES.set(0);
    }

    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge itemBridge = bridge();
        MachineBehaviors behaviors = AdvancedTechContent.register(api, itemBridge);

        assertTrue(api.items().contains(UpstreamBaseItems.ADVANCED_SOLAR_GEN));
        assertTrue(api.items().contains(UpstreamBaseItems.COMMAND_HUB));
        assertTrue(api.items().contains(UpstreamBaseItems.COMMAND_HUB_ENGINE));
        assertTrue(api.items().contains(UpstreamBaseItems.FIRE_CAKE));
        assertTrue(api.items().contains(UpstreamBaseItems.HANDHELD_DIGGER_1));
        assertTrue(api.items().contains(Materials.ADVANCED_CIRCUIT));
        assertTrue(api.items().contains(Machines.ADVANCED_ASSEMBLER));

        // 4 demo materials + 3 demo machines + 9 upstream = 16 Bound*
        assertEquals(16, itemBridge.size());
        assertTrue(api.recipes().size() >= 16);
        assertEquals(2, behaviors.consumerCount());
        assertEquals(1, behaviors.generatorCount());
        assertEquals(1, behaviors.hubCount());
        assertEquals(1, behaviors.solarCount());

        assertTrue(api.machineDefinitions().isRegistered(UpstreamBaseItems.COMMAND_HUB));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamBaseItems.COMMAND_HUB_ENGINE));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamBaseItems.ADVANCED_SOLAR_GEN));
        assertTrue(api.menus().hasPreset(UpstreamBaseItems.COMMAND_HUB));
        assertTrue(api.guide().researches().get(AdvancedTechGuide.RESEARCH_DIGGERS).isPresent());
        assertTrue(api.guide().researches().get(AdvancedTechGuide.RESEARCH_RESOURCES).isPresent());
        assertTrue(api.guide().researches().get(AdvancedTechGuide.RESEARCH_GENS).isPresent());
        assertTrue(api.listeners().breakListenerCount() >= 3);
        assertTrue(api.listeners().blockInteractListenerCount() >= 3);
    }

    @Test
    void diggerOffsetsMatchUpstreamAreas() {
        assertEquals(63, HandheldDiggerLogic.offsets(UpstreamBaseItems.HANDHELD_DIGGER_1).size());
        assertEquals(124, HandheldDiggerLogic.offsets(UpstreamBaseItems.HANDHELD_DIGGER_2).size());
        assertEquals(342, HandheldDiggerLogic.offsets(UpstreamBaseItems.HANDHELD_DIGGER_3).size());
    }

    @Test
    void diggerToolBreakListenerFires() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(api, bridge());
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        BlockBreakContext ctx =
                new BlockBreakContext(
                        player,
                        "tester",
                        0,
                        64,
                        0,
                        "minecraft:stone",
                        null,
                        UpstreamBaseItems.HANDHELD_DIGGER_2);
        assertFalse(api.listeners().dispatchBlockBreak(ctx));
        assertEquals(1, AdvancedTechListeners.DIG_ACTIVATIONS.get());
    }

    @Test
    void fireCakeInteractIncrementsCounter() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(api, bridge());
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertTrue(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        UpstreamBaseItems.FIRE_CAKE,
                                        player,
                                        "tester",
                                        0,
                                        64,
                                        0,
                                        true,
                                        null)));
        assertEquals(1, AdvancedTechListeners.FIRE_CAKE_USES.get());
    }

    @Test
    void commandHubDetectsAdjacentEngineAndSolar() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = AdvancedTechContent.register(api, bridge());

        MachineLocation hubLoc = MachineLocation.of("overworld", 0, 64, 0);
        MachineLocation engineLoc = MachineLocation.of("overworld", 1, 64, 0);
        MachineLocation solarLoc = MachineLocation.of("overworld", 0, 64, 1);

        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("overworld")
                        .setCell(
                                0,
                                64,
                                1,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));

        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.COMMAND_HUB_ENGINE).orElseThrow(),
                        engineLoc);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.COMMAND_HUB).orElseThrow(),
                        hubLoc);
        api.menus().create(hubLoc, UpstreamBaseItems.COMMAND_HUB);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.ADVANCED_SOLAR_GEN).orElseThrow(),
                        solarLoc,
                        null,
                        0L,
                        env);

        CommandHubLogic hub =
                (CommandHubLogic) api.worldMachines().get(hubLoc).orElseThrow().logic().orElseThrow();
        hub.tick();
        assertTrue(hub.engineConnected());
        assertTrue(hub.solarConnected());
        assertEquals(CommandHubLogic.HOLOGRAM_READY, hub.hologramText());

        var menu = api.menus().get(hubLoc).orElseThrow();
        assertEquals(UpstreamBaseItems.COMMAND_HUB_ENGINE, menu.get(0).slimefunId().orElseThrow());
        assertEquals(UpstreamBaseItems.ADVANCED_SOLAR_GEN, menu.get(1).slimefunId().orElseThrow());
        assertEquals("minecraft:black_stained_glass_pane", menu.get(8).vanillaItemId().orElseThrow());

        AdvancedSolarGenLogic solar =
                (AdvancedSolarGenLogic)
                        api.worldMachines().get(solarLoc).orElseThrow().logic().orElseThrow();
        solar.tick();
        assertTrue(solar.hubConnected());
        assertTrue(solar.generated() > 0 || solar.energy().stored() > 0);
        assertEquals(AdvancedSolarGenLogic.DAY_ENERGY, solar.energy().stored());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertFalse(
                api.listeners()
                        .dispatchBlockInteract(
                                new BlockInteractContext(
                                        UpstreamBaseItems.COMMAND_HUB,
                                        player,
                                        "tester",
                                        0,
                                        64,
                                        0,
                                        true,
                                        null)));

        assertTrue(behaviors.hub("command_hub") != null);
    }

    @Test
    void solarWithoutHubProducesNothing() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(api, bridge());
        MachineLocation solarLoc = MachineLocation.of("overworld", 5, 64, 5);
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("overworld")
                        .setCell(
                                5,
                                64,
                                5,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.ADVANCED_SOLAR_GEN).orElseThrow(),
                        solarLoc,
                        null,
                        0L,
                        env);
        AdvancedSolarGenLogic solar =
                (AdvancedSolarGenLogic)
                        api.worldMachines().get(solarLoc).orElseThrow().logic().orElseThrow();
        long before = solar.energy().stored();
        assertEquals(0, solar.tick());
        assertFalse(solar.hubConnected());
        assertEquals(before, solar.energy().stored());
    }

    @Test
    void solarInNetherProducesNothingEvenWithHub() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(api, bridge());

        MachineLocation hubLoc = MachineLocation.of("minecraft:the_nether", 0, 64, 0);
        MachineLocation solarLoc = MachineLocation.of("minecraft:the_nether", 1, 64, 0);
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("minecraft:the_nether")
                        .setCell(
                                1,
                                64,
                                0,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));

        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.COMMAND_HUB).orElseThrow(),
                        hubLoc);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.ADVANCED_SOLAR_GEN).orElseThrow(),
                        solarLoc,
                        null,
                        0L,
                        env);

        AdvancedSolarGenLogic solar =
                (AdvancedSolarGenLogic)
                        api.worldMachines().get(solarLoc).orElseThrow().logic().orElseThrow();
        assertEquals(0, solar.tick());
        assertTrue(solar.hubConnected());
        assertEquals(0, solar.energy().stored());
    }

    @Test
    void solarDuskBandUsesNightRate() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(api, bridge());

        MachineLocation hubLoc = MachineLocation.of("overworld", 20, 64, 20);
        MachineLocation solarLoc = MachineLocation.of("overworld", 21, 64, 20);
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("overworld")
                        .dayTime(13_000L)
                        .setCell(
                                21,
                                64,
                                20,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));

        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.COMMAND_HUB).orElseThrow(),
                        hubLoc);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.ADVANCED_SOLAR_GEN).orElseThrow(),
                        solarLoc,
                        null,
                        0L,
                        env);

        AdvancedSolarGenLogic solar =
                (AdvancedSolarGenLogic)
                        api.worldMachines().get(solarLoc).orElseThrow().logic().orElseThrow();
        assertEquals(1, solar.tick());
        assertEquals(AdvancedSolarGenLogic.NIGHT_ENERGY, solar.energy().stored());
        assertFalse(AdvancedSolarGenLogic.isDaytimeTick(13_000L));
        assertTrue(AdvancedSolarGenLogic.isDaytimeTick(10_000L));
    }

    @Test
    void solarUsesNightRateWhileRaining() {
        SlimefunApi api = SlimefunApi.createDefault();
        AdvancedTechContent.register(api, bridge());

        MachineLocation hubLoc = MachineLocation.of("overworld", 10, 64, 10);
        MachineLocation solarLoc = MachineLocation.of("overworld", 11, 64, 10);
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("overworld")
                        .raining(true)
                        .setCell(
                                11,
                                64,
                                10,
                                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));

        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.COMMAND_HUB).orElseThrow(),
                        hubLoc);
        api.worldMachines()
                .place(
                        api.machineDefinitions().get(UpstreamBaseItems.ADVANCED_SOLAR_GEN).orElseThrow(),
                        solarLoc,
                        null,
                        0L,
                        env);

        AdvancedSolarGenLogic solar =
                (AdvancedSolarGenLogic)
                        api.worldMachines().get(solarLoc).orElseThrow().logic().orElseThrow();
        assertEquals(1, solar.tick());
        assertEquals(AdvancedSolarGenLogic.NIGHT_ENERGY, solar.energy().stored());
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = AdvancedTechContent.register(api, bridge());

        ElectricConsumerLogic logic = behaviors.consumer("advanced_assembler");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = AdvancedTechContent.register(api, bridge());

        GeneratorLogic gen = behaviors.generator("quantum_generator");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                AdvancedTech.MOD_ID,
                DeferredRegister.createItems(AdvancedTech.MOD_ID),
                DeferredRegister.createBlocks(AdvancedTech.MOD_ID));
    }
}
