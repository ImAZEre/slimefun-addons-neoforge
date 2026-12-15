package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.machines.MachineBehaviors;
import io.github.imazere.infinityexpansion.tools.IeGearBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.infinityexpansion.tools.IeVeinMining;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import java.util.Optional;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.recipe.IeRecipeShapes;

class IeMechanicsParityTest {
    @Test
    void voidHarvesterOutputsBitToMenu() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack = InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 0, 64, 0);
        api.menus().create(loc, Machines.VOID_HARVESTER);
        pack.voidHarvester().energy().insert(10_000);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(pack.voidHarvester().bitsProduced() >= 1);
        LogicalItemStack out = api.menus().get(loc).orElseThrow().get(13);
        assertEquals(Materials.VOID_BIT, out.slimefunId().orElseThrow());
    }

    @Test
    void singularityConstructorConsumesIronBlocks() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack = InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 3, 64, 0);
        var menu = api.menus().create(loc, Machines.SINGULARITY_CONSTRUCTOR);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:iron_block", 8));
        pack.singularityConstructor().energy().insert(100_000);
        for (int i = 0; i < 80; i++) {
            api.ticker().runTick();
        }
        assertTrue(pack.singularityConstructor().cycles() >= 1);
        assertEquals(Materials.IRON_SINGULARITY, menu.get(15).slimefunId().orElseThrow());
    }

    @Test
    void aluminumSingularityDoesNotShadowGold() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        RecipeRegistry recipes = api.recipes();
        var goldOffered = List.of(LogicalItemStack.ofVanilla("minecraft:gold_block", 8));
        var goldHit = recipes.findShapeless(Machines.SINGULARITY_CONSTRUCTOR_TYPE, goldOffered);
        assertTrue(goldHit.isPresent());
        assertEquals(Materials.GOLD_SINGULARITY, goldHit.get().result());

        var alumOffered =
                List.of(LogicalItemStack.ofSlimefun(SlimefunItemId.parse("slimefun:aluminum_ingot"), 64));
        var alumHit = recipes.findShapeless(Machines.SINGULARITY_CONSTRUCTOR_TYPE, alumOffered);
        assertTrue(alumHit.isPresent());
        assertEquals(Materials.ALUMINUM_SINGULARITY, alumHit.get().result());
    }

    @Test
    void mobSimOutputsDropsForCard() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack = InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 6, 64, 0);
        var menu = api.menus().create(loc, MobData.MOB_SIMULATION_CHAMBER);
        menu.set(10, LogicalItemStack.ofSlimefun(MobData.ZOMBIE_DATA_CARD, 1));
        pack.mobSimulation().energy().insert(100_000);
        for (int i = 0; i < 80; i++) {
            api.ticker().runTick();
        }
        assertTrue(pack.mobSimulation().cycles() >= 1);
    }

    @Test
    void veinMinerCollectsLinkedBlocks() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("minecraft:overworld")
                        .setBlockId(0, 64, 0, "minecraft:stone")
                        .setBlockId(1, 64, 0, "minecraft:stone");
        IeVeinMining.installEnvironmentLookup(ctx -> Optional.of(env));
        IeGearBehaviors.VEIN_EXTRA_BLOCKS.set(0);
        IeGearBehaviors.VEIN_LOOT_DROPS.set(0);
        BlockBreakContext ctx =
                new BlockBreakContext(
                        java.util.UUID.randomUUID(),
                        "tester",
                        0,
                        64,
                        0,
                        "minecraft:stone",
                        null,
                        Gear.INFINITY_PICKAXE);
        assertTrue(api.listeners().dispatchBlockBreak(ctx));
        assertTrue(IeGearBehaviors.VEIN_EXTRA_BLOCKS.get() >= 1);
        assertTrue(IeGearBehaviors.VEIN_LOOT_DROPS.get() >= 1);
    }

    @Test
    void cobbleOneWinsNineSlotShapedCraft() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        InfinityContent.register(api, bridge());
        RecipeRegistry recipes = api.recipes();
        var offered =
                java.util.Collections.nCopies(
                        9, LogicalItemStack.ofVanilla("minecraft:cobblestone", 1));
        var hit = recipes.findCrafting(RecipeType.ENHANCED_CRAFTING_TABLE, offered);
        assertTrue(hit.isPresent());
        assertEquals(Materials.COBBLE_1, hit.get().result());
    }

    private static MinecraftItemBridge bridge() {
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        return new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);
    }
}