package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.machines.InfinityForgeLogic;
import io.github.imazere.infinityexpansion.machines.IeChargerLogic;
import io.github.imazere.infinityexpansion.machines.MachineBehaviors;
import io.github.imazere.infinityexpansion.machines.StrainerBaseLogic;
import io.github.imazere.infinityexpansion.recipe.InfinityForgeMatcher;
import io.github.imazere.infinityexpansion.recipe.InfinityForgeRecipes;
import io.github.imazere.infinityexpansion.recipe.IeRecipeShapes;
import io.github.imazere.infinityexpansion.tools.IeInfinityArmorAttributes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.RechargeableItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class IeMt291MechanicsTest {
    private static final int[] FORGE_INPUT_SLOTS = {
        0, 1, 2, 3, 4, 5,
        9, 10, 11, 12, 13, 14,
        18, 19, 20, 21, 22, 23,
        27, 28, 29, 30, 31, 32,
        36, 37, 38, 39, 40, 41,
        45, 46, 47, 48, 49, 50
    };

    @Test
    void forgeMatcherAcceptsRegistered6x6MatrixRecipe() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        InfinityForgeMatcher matcher = InfinityForgeRecipes.matcher();
        List<LogicalItemStack> grid =
                InfinityForgeMatcher.toGrid(
                        IeRecipeShapes.forge6x6Ring(Materials.INFINITY_INGOT, Materials.INFINITY_CORE));
        Optional<SlimefunRecipe> hit = matcher.findCrafting(grid);
        assertTrue(hit.isPresent());
        assertEquals(Gear.INFINITY_MATRIX, hit.get().result());
    }

    @Test
    void forgeLogicCraftsMatrixIntoOutputSlot() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 8, 64, 0);
        BlockMenu menu = api.menus().create(loc, Blocks.INFINITY_FORGE);
        fillForgeGrid(menu, IeRecipeShapes.forge6x6Ring(Materials.INFINITY_INGOT, Materials.INFINITY_CORE));
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 50_000L);
        energy.insert(500_000L);
        InfinityForgeLogic logic =
                new InfinityForgeLogic(energy, InfinityForgeRecipes.matcher(), () -> Optional.of(menu));
        for (int i = 0; i < (InfinityForgeLogic.TICKS_PER_CRAFT + 2) * 3; i++) {
            logic.tick();
        }
        assertTrue(logic.crafts() >= 1);
        assertEquals(Gear.INFINITY_MATRIX, menu.get(53).slimefunId().orElseThrow());
    }

    @Test
    void strainerProducesWhenAdjacentWaterPresent() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 1, 64, 0);
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("minecraft:overworld")
                        .setCell(1, 64, 0, StaticWorldEnvironmentView.Cell.water());
        BlockMenu menu = api.menus().create(loc, Blocks.STRAINER_BASE);
        menu.set(11, LogicalItemStack.ofSlimefun(Materials.BASIC_STRAINER, 1));
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 20_000L);
        energy.insert(50_000L);
        StrainerBaseLogic logic =
                new StrainerBaseLogic(energy, env, loc, () -> Optional.of(menu));
        assertTrue(logic.hasFlowingWater());
        for (int i = 0; i < 40; i++) {
            logic.tick();
        }
        LogicalItemStack out = menu.get(15);
        assertEquals("minecraft:kelp", out.vanillaItemId().orElseThrow());
        assertTrue(out.count() >= 1);
    }

    @Test
    void quarryOscillatorBiasesSingularityOutput() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack = InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 1, 64, 0);
        BlockMenu menu = api.menus().create(loc, Quarries.BASIC_QUARRY);
        menu.set(10, LogicalItemStack.ofSlimefun(Quarries.DIAMOND_OSCILLATOR, 1));
        pack.quarry().energy().insert(500_000L);
        for (int i = 0; i < 60; i++) {
            api.ticker().runTick();
        }
        assertTrue(pack.quarry().cycles() >= 1);
        boolean found =
                menu.get(12).slimefunId().orElse(null) == Materials.DIAMOND_SINGULARITY
                        || menu.get(13).slimefunId().orElse(null) == Materials.DIAMOND_SINGULARITY
                        || menu.get(14).slimefunId().orElse(null) == Materials.DIAMOND_SINGULARITY;
        assertTrue(found, "expected diamond singularity in quarry outputs");
    }

    @Test
    void advancedChargerRestoresRechargeableItem() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("infinityexpansion", 4, 64, 0);
        BlockMenu menu = api.menus().create(loc, SlimefunExtension.ADVANCED_CHARGER);
        SlimefunItemId rechargeable = SlimefunItemId.parse("slimefun:duralumin_multi_tool");
        assertTrue(RechargeableItems.isRechargeable(rechargeable));
        menu.set(13, LogicalItemStack.ofSlimefun(rechargeable, 1).withCharge(0f));
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 20_000L);
        energy.insert(500_000L);
        IeChargerLogic logic = new IeChargerLogic(energy, 120L, 90f, () -> Optional.of(menu));
        for (int i = 0; i < 200; i++) {
            logic.tick();
        }
        assertTrue(logic.chargeCycles() >= 1, "charge cycles");
    }

    @Test
    void infinityArmorAttributeJsonIsPresent() {
        assertTrue(IeInfinityArmorAttributes.attributesWired());
        assertTrue(IeInfinityArmorAttributes.isArmor(Gear.INFINITY_CROWN));
        assertTrue(IeInfinityArmorAttributes.levelBlock(Gear.INFINITY_CROWN, 5).has("armor"));
    }

    @Test
    void postMt291AnalyzerHasNoPartialWhenMechanicsClosed() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        InfinityContent.register(api, bridge());
        IeParityAnalyzer.Snapshot snap = IeParityAnalyzer.analyze(api, coreRecipes);
        assertEquals(0, snap.partial(), () -> "PARTIAL ids: " + snap.byId().entrySet().stream()
                .filter(e -> e.getValue() == IeParityAnalyzer.Status.PARTIAL)
                .map(e -> e.getKey().path())
                .toList());
        assertEquals(146, snap.full());
    }

    private static void fillForgeGrid(BlockMenu menu, List<io.github.imazere.slimefun.api.recipe.RecipeIngredient> shape) {
        List<LogicalItemStack> grid = InfinityForgeMatcher.toGrid(shape);
        for (int i = 0; i < FORGE_INPUT_SLOTS.length && i < grid.size(); i++) {
            LogicalItemStack stack = grid.get(i);
            if (!stack.isEmpty()) {
                menu.set(FORGE_INPUT_SLOTS[i], stack);
            }
        }
    }

    private static MinecraftItemBridge bridge() {
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        return new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);
    }
}