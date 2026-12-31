package io.github.imazere.supreme.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestSequence;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.supreme.bridge.SupremeMobCollectionGameEvents;
import io.github.imazere.supreme.gameplay.SupremeMobCollectionRuntime;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.machines.GearFabricatorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechCollectorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** Family expansion proofs chained after pass-9 gate in one serial GameTest run. */
public final class SupremeBeFamilyExpansionProofs {
    static final SlimefunItemId[] CARD_BATCH = {
        Cards.CARD_COAL,
        Cards.CARD_IRON,
        Cards.CARD_GRAVEL,
        Cards.CARD_SAND,
        Cards.CARD_CLAY
    };

    static final SlimefunItemId[] GEAR_BATCH = {BasicTools.ADAMANTIUM_SHOVEL};

    static final SlimefunItemId QUARRY_STONE_COBBLE = SlimefunItemId.parse("minecraft:cobblestone");

    private SupremeBeFamilyExpansionProofs() {}

    static int expansionEvidenceCount() {
        return CARD_BATCH.length + GEAR_BATCH.length + 2 /* mob */ + 2 /* core */ + 1 /* quarry cobble */;
    }

    static GameTestSequence appendCardBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level) {
        return appendTechGeneratorCardBatch(sequence, helper, level, new BlockPos(64, 2, 64), CARD_BATCH);
    }

    static GameTestSequence appendGearBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level, SlimefunApi api) {
        BlockPos machinePos = helper.absolutePos(new BlockPos(72, 2, 64));
        BlockPos genPos = helper.absolutePos(new BlockPos(71, 2, 64));
        BlockPos regPos = helper.absolutePos(new BlockPos(72, 2, 65));
        MachineBlockEntity gearMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.GEAR_FABRICATOR, machinePos);
        MachineBlockEntity gen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, genPos);
        SupremeBeProductionSupport.energizeAt(helper, level, gen, gearMachine, regPos);

        SlimefunRecipe shovelRecipe =
                findRecipe(api, Machines.GEAR_FABRICATOR_TYPE, BasicTools.ADAMANTIUM_SHOVEL).orElseThrow();
        GearFabricatorLogic logic =
                (GearFabricatorLogic) gearMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();
        SupremeBeProductionSupport.loadShapelessInputs(gearMachine.menu().orElseThrow(), shovelRecipe);

        GameTestSequence seq = sequence;
        for (SlimefunItemId gear : GEAR_BATCH) {
            SlimefunItemId captured = gear;
            seq =
                    seq.thenIdle(200)
                            .thenWaitUntil(
                                    () ->
                                            helper.assertTrue(
                                                    SupremeBeProductionSupport.menuHasProduct(
                                                            gearMachine.menu().orElseThrow(), captured)
                                                            || logic.produced() > 0,
                                                    "gear fabricator grant for " + captured.path()))
                            .thenExecute(
                                    () ->
                                            SupremeBeProductionSupport.recordMachineProduct(
                                                    helper, captured, gearMachine, false, false))
                            .thenIdle(35);
        }
        return seq;
    }

    static GameTestSequence appendMobtechBatchToSequence(
            GameTestSequence sequence,
            GameTestHelper helper,
            ServerLevel level,
            ServerPlayer player,
            SlimefunApi api,
            MachineBlockEntity collector,
            SupremeMobTechCollectorLogic collectorLogic) {
        BlockPos golemSpawn = helper.absolutePos(new BlockPos(15, 2, 2));
        LivingEntity golem =
                EntityTypes.IRON_GOLEM.create(
                        level,
                        null,
                        golemSpawn,
                        net.minecraft.world.entity.EntitySpawnReason.STRUCTURE,
                        false,
                        false);
        if (golem == null) {
            helper.fail(Component.literal("iron golem spawn failed"));
            return sequence;
        }
        golem.snapTo(golemSpawn.getX() + 0.5, golemSpawn.getY(), golemSpawn.getZ() + 0.5, 0, 0);
        level.addFreshEntity(golem);

        BlockPos mutPos = helper.absolutePos(new BlockPos(86, 2, 64));
        BlockPos mutGenPos = helper.absolutePos(new BlockPos(85, 2, 64));
        BlockPos mutRegPos = helper.absolutePos(new BlockPos(86, 2, 65));
        MachineBlockEntity mutMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.TECH_MUTATION_I, mutPos);
        MachineBlockEntity mutGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, mutGenPos);
        SupremeBeProductionSupport.energizeAt(helper, level, mutGen, mutMachine, mutRegPos);
        SupremeMobTechMachineLogic mutLogic =
                (SupremeMobTechMachineLogic) mutMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();
        SlimefunRecipe golemMutation =
                findRecipe(api, Machines.TECH_MUTATION_TYPE, SupremeMobTech.MT_BerserkGolemI).orElseThrow();

        return sequence
                .thenExecute(() -> SupremeMobCollectionGameEvents.resetSurvivalLivingDeathDeliveries())
                .thenExecute(() -> SupremeMobCollectionRuntime.clearPendingMobTech())
                .thenExecute(
                        () -> {
                            var tool = SupremeBeProductionSupport.boundSlimefunStack(Materials.MOB_COLLECTOR_TOOL_I);
                            helper.assertFalse(tool.isEmpty(), "mob_collector_tool_i bind");
                            player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, tool);
                        })
                .thenExecute(
                        () -> {
                            DamageSources sources = level.damageSources();
                            player.snapTo(golem.getX(), golem.getY(), golem.getZ(), 0f, 0f);
                            if (golem.isAlive()) {
                                golem.hurt(sources.playerAttack(player), 1000f);
                            }
                        })
                .thenWaitUntil(() -> helper.assertTrue(!golem.isAlive(), "iron golem died"))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeMobCollectionGameEvents.survivalLivingDeathDeliveries() >= 1,
                                        "golem LivingDeathEvent"))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeBeProductionSupport.menuHasProduct(
                                                collector.menu().orElseThrow(), SupremeMobTech.MT_SimpleGolem0)
                                                || collectorLogic.produced() > 1,
                                        "simple_golem_0 collector"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper,
                                        SupremeMobTech.MT_SimpleGolem0,
                                        collector,
                                        true,
                                        false))
                .thenIdle(80)
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.loadShapelessInputs(
                                        mutMachine.menu().orElseThrow(), golemMutation))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeBeProductionSupport.menuHasProduct(
                                                mutMachine.menu().orElseThrow(), SupremeMobTech.MT_BerserkGolemI)
                                                || mutLogic.produced() > 0,
                                        "berserk_golem_i mutation menu"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, SupremeMobTech.MT_BerserkGolemI, mutMachine, false, false))
                .thenIdle(60);
    }

    static GameTestSequence appendCoreBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level) {
        BlockPos forgePos = helper.absolutePos(new BlockPos(96, 2, 64));
        BlockPos forgeGenPos = helper.absolutePos(new BlockPos(95, 2, 64));
        BlockPos forgeRegPos = helper.absolutePos(new BlockPos(96, 2, 65));
        MachineBlockEntity forge =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.CORE_FORGE, forgePos);
        MachineBlockEntity forgeGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, forgeGenPos);
        SupremeBeProductionSupport.energizeAt(helper, level, forgeGen, forge, forgeRegPos);
        BlockMenu forgeMenu = forge.menu().orElseThrow();
        SupremeBeProductionSupport.fillCoreForgeGrid(forgeMenu, "minecraft:cobblestone");

        return sequence
                .thenIdle(250)
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeBeProductionSupport.menuHasProduct(forge.menu().orElseThrow(), ResourceCores.CORE_STONE),
                                        "core_stone in core forge menu"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, ResourceCores.CORE_STONE, forge, false, false))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.fillCoreForgeGrid(
                                        forge.menu().orElseThrow(), "minecraft:coal"))
                .thenIdle(120)
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeBeProductionSupport.menuHasProduct(
                                                forge.menu().orElseThrow(), ResourceCores.CORE_COAL),
                                        "core_coal in core forge menu"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, ResourceCores.CORE_COAL, forge, false, false))
                .thenIdle(60);
    }

    static GameTestSequence appendQuarryBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level) {
        BlockPos quarryPos = helper.absolutePos(new BlockPos(112, 2, 64));
        BlockPos quarryGenPos = helper.absolutePos(new BlockPos(111, 2, 64));
        BlockPos quarryRegPos = helper.absolutePos(new BlockPos(112, 2, 65));
        MachineBlockEntity quarry =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.STONE_QUARRY, quarryPos);
        MachineBlockEntity quarryGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, quarryGenPos);
        SupremeBeProductionSupport.energizeAt(helper, level, quarryGen, quarry, quarryRegPos);
        SupremeQuarryLogic quarryLogic =
                (SupremeQuarryLogic) quarry.placed().flatMap(PlacedMachine::logic).orElseThrow();

        return sequence
                .thenIdle(400)
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeBeProductionSupport.menuHasVanillaGrant(
                                                quarry.menu().orElseThrow(), "minecraft:cobblestone")
                                                || quarryLogic.produced() > 0,
                                        "stone quarry cobblestone menu"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, QUARRY_STONE_COBBLE, quarry, false, true))
                .thenIdle(60);
    }

    private static GameTestSequence appendTechGeneratorCardBatch(
            GameTestSequence sequence,
            GameTestHelper helper,
            ServerLevel level,
            BlockPos machineRel,
            SlimefunItemId[] cards) {
        BlockPos machinePos = helper.absolutePos(machineRel);
        BlockPos genPos = helper.absolutePos(machineRel.west());
        BlockPos regPos = helper.absolutePos(machineRel.south());
        MachineBlockEntity cardMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.TECH_GENERATOR, machinePos);
        MachineBlockEntity gen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, genPos);
        SupremeBeProductionSupport.energizeAt(helper, level, gen, cardMachine, regPos);

        GameTestSequence seq = sequence;
        for (SlimefunItemId card : cards) {
            SlimefunItemId captured = card;
            seq =
                    seq.thenIdle(25)
                            .thenExecute(
                                    () ->
                                            cardMachine
                                                    .menu()
                                                    .orElseThrow()
                                                    .insert(LogicalItemStack.ofSlimefun(captured, 1)))
                            .thenWaitUntil(
                                    () ->
                                            helper.assertTrue(
                                                    SupremeBeProductionSupport.menuHasTechGeneratorGrant(
                                                            cardMachine.menu().orElseThrow(), captured),
                                                    "tech generator menu grant for " + captured.path()))
                            .thenExecute(
                                    () ->
                                            SupremeBeProductionSupport.recordMachineProduct(
                                                    helper, captured, cardMachine, false, false))
                            .thenIdle(35);
        }
        return seq;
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
}