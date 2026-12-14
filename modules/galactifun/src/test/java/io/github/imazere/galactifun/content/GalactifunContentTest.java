package io.github.imazere.galactifun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.guide.GalGuide;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.items.UpstreamGalactifun;
import io.github.imazere.galactifun.machines.GalRecipeMachineLogic;
import io.github.imazere.galactifun.machines.GalFusionReactorLogic;
import io.github.imazere.galactifun.machines.MachineBehaviors;
import io.github.imazere.galactifun.machines.OxygenCollectorLogic;
import io.github.imazere.galactifun.tools.GalToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GalactifunContentTest {
    /** 80 deepen + 10 leftover machines + 10 gases + 2 relics. */
    private static final int EXPECTED_BOUND_COUNT = 102;

    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge = bridge();

        GalactifunContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.ION_ENGINE));
        assertTrue(api.items().contains(Machines.FUSION_REACTOR));
        assertTrue(api.items().contains(RocketsAndSuits.ROCKET_TIER_ONE));
        assertTrue(api.items().contains(RocketsAndSuits.SPACE_SUIT_CHEST));
        assertTrue(api.items().contains(Machines.SPACE_SUIT_UPGRADER));
        assertTrue(api.guide().researches().get(GalGuide.RESEARCH_ROCKETS).isPresent());
        assertEquals(EXPECTED_BOUND_COUNT + api.catalog().size(), api.items().size());
        assertEquals(EXPECTED_BOUND_COUNT, bridge.size());
        assertTrue(api.recipes().size() >= EXPECTED_BOUND_COUNT);
        assertEquals(UpstreamGalactifun.ITEM_COUNT, 94);
    }

    @Test
    void wiresMachineDefinitionsMenusAndMultiblocks() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GalactifunContent.register(api, bridge());

        assertTrue(api.ticker().size() >= 20);
        assertTrue(api.energy().nodeCount() >= 20);
        assertNotNull(behaviors.recipeMachine(Machines.CIRCUIT_PRESS.path()));
        assertNotNull(behaviors.fusionReactor());
        assertNotNull(behaviors.areaMachine("oxygen_sealer"));

        assertTrue(api.machineDefinitions().isRegistered(Machines.CIRCUIT_PRESS));
        assertTrue(api.machineDefinitions().isRegistered(Machines.OXYGEN_COLLECTOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTROLYZER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.TECHNOLOGICAL_SALVAGER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FUSION_REACTOR));
        assertTrue(api.menus().hasPreset(Machines.ASSEMBLY_TABLE));
        assertTrue(api.multiblocks().isRegistered(Machines.LAUNCH_PAD_CORE));
        assertTrue(api.multiblocks().isRegistered(Machines.STARGATE_CONTROLLER));
        assertTrue(api.guide().itemGroups().get(GalGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 5);
    }

    @Test
    void circuitPressConsumesEnergyAndTicks() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GalactifunContent.register(api, bridge());
        GalRecipeMachineLogic press = behaviors.recipeMachine(Machines.CIRCUIT_PRESS.path());

        MachineLocation loc = MachineLocation.of("galactifun:prototype", 1, 64, 0);
        api.menus().create(loc, Machines.CIRCUIT_PRESS);

        press.energy().insert(64L * 25);
        for (int i = 0; i < 25; i++) {
            press.tick();
        }
        assertTrue(press.cycles() >= 1);
    }

    @Test
    void oxygenCollectorFillsTank() {
        SlimefunApi api = SlimefunApi.createDefault();
        OxygenCollectorLogic collector =
                GalactifunContent.register(api, bridge()).oxygenCollector();

        long needed =
                OxygenCollectorLogic.ENERGY_PER_TICK * OxygenCollectorLogic.TICKS_PER_CANISTER;
        collector.energy().insert(needed);

        for (int i = 0; i < OxygenCollectorLogic.TICKS_PER_CANISTER; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(OxygenCollectorLogic.OXYGEN_PER_CANISTER_MB, collector.oxygenTank().storedMb());
    }

    @Test
    void electrolyzerMenuRecipeRegistered() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GalactifunContent.register(api, bridge());
        assertNotNull(behaviors.menuMachine(Machines.ELECTROLYZER.path()));
    }

    @Test
    void toolsAndFusionGenerator() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GalactifunContent.register(api, bridge());

        ItemUseContext use =
                ItemUseContext.inAir(
                        Materials.OXYGEN_CANISTER,
                        UUID.fromString("00000000-0000-0000-0000-000000000042"),
                        "tester",
                        true);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertEquals(1, GalToolBehaviors.OXYGEN_CANISTER_USES.get());

        var fusion = behaviors.fusionReactor();
        api.ticker().runTick();
        assertEquals(0, fusion.generated());
        fusion.chargeFromPellet();
        api.ticker().runTick();
        assertEquals(GalFusionReactorLogic.ENERGY_PER_TICK, fusion.generated());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}