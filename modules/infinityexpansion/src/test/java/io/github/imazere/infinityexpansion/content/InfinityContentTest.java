package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.guide.InfinityGuide;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.infinityexpansion.machines.CobblePressLogic;
import io.github.imazere.infinityexpansion.machines.EnergyGeneratorLogic;
import io.github.imazere.infinityexpansion.machines.MachineBehaviors;
import io.github.imazere.infinityexpansion.machines.VoidHarvesterLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full InfinityExpansion catalog against an in-memory {@link SlimefunApi} and
 * exercises tick/energy for generators and consumers plus fillable API wiring.
 */
class InfinityContentTest {
    /** Upstream SlimefunItemStack-style catalog count (materials…extensions). */
    private static final int EXPECTED_ITEMS = 146;

    /** Demo tickers + extra producer/quarry/storage machines (see MachineBehaviors). */
    private static final int EXPECTED_TICKERS_MIN = 19;

    /** Tickers + 2 capacitors. */
    private static final int EXPECTED_ENERGY_NODES = 21;

    @Test
    void registersFullCatalog() {
        SlimefunApi api = createApi();
        MinecraftItemBridge bridge = createBridge();

        MachineBehaviors behaviors = InfinityContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.VOID_BIT));
        assertTrue(api.items().contains(Materials.INFINITY_SINGULARITY));
        assertTrue(api.items().contains(Materials.REINFORCED_STRAINER));
        assertTrue(api.items().contains(Machines.INFINITE_VOID_HARVESTER));
        assertTrue(api.items().contains(Machines.STONEWORKS_FACTORY));
        assertTrue(api.items().contains(Generators.INFINITY_REACTOR));
        assertTrue(api.items().contains(Generators.INFINITE_PANEL));
        assertTrue(api.items().contains(Quarries.INFINITY_QUARRY));
        assertTrue(api.items().contains(Quarries.DIAMOND_OSCILLATOR));
        assertTrue(api.items().contains(MobData.ENDER_DRAGON_DATA_CARD));
        assertTrue(api.items().contains(MobData.DATA_INFUSER));

        assertEquals(EXPECTED_ITEMS + api.catalog().size(), api.items().size());
        assertEquals(EXPECTED_ITEMS, bridge.size());
        assertTrue(api.recipes().getType(Machines.VOID_HARVESTER_TYPE.id()).isPresent());
        assertTrue(api.recipes().getType(Machines.SINGULARITY_CONSTRUCTOR_TYPE.id()).isPresent());
        assertTrue(api.recipes().size() >= 100);
        assertTrue(api.ticker().size() >= EXPECTED_TICKERS_MIN);
        assertTrue(api.energy().nodeCount() >= EXPECTED_ENERGY_NODES);
        assertTrue(behaviors.behaviors().size() >= EXPECTED_TICKERS_MIN);
        assertEquals(10, behaviors.generators().size());
        assertEquals(2, behaviors.capacitors().size());

        assertTrue(api.machineDefinitions().isRegistered(Machines.VOID_HARVESTER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.COBBLE_PRESS));
        assertTrue(api.machineDefinitions().isRegistered(Quarries.BASIC_QUARRY));
        assertTrue(api.machineDefinitions().isRegistered(Machines.BASIC_VIRTUAL_FARM));
        assertTrue(api.machineDefinitions().isRegistered(MobData.MOB_SIMULATION_CHAMBER));
        assertTrue(api.machineDefinitions().isRegistered(Generators.HYDRO_GENERATOR));
        assertTrue(api.machineDefinitions().isRegistered(Generators.GEOTHERMAL_GENERATOR));
        assertTrue(api.machineDefinitions().isRegistered(Generators.VOID_PANEL));
        assertTrue(api.machineDefinitions().isRegistered(Generators.INFINITE_PANEL));
        assertTrue(api.machineDefinitions().get(Generators.HYDRO_GENERATOR).orElseThrow().hasLogic());
        assertTrue(api.machineDefinitions().get(Generators.GEOTHERMAL_GENERATOR).orElseThrow().hasLogic());
        assertTrue(api.machineDefinitions().get(Generators.VOID_PANEL).orElseThrow().hasLogic());
        assertTrue(api.machineDefinitions().get(Generators.INFINITE_PANEL).orElseThrow().hasLogic());
        assertTrue(api.machineDefinitions().isRegistered(SlimefunExtension.VOID_CAPACITOR));
        assertTrue(api.machineDefinitions().isRegistered(SlimefunExtension.INFINITY_CAPACITOR));
        assertTrue(api.machineDefinitions().isRegistered(Storage.BASIC_STORAGE));
        assertTrue(api.machineDefinitions().isRegistered(Storage.INFINITY_STORAGE));
        assertTrue(api.machineDefinitions().get(Storage.BASIC_STORAGE).orElseThrow().hasStorage());
        assertTrue(api.machineDefinitions().get(Storage.INFINITY_STORAGE).orElseThrow().hasStorage());

        assertTrue(api.menus().hasPreset(Machines.VOID_HARVESTER));
        assertTrue(api.menus().hasPreset(Quarries.BASIC_QUARRY));
        assertTrue(api.menus().hasPreset(Generators.BASIC_PANEL));
        assertTrue(api.guide().itemGroups().get(InfinityGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(InfinityGuide.RESEARCH_INFINITY).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
    }

    @Test
    void voidHarvesterConsumesEnergyAndProducesBits() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = InfinityContent.register(api, createBridge());
        VoidHarvesterLogic harvester = behaviors.voidHarvester();
        CobblePressLogic press = behaviors.cobblePress();
        api.menus().create(MachineLocation.of("infinityexpansion", 0, 64, 0), Machines.VOID_HARVESTER);
        var pressMenu =
                api.menus().create(MachineLocation.of("infinityexpansion", 7, 64, 0), Machines.COBBLE_PRESS);
        pressMenu.set(11, LogicalItemStack.ofSlimefun(Materials.COBBLE_1, 1));

        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(0, harvester.bitsProduced());
        assertEquals(0, press.compressions());

        harvester.energy().insert(VoidHarvesterLogic.ENERGY_PER_TICK * VoidHarvesterLogic.TICKS_PER_BIT);
        press.energy().insert(CobblePressLogic.ENERGY_PER_TICK * CobblePressLogic.TICKS_PER_COMPRESS);

        for (int i = 0; i < VoidHarvesterLogic.TICKS_PER_BIT; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, harvester.bitsProduced());
        for (int i = 0; i < CobblePressLogic.TICKS_PER_COMPRESS; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, press.compressions());
        assertEquals(0, harvester.energy().stored());
    }

    @Test
    void cobblePressCompressesMenuChain() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = InfinityContent.register(api, createBridge());
        CobblePressLogic press = behaviors.cobblePress();
        var menu =
                api.menus()
                        .create(
                                MachineLocation.of("infinityexpansion", 7, 64, 0),
                                Machines.COBBLE_PRESS);
        menu.set(11, LogicalItemStack.ofSlimefun(Materials.COBBLE_1, 2));
        press.energy().insert(CobblePressLogic.ENERGY_PER_TICK * CobblePressLogic.TICKS_PER_COMPRESS);
        for (int i = 0; i < CobblePressLogic.TICKS_PER_COMPRESS; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, press.compressions());
        assertEquals(Materials.COBBLE_2, press.lastOutput().orElseThrow());
    }

    @Test
    void generatorsProduceEnergyEachTick() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = InfinityContent.register(api, createBridge());
        EnergyGeneratorLogic hydro = behaviors.generators().get("hydro_generator");
        EnergyGeneratorLogic panel = behaviors.generators().get("basic_panel");

        assertEquals(0, hydro.generated());
        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(MachineBehaviors.HYDRO_RATE, hydro.generated());
        assertEquals(MachineBehaviors.BASIC_PANEL_RATE, panel.generated());
        assertEquals(MachineBehaviors.HYDRO_RATE, hydro.energy().stored());
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = createApi();
        InfinityContent.register(api, createBridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.COBBLE_PRESS));
        assertEquals(1, api.menus().liveMenuCount());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        ItemUseContext use = ItemUseContext.inAir(Gear.INFINITY_PICKAXE, player, "tester", true);
        assertTrue(!api.listeners().dispatchItemUse(use));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(InfinityGuide.RESEARCH_GEAR).orElseThrow(), 40);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertTrue(api.storage().size() >= 5);
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }

    private static MinecraftItemBridge createBridge() {
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        return new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);
    }
}
