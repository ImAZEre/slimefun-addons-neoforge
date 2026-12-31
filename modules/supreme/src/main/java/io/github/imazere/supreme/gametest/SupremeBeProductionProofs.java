package io.github.imazere.supreme.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestSequence;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.EntityTypes;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.bridge.SupremeBlockEntityPlacement;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.bridge.SupremeMobCollectionGameEvents;
import io.github.imazere.supreme.gameplay.SupremeBlockEntityProductionEvidence;
import io.github.imazere.supreme.gameplay.SupremeIndependentProductionBar;
import io.github.imazere.supreme.gameplay.SupremeMobCollectionRuntime;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.machines.GearFabricatorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechCollectorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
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

/** Live-server production proofs that may record {@link SupremeBlockEntityProductionEvidence}. */
public final class SupremeBeProductionProofs {
    private static final BlockPos GEN_REL = new BlockPos(1, 2, 1);
    private static final BlockPos MACHINE_REL = new BlockPos(2, 2, 1);
    private static final BlockPos REG_REL = new BlockPos(2, 2, 2);

    private SupremeBeProductionProofs() {}

    /** Serial GameTest on one structure: records BE evidence for independent-bar ids. */
    public static void runIndependentProductionBar(GameTestHelper helper) {
        SupremeBlockEntityProductionEvidence.clear();
        resetParityWorld();
        ServerLevel level = helper.getLevel();
        SlimefunApi api = Slimefun.api();

        var cardMachine = requireMachine(helper, level, Machines.TECH_GENERATOR, MACHINE_REL);
        var cardGen = requireMachine(helper, level, Machines.SUPREME_GENERATOR, GEN_REL);
        energize(helper, level, cardGen, cardMachine);
        TechGeneratorLogic cardLogic =
                (TechGeneratorLogic) cardMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();
        BlockMenu cardMenu = cardMachine.menu().orElseThrow();
        cardMenu.insert(LogicalItemStack.ofSlimefun(Cards.CARD_STONE, 1));

        SlimefunRecipe axeRecipe =
                findGearRecipe(api, BasicTools.ADAMANTIUM_AXE).orElseThrow();
        BlockPos axeMachinePos = helper.absolutePos(new BlockPos(8, 2, 1));
        BlockPos axeGenPos = helper.absolutePos(new BlockPos(7, 2, 1));
        var axeMachine = requireMachineAt(helper, level, Machines.GEAR_FABRICATOR, axeMachinePos);
        var axeGen = requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, axeGenPos);
        energizeAt(helper, level, axeGen, axeMachine, helper.absolutePos(new BlockPos(8, 2, 2)));
        BlockMenu axeMenu = axeMachine.menu().orElseThrow();
        loadShapelessInputs(axeMenu, axeRecipe);
        GearFabricatorLogic axeLogic =
                (GearFabricatorLogic) axeMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();

        SlimefunRecipe mutation =
                findRecipe(api, Machines.TECH_MUTATION_TYPE, SupremeMobTech.MT_BerserkBeeIi).orElseThrow();
        BlockPos mobMachinePos = helper.absolutePos(new BlockPos(14, 2, 1));
        BlockPos mobGenPos = helper.absolutePos(new BlockPos(13, 2, 1));
        var mobMachine = requireMachineAt(helper, level, Machines.MOB_TECH_COLLECTOR_MACHINE, mobMachinePos);
        var mobGen = requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, mobGenPos);
        energizeAt(helper, level, mobGen, mobMachine, helper.absolutePos(new BlockPos(14, 2, 2)));
        SupremeMobTechCollectorLogic mobLogic =
                (SupremeMobTechCollectorLogic)
                        mobMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();

        BlockPos mutMachinePos = helper.absolutePos(new BlockPos(20, 2, 1));
        BlockPos mutGenPos = helper.absolutePos(new BlockPos(19, 2, 1));
        var mutMachine = requireMachineAt(helper, level, Machines.TECH_MUTATION_I, mutMachinePos);
        var mutGen = requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, mutGenPos);
        energizeAt(helper, level, mutGen, mutMachine, helper.absolutePos(new BlockPos(20, 2, 2)));
        BlockMenu mutMenu = mutMachine.menu().orElseThrow();
        loadShapelessInputs(mutMenu, mutation);
        SupremeMobTechMachineLogic mutLogic =
                (SupremeMobTechMachineLogic)
                        mutMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();

        ServerPlayer player = (ServerPlayer) helper.makeMockServerPlayerInLevel();
        player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        BlockPos beePos = helper.absolutePos(new BlockPos(15, 2, 1));
        Bee bee =
                EntityTypes.BEE.create(
                        level, null, beePos, net.minecraft.world.entity.EntitySpawnReason.STRUCTURE, false, false);
        if (bee == null) {
            helper.fail(Component.literal("bee spawn failed"));
            return;
        }
        bee.snapTo(beePos.getX() + 0.5, beePos.getY(), beePos.getZ() + 0.5, 0, 0);
        level.addFreshEntity(bee);

        GameTestSequence sequence =
                helper.startSequence()
                .thenIdle(100)
                .thenWaitUntil(() -> helper.assertTrue(cardLogic.produced() > 0, "card_stone tech generator"))
                .thenExecute(
                        () ->
                                recordMachineProduct(
                                        helper, Cards.CARD_STONE, cardMachine, false, false, cardLogic.produced() > 0))
                .thenIdle(200)
                .thenWaitUntil(() -> helper.assertTrue(axeLogic.produced() > 0, "adamantium_axe fabricator"))
                .thenExecute(
                        () ->
                                recordMachineProduct(
                                        helper,
                                        BasicTools.ADAMANTIUM_AXE,
                                        axeMachine,
                                        false,
                                        false,
                                        axeLogic.produced() > 0))
                .thenExecute(() -> SupremeMobCollectionGameEvents.resetSurvivalLivingDeathDeliveries())
                .thenExecute(() -> SupremeMobCollectionRuntime.clearPendingMobTech())
                .thenExecute(
                        () -> {
                            var tool = boundSlimefunStack(Materials.MOB_COLLECTOR_TOOL_I);
                            helper.assertFalse(tool.isEmpty(), "mob_collector_tool_i minecraft bind");
                            player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, tool);
                            helper.assertTrue(
                                    Materials.MOB_COLLECTOR_TOOL_I.equals(
                                            SupremeMobCollectionGameEvents.slimefunIdHeld(
                                                    player.getMainHandItem())),
                                    "collector tool in main hand");
                        })
                .thenExecute(
                        () -> {
                            DamageSources sources = level.damageSources();
                            player.snapTo(bee.getX(), bee.getY(), bee.getZ(), 0f, 0f);
                            if (bee.isAlive()) {
                                bee.hurt(sources.playerAttack(player), 1000f);
                            }
                        })
                .thenWaitUntil(() -> helper.assertTrue(!bee.isAlive(), "bee died"))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeMobCollectionGameEvents.survivalLivingDeathDeliveries() >= 1,
                                        "LivingDeathEvent"))
                .thenWaitUntil(() -> helper.assertTrue(mobLogic.produced() > 0, "simple_bee_0 collector"))
                .thenExecute(
                        () ->
                                recordMachineProduct(
                                        helper,
                                        SupremeMobTech.MT_SimpleBee0,
                                        mobMachine,
                                        true,
                                        false,
                                        mobLogic.produced() > 0))
                .thenIdle(200)
                .thenWaitUntil(
                        () -> helper.assertTrue(mutLogic.produced() > 0, "berserk_bee_ii mutation processor"))
                .thenExecute(
                        () ->
                                recordMachineProduct(
                                        helper,
                                        SupremeMobTech.MT_BerserkBeeIi,
                                        mutMachine,
                                        false,
                                        false,
                                        mutLogic.produced() > 0));
        sequence =
                SupremeBeFamilyExpansionProofs.appendCardBatchToSequence(sequence, helper, level);
        sequence =
                SupremeBeFamilyExpansionProofs.appendGearBatchToSequence(sequence, helper, level, api);
        sequence =
                SupremeBeFamilyExpansionProofs.appendMobtechGolemBatchToSequence(
                        sequence, helper, level, player, api, mobMachine, mobLogic, 1);
        sequence =
                SupremeBeFamilyExpansionProofs.appendMobtechZombieBatchToSequence(
                        sequence, helper, level, player, api, mobMachine, mobLogic, 2);
        sequence =
                SupremeBeFamilyExpansionProofs.appendGeneBatchToSequence(sequence, helper, level, api);
        sequence =
                SupremeBeFamilyExpansionProofs.appendCoreBatchToSequence(sequence, helper, level);
        sequence =
                SupremeBeFamilyExpansionProofs.appendQuarryBatchToSequence(sequence, helper, level);
        sequence =
                SupremeBeFamilyExpansionProofs.appendCardBatch2ToSequence(sequence, helper, level, 0);
        sequence =
                SupremeBeFamilyExpansionProofs.appendCardBatch3ToSequence(sequence, helper, level, 0);
        sequence
                .thenExecute(() -> paritySnapshot(helper))
                .thenSucceed();
    }

    private static void paritySnapshot(GameTestHelper helper) {
        long full = SupremeBlockEntityProductionEvidence.verifiedFullCount();
        helper.assertTrue(full >= 4, "pass-9 gate BE-evidenced FULL floor, saw " + full);
        helper.assertTrue(full < 510, "NOT CLEAN — 510 fillable bar not independently confirmed");
    }

    private static void resetParityWorld() {
        SupremeMachineProduction.resetProbeLocations();
        Slimefun.api().worldMachines().clear();
        Slimefun.api().menus().clearLiveMenus();
    }

    private static MachineBlockEntity requireMachine(
            GameTestHelper helper, ServerLevel level, SlimefunItemId machineId, BlockPos relative) {
        return requireMachineAt(helper, level, machineId, helper.absolutePos(relative));
    }

    private static MachineBlockEntity requireMachineAt(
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

    private static void energize(
            GameTestHelper helper, ServerLevel level, MachineBlockEntity genBe, MachineBlockEntity consumerBe) {
        energizeAt(helper, level, genBe, consumerBe, helper.absolutePos(REG_REL));
    }

    private static void energizeAt(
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

    private static void recordMachineProduct(
            GameTestHelper helper,
            SlimefunItemId productId,
            MachineBlockEntity machine,
            boolean livingDeath,
            boolean quarryMultiblock,
            boolean demonstrated) {
        if (!demonstrated || !SupremeBlockEntityPlacement.hasIndependentPlacementEvidence(machine)) {
            helper.fail(Component.literal("refusing evidence record without BE production"));
            return;
        }
        SupremeBlockEntityProductionEvidence.record(
                productId,
                new SupremeBlockEntityProductionEvidence.Record(
                        true,
                        true,
                        machine.menu().isPresent(),
                        livingDeath,
                        quarryMultiblock,
                        true));
    }

    private static java.util.Optional<SlimefunRecipe> findGearRecipe(SlimefunApi api, SlimefunItemId result) {
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (Machines.GEAR_FABRICATOR_TYPE.equals(recipe.type()) && result.equals(recipe.result())) {
                return java.util.Optional.of(recipe);
            }
        }
        return java.util.Optional.empty();
    }

    private static java.util.Optional<SlimefunRecipe> findRecipe(
            SlimefunApi api, io.github.imazere.slimefun.api.recipe.RecipeType type, SlimefunItemId result) {
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (type.equals(recipe.type()) && result.equals(recipe.result())) {
                return java.util.Optional.of(recipe);
            }
        }
        return java.util.Optional.empty();
    }

    private static net.minecraft.world.item.ItemStack boundSlimefunStack(SlimefunItemId id) {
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

    private static void loadShapelessInputs(BlockMenu menu, SlimefunRecipe recipe) {
        int slot = 10;
        for (RecipeIngredient ing : recipe.ingredients()) {
            if (ing.isEmptySlot()) {
                continue;
            }
            menu.set(slot++, ing.required());
        }
    }
}