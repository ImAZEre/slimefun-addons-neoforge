package io.github.imazere.fastmachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.guide.FastMachinesGuide;
import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.Materials;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.fastmachines.machines.ElectricConsumerLogic;
import io.github.imazere.fastmachines.machines.FastMachineLogic;
import io.github.imazere.fastmachines.machines.MachineBehaviors;
import io.github.imazere.fastmachines.machines.StackedAncientPedestalLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.ResearchRegistry;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class FastMachinesContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FastMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FastMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FastMachines.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FastMachinesContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamFastMachines.FAST_ANCIENT_ALTAR));
        assertTrue(api.items().contains(UpstreamFastMachines.FAST_FURNACE));
        assertTrue(api.items().contains(UpstreamFastMachines.FAST_SMELTERY));
        assertTrue(api.items().contains(UpstreamFastMachines.FAST_CORE));
        assertTrue(api.items().contains(Materials.SPEED_CIRCUIT));
        assertTrue(api.items().contains(Machines.FAST_CRUSHER));
        assertEquals(30 + api.catalog().size(), api.items().size());
        assertEquals(30, bridge.size());
        assertTrue(api.recipes().size() >= 30);
        assertEquals(23, api.ticker().size());
        assertEquals(23, api.energy().nodeCount());
        assertEquals(21, behaviors.fastMachineCount());
        assertEquals(2, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(UpstreamFastMachines.FAST_ORE_CRUSHER));
        assertTrue(api.menus().hasPreset(UpstreamFastMachines.FAST_GRIND_STONE));
        assertTrue(api.guide().itemGroups().get(FastMachinesGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void portConsumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FastMachinesContent.register(
                api,
                new MinecraftItemBridge(
                        FastMachines.MOD_ID,
                        DeferredRegister.createItems(FastMachines.MOD_ID),
                        DeferredRegister.createBlocks(FastMachines.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("fast_crusher");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void fastOreCrusherCraftsWithMenuInputs() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FastMachinesContent.register(
                api,
                new MinecraftItemBridge(
                        FastMachines.MOD_ID,
                        DeferredRegister.createItems(FastMachines.MOD_ID),
                        DeferredRegister.createBlocks(FastMachines.MOD_ID)));

        MachineLocation loc = MachineLocation.of("minecraft:overworld", 5, 64, 0);
        BlockMenu menu = api.menus().create(loc, UpstreamFastMachines.FAST_ORE_CRUSHER);
        menu.set(10, LogicalItemStack.ofVanilla("minecraft:iron_ore", 1));

        FastMachineLogic logic = behaviors.fastMachine("fast_ore_crusher");
        logic.energy().insert(1_024L);

        for (int i = 0; i < 4; i++) {
            logic.tick();
        }
        assertTrue(logic.crafted() >= 1);
        assertTrue(menu.get(14).slimefunId().isPresent());
    }

    @Test
    void stackedAncientPedestalUseHandled() {
        SlimefunApi api = SlimefunApi.createDefault();
        FastMachinesContent.register(
                api,
                new MinecraftItemBridge(
                        FastMachines.MOD_ID,
                        DeferredRegister.createItems(FastMachines.MOD_ID),
                        DeferredRegister.createBlocks(FastMachines.MOD_ID)));

        StackedAncientPedestalLogic.resetForTests();
        UUID player = UUID.randomUUID();
        api.guide().progress().of(player).grant(FastMachinesGuide.RESEARCH_MATERIALS);
        ItemUseContext ctx = ItemUseContext.inAir(UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL, player, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(ctx));
        assertEquals(1, StackedAncientPedestalLogic.conversions());
    }

    @Test
    void upstreamItemCountMatchesCatalog() {
        assertEquals(24, UpstreamFastMachines.ITEM_COUNT);
    }

    @Test
    void materialsResearchMirrorsUpstreamUnlocks() {
        SlimefunApi api = SlimefunApi.createDefault();
        FastMachinesContent.register(
                api,
                new MinecraftItemBridge(
                        FastMachines.MOD_ID,
                        DeferredRegister.createItems(FastMachines.MOD_ID),
                        DeferredRegister.createBlocks(FastMachines.MOD_ID)));

        ResearchRegistry researches = api.guide().researches();
        assertTrue(researches.get(FastMachinesGuide.RESEARCH_MATERIALS).isPresent());
        assertTrue(
                researches
                        .byUnlockedItem(UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL)
                        .isPresent());
    }
}