package io.github.imazere.extratools.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.extratools.guide.ExtraToolsGuide;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.extratools.machines.CobblestoneGeneratorLogic;
import io.github.imazere.extratools.machines.ExtraToolsMachineRecipes;
import io.github.imazere.extratools.machines.ExtraToolsMenuMachineLogic;
import io.github.imazere.extratools.machines.MachineBehaviors;
import io.github.imazere.extratools.tools.ExtraToolsToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class ExtraToolsContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExtraTools.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExtraTools.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExtraTools.MOD_ID, items, blocks);

        MachineBehaviors behaviors = ExtraToolsContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamMachines.PULVERIZER));
        assertTrue(api.items().contains(UpstreamMachines.GOLD_TRANSMUTER));
        assertTrue(api.items().contains(Materials.REINFORCED_HANDLE));
        assertEquals(17 + api.catalog().size(), api.items().size());
        assertEquals(17, bridge.size());
        assertTrue(api.recipes().size() >= 17);
        assertEquals(9, api.ticker().size());
        assertEquals(8, api.energy().nodeCount());
        assertEquals(6, behaviors.menuMachineCount());
        assertEquals(1, behaviors.processorCount());
        assertNotNull(behaviors.cobbleGen(UpstreamMachines.COBBLESTONE_GENERATOR.path()));
        assertTrue(api.machineDefinitions().isRegistered(Machines.TOOL_FORGE));
        assertTrue(api.menus().hasPreset(Machines.TOOL_FORGE));
        assertTrue(api.guide().itemGroups().get(ExtraToolsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 8);
    }

    @Test
    void pulverizerCraftsSandFromStone() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ExtraToolsContent.register(
                api,
                new MinecraftItemBridge(
                        ExtraTools.MOD_ID,
                        DeferredRegister.createItems(ExtraTools.MOD_ID),
                        DeferredRegister.createBlocks(ExtraTools.MOD_ID)));

        ExtraToolsMenuMachineLogic logic = behaviors.menuMachine(UpstreamMachines.PULVERIZER.path());
        MachineLocation loc = MachineLocation.of("extratools:prototype", 6, 64, 0);
        api.menus().create(loc, UpstreamMachines.PULVERIZER);
        api.menus()
                .get(loc)
                .ifPresent(
                        m -> m.set(10, LogicalItemStack.ofVanilla("minecraft:stone", 4)));
        logic.energy().insert(10_000L);
        for (int i = 0; i < 8; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.crafted() >= 1);
    }

    @Test
    void cobblestoneGeneratorProducesWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ExtraToolsContent.register(
                api,
                new MinecraftItemBridge(
                        ExtraTools.MOD_ID,
                        DeferredRegister.createItems(ExtraTools.MOD_ID),
                        DeferredRegister.createBlocks(ExtraTools.MOD_ID)));

        CobblestoneGeneratorLogic logic = behaviors.cobbleGen(UpstreamMachines.COBBLESTONE_GENERATOR.path());
        MachineLocation loc = MachineLocation.of("extratools:prototype", 7, 64, 0);
        api.menus().create(loc, UpstreamMachines.COBBLESTONE_GENERATOR);
        logic.energy().insert(10_000L);
        for (int i = 0; i < 6; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.produced() >= 1);
    }

    @Test
    void goldTransmuterRecipeMapMatchesUpstreamKaratLadder() {
        SlimefunApi api = SlimefunApi.createDefault();
        var recipes = ExtraToolsMachineRecipes.goldTransmuterRecipes(api.catalog());
        assertTrue(recipes.size() >= 12, () -> "expected karat ladder + ingot→dust, got " + recipes.size());
    }

    @Test
    void hammerPulverizesStoneWhenResearched() {
        SlimefunApi api = SlimefunApi.createDefault();
        ExtraToolsContent.register(
                api,
                new MinecraftItemBridge(
                        ExtraTools.MOD_ID,
                        DeferredRegister.createItems(ExtraTools.MOD_ID),
                        DeferredRegister.createBlocks(ExtraTools.MOD_ID)));

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        BlockBreakContext ctx =
                new BlockBreakContext(player, "tester", 0, 64, 0, "minecraft:stone", null, Materials.HAMMER);
        assertTrue(!api.listeners().dispatchBlockBreak(ctx));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(ExtraToolsGuide.RESEARCH_HAMMER).orElseThrow(), 10);
        int before = ExtraToolsToolBehaviors.HAMMER_PULVERIZES.get();
        assertTrue(api.listeners().dispatchBlockBreak(ctx));
        assertEquals(before + 1, ExtraToolsToolBehaviors.HAMMER_PULVERIZES.get());
    }
}