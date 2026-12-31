package io.github.imazere.supreme.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.bridge.SupremeBlockEntityPlacement;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.gameplay.SupremeBlockEntityProductionEvidence;
import io.github.imazere.supreme.gameplay.SupremeIndependentProductionBar;
import io.github.imazere.supreme.machines.SupremeTechGeneratorOutputs;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** Shared BE placement, energize, menu checks, and evidence recording for GameTests. */
public final class SupremeBeProductionSupport {
    private SupremeBeProductionSupport() {}

    public static void resetParityWorld() {
        SupremeBlockEntityProductionEvidence.clear();
        SupremeMachineProduction.resetProbeLocations();
        Slimefun.api().worldMachines().clear();
        Slimefun.api().menus().clearLiveMenus();
    }

    public static MachineBlockEntity requireMachineAt(
            GameTestHelper helper, ServerLevel level, SlimefunItemId machineId, BlockPos absolute) {
        MachineLocation loc = SupremeBlockEntityPlacement.locationOf(level, absolute);
        return SupremeBlockEntityPlacement.placeMachine(level, machineId, loc)
                .filter(SupremeBlockEntityPlacement::hasIndependentPlacementEvidence)
                .orElseGet(
                        () -> {
                            helper.fail(Component.literal("failed to place BE for " + machineId));
                            return null;
                        });
    }

    public static void energizeAt(
            GameTestHelper helper,
            ServerLevel level,
            MachineBlockEntity genBe,
            MachineBlockEntity consumerBe,
            BlockPos regulatorPos) {
        MachineLocation genLoc = genBe.machineLocation();
        MachineLocation consumerLoc = consumerBe.machineLocation();
        SupremeBlockEntityPlacement.placeMachine(
                level,
                SupremeMachineProduction.ENERGY_REGULATOR,
                SupremeBlockEntityPlacement.locationOf(level, regulatorPos));
        SlimefunApi api = Slimefun.api();
        SupremeMachineProduction.runScheduledTicks(api, 2000);
        long sinkBefore =
                consumerBe.placed().flatMap(PlacedMachine::energy).map(e -> e.stored()).orElse(-1L);
        boolean energized = SupremeMachineProduction.energizeFromGenerator(api, genLoc, consumerLoc, 2000);
        long sinkAfter =
                consumerBe.placed().flatMap(PlacedMachine::energy).map(e -> e.stored()).orElse(-1L);
        if (!energized && sinkAfter <= sinkBefore && sinkBefore < 1000L) {
            helper.fail(
                    Component.literal(
                            "consumer did not energize from generator BE (sink "
                                    + sinkBefore
                                    + " -> "
                                    + sinkAfter
                                    + ")"));
        }
        SupremeMachineProduction.runScheduledTicks(api, 40);
    }

    public static boolean menuHasTechGeneratorGrant(BlockMenu menu, SlimefunItemId card) {
        return SupremeTechGeneratorOutputs.outputForCard(card)
                .map(
                        expected -> {
                            for (int slot = 0; slot < menu.size(); slot++) {
                                if (stackMatchesGrant(menu.get(slot), expected)) {
                                    return true;
                                }
                            }
                            return false;
                        })
                .orElse(false);
    }

    private static boolean stackMatchesGrant(LogicalItemStack stack, LogicalItemStack expected) {
        if (stack.isEmpty() || stack.count() < 1) {
            return false;
        }
        if (expected.slimefunId().isPresent()) {
            return stack.slimefunId().filter(id -> id.equals(expected.slimefunId().get())).isPresent();
        }
        return expected.vanillaItemId().filter(v -> stack.vanillaItemId().filter(v::equals).isPresent()).isPresent();
    }

    public static void recordMachineProduct(
            GameTestHelper helper,
            SlimefunItemId productId,
            MachineBlockEntity machine,
            boolean livingDeath,
            boolean quarryMultiblock) {
        if (!SupremeBlockEntityPlacement.hasIndependentPlacementEvidence(machine)) {
            helper.fail(Component.literal("refusing evidence record without BE placement"));
            return;
        }
        BlockMenu menu = machine.menu().orElse(null);
        if (menu == null) {
            helper.fail(Component.literal("refusing evidence record without BE menu"));
            return;
        }
        SupremeBlockEntityProductionEvidence.record(
                productId,
                new SupremeBlockEntityProductionEvidence.Record(
                        true,
                        true,
                        true,
                        livingDeath,
                        quarryMultiblock,
                        true));
    }

    public static void loadShapelessInputs(BlockMenu menu, SlimefunRecipe recipe) {
        int slot = 10;
        for (RecipeIngredient ing : recipe.ingredients()) {
            if (ing.isEmptySlot()) {
                continue;
            }
            menu.set(slot++, ing.required());
        }
    }

    public static net.minecraft.world.item.ItemStack boundSlimefunStack(SlimefunItemId id) {
        net.minecraft.world.item.ItemStack stack =
                LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(id, 1));
        if (!stack.isEmpty()) {
            return stack;
        }
        return Supreme.getInstance()
                .itemBridge()
                .get(id)
                .map(binding -> new net.minecraft.world.item.ItemStack(binding.item().get(), 1))
                .orElse(net.minecraft.world.item.ItemStack.EMPTY);
    }

    public static boolean menuHasProduct(BlockMenu menu, SlimefunItemId id) {
        return SupremeIndependentProductionBar.menuHasSlimefun(menu, id);
    }

    public static boolean menuHasVanillaGrant(BlockMenu menu, String vanillaId) {
        int colon = vanillaId.indexOf(':');
        String path = colon >= 0 ? vanillaId.substring(colon + 1) : vanillaId;
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty() || stack.count() < 1) {
                continue;
            }
            if (stack.vanillaItemId().filter(path::equals).isPresent()) {
                return true;
            }
        }
        return false;
    }

    public static void fillCoreForgeGrid(BlockMenu menu, String vanillaBlockId) {
        int colon = vanillaBlockId.indexOf(':');
        String path = colon >= 0 ? vanillaBlockId.substring(colon + 1) : vanillaBlockId;
        LogicalItemStack stack = LogicalItemStack.ofVanilla(path, 64);
        for (int slot : new int[] {0, 1, 2, 9, 10, 11, 18, 19, 20}) {
            menu.set(slot, stack);
        }
    }
}