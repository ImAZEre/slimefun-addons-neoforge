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
import io.github.imazere.supreme.bridge.SupremeMobCollectionGameEvents;
import io.github.imazere.supreme.gameplay.SupremeMobCollectionRuntime;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.UpstreamSupremeResidual;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.GearFabricatorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechCollectorLogic;
import io.github.imazere.supreme.machines.SupremeMobTechMachineLogic;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** Family expansion: load inputs on BE menus; record only after tick {@code produced()} advances. */
public final class SupremeBeFamilyExpansionProofs {
    static final SlimefunItemId[] CARD_BATCH = {
        Cards.CARD_COAL,
        Cards.CARD_IRON,
        Cards.CARD_GRAVEL,
        Cards.CARD_SAND,
        Cards.CARD_CLAY
    };

    static final SlimefunItemId[] CARD_BATCH_2 = {
        Cards.CARD_GRANITE,
        Cards.CARD_DIAMOND,
        Cards.CARD_COPPER,
        Cards.CARD_REDSTONE
    };

    static final SlimefunItemId[] CARD_BATCH_3 = {
        Cards.CARD_GOLD,
        Cards.CARD_EMERALD,
        Cards.CARD_LAPIS,
        Cards.CARD_DIORITE,
        Cards.CARD_QUARTZ
    };

    static final SlimefunItemId[] GEAR_BATCH = {
        BasicTools.ADAMANTIUM_SHOVEL, BasicTools.AURUM_AXE, BasicTools.TITANIUM_AXE
    };

    private SupremeBeFamilyExpansionProofs() {}

    static GameTestSequence appendCardBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level) {
        return appendTechGeneratorCardBatch(sequence, helper, level, new BlockPos(64, 2, 64), CARD_BATCH, 0);
    }

    static GameTestSequence appendCardBatch2ToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level, int priorTechGenProduced) {
        return appendTechGeneratorCardBatch(
                sequence, helper, level, new BlockPos(118, 2, 64), CARD_BATCH_2, priorTechGenProduced);
    }

    static GameTestSequence appendCardBatch3ToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level, int priorTechGenProduced) {
        return appendTechGeneratorCardBatch(
                sequence, helper, level, new BlockPos(136, 2, 64), CARD_BATCH_3, priorTechGenProduced);
    }

    static GameTestSequence appendGearBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level, SlimefunApi api) {
        GameTestSequence seq = sequence;
        BlockPos base = new BlockPos(72, 2, 64);
        for (int i = 0; i < GEAR_BATCH.length; i++) {
            SlimefunItemId gear = GEAR_BATCH[i];
            BlockPos machineRel = base.offset(i * 6, 0, 0);
            BlockPos machinePos = helper.absolutePos(machineRel);
            BlockPos genPos = helper.absolutePos(machineRel.west());
            BlockPos regPos = helper.absolutePos(machineRel.south());
            MachineBlockEntity gearMachine =
                    SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.GEAR_FABRICATOR, machinePos);
            MachineBlockEntity gen =
                    SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, genPos);
            SupremeBeProductionSupport.energizeAt(helper, level, gen, gearMachine, regPos);

            SlimefunRecipe recipe = findRecipe(api, Machines.GEAR_FABRICATOR_TYPE, gear).orElseThrow();
            GearFabricatorLogic logic =
                    (GearFabricatorLogic) gearMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();
            SupremeBeProductionSupport.loadShapelessInputs(gearMachine.menu().orElseThrow(), recipe);

            seq =
                    seq.thenIdle(120)
                            .thenWaitUntil(
                                    () -> helper.assertTrue(logic.produced() > 0, "gear fabricator produced " + gear.path()))
                            .thenExecute(
                                    () ->
                                            SupremeBeProductionSupport.recordMachineProduct(
                                                    helper, gear, gearMachine, false, false))
                            .thenIdle(30);
        }
        return seq;
    }

    static GameTestSequence appendMobtechGolemBatchToSequence(
            GameTestSequence sequence,
            GameTestHelper helper,
            ServerLevel level,
            ServerPlayer player,
            SlimefunApi api,
            MachineBlockEntity collector,
            SupremeMobTechCollectorLogic collectorLogic,
            int collectorProducedBefore) {
        BlockPos golemSpawn = helper.absolutePos(new BlockPos(15, 2, 2));
        LivingEntity golem = spawnMob(helper, level, golemSpawn, EntityTypes.IRON_GOLEM);
        if (golem == null) {
            return sequence;
        }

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
        int collectorNeed = collectorProducedBefore + 1;

        return sequence
                .thenExecute(() -> SupremeMobCollectionGameEvents.resetSurvivalLivingDeathDeliveries())
                .thenExecute(() -> SupremeMobCollectionRuntime.clearPendingMobTech())
                .thenExecute(() -> equipCollectorTool(helper, player))
                .thenExecute(() -> playerKill(helper, level, player, golem))
                .thenWaitUntil(() -> helper.assertTrue(!golem.isAlive(), "iron golem died"))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        SupremeMobCollectionGameEvents.survivalLivingDeathDeliveries() >= 1,
                                        "golem LivingDeathEvent"))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        collectorLogic.produced() >= collectorNeed, "simple_golem_0 collector produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, SupremeMobTech.MT_SimpleGolem0, collector, true, false))
                .thenIdle(60)
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.loadShapelessInputs(
                                        mutMachine.menu().orElseThrow(), golemMutation))
                .thenWaitUntil(
                        () -> helper.assertTrue(mutLogic.produced() > 0, "berserk_golem_i mutation produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, SupremeMobTech.MT_BerserkGolemI, mutMachine, false, false))
                .thenIdle(40);
    }

    static GameTestSequence appendMobtechZombieBatchToSequence(
            GameTestSequence sequence,
            GameTestHelper helper,
            ServerLevel level,
            ServerPlayer player,
            SlimefunApi api,
            MachineBlockEntity collector,
            SupremeMobTechCollectorLogic collectorLogic,
            int collectorProducedBefore) {
        BlockPos zombieSpawn = helper.absolutePos(new BlockPos(15, 2, 3));
        LivingEntity zombie = spawnMob(helper, level, zombieSpawn, EntityTypes.ZOMBIE);
        if (zombie == null) {
            return sequence;
        }
        int collectorNeed = collectorProducedBefore + 1;

        BlockPos mutPos = helper.absolutePos(new BlockPos(92, 2, 64));
        BlockPos mutGenPos = helper.absolutePos(new BlockPos(91, 2, 64));
        BlockPos mutRegPos = helper.absolutePos(new BlockPos(92, 2, 65));
        MachineBlockEntity mutMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.TECH_MUTATION_I, mutPos);
        MachineBlockEntity mutGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, mutGenPos);
        SupremeBeProductionSupport.energizeAt(helper, level, mutGen, mutMachine, mutRegPos);
        SupremeMobTechMachineLogic mutLogic =
                (SupremeMobTechMachineLogic) mutMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();
        SlimefunRecipe zombieMutation =
                findRecipe(api, Machines.TECH_MUTATION_TYPE, SupremeMobTech.MT_BerserkZombieI).orElseThrow();

        return sequence
                .thenExecute(() -> SupremeMobCollectionGameEvents.resetSurvivalLivingDeathDeliveries())
                .thenExecute(() -> SupremeMobCollectionRuntime.clearPendingMobTech())
                .thenExecute(() -> equipCollectorTool(helper, player))
                .thenExecute(() -> playerKill(helper, level, player, zombie))
                .thenWaitUntil(() -> helper.assertTrue(!zombie.isAlive(), "zombie died"))
                .thenWaitUntil(
                        () ->
                                helper.assertTrue(
                                        collectorLogic.produced() >= collectorNeed, "simple_zombie_0 collector produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, SupremeMobTech.MT_SimpleZombie0, collector, true, false))
                .thenIdle(60)
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.loadShapelessInputs(
                                        mutMachine.menu().orElseThrow(), zombieMutation))
                .thenWaitUntil(
                        () -> helper.assertTrue(mutLogic.produced() > 0, "berserk_zombie_i mutation produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, SupremeMobTech.MT_BerserkZombieI, mutMachine, false, false))
                .thenIdle(40);
    }

    static GameTestSequence appendGeneBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level, SlimefunApi api) {
        BlockPos mutPos = helper.absolutePos(new BlockPos(98, 2, 64));
        BlockPos mutGenPos = helper.absolutePos(new BlockPos(97, 2, 64));
        BlockPos mutRegPos = helper.absolutePos(new BlockPos(98, 2, 65));
        MachineBlockEntity mutMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.TECH_MUTATION_I, mutPos);
        MachineBlockEntity mutGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, mutGenPos);
        SupremeBeProductionSupport.energizeAt(helper, level, mutGen, mutMachine, mutRegPos);
        SupremeMobTechMachineLogic mutLogic =
                (SupremeMobTechMachineLogic) mutMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();
        SupremeMobTechMachineLogic logicRef = mutLogic;
        GameTestSequence seq = sequence;
        SlimefunItemId[] genes = {
            UpstreamSupremeResidual.GENE_BERSERK,
            UpstreamSupremeResidual.GENE_LUCK,
            UpstreamSupremeResidual.GENE_INTELLIGENCE
        };
        int[] need = {1};
        for (SlimefunItemId gene : genes) {
            SlimefunItemId captured = gene;
            int needProduced = need[0];
            SlimefunRecipe geneRecipe = findRecipe(api, Machines.TECH_MUTATION_TYPE, captured).orElseThrow();
            seq =
                    seq.thenExecute(
                                    () ->
                                            SupremeBeProductionSupport.loadShapelessInputs(
                                                    mutMachine.menu().orElseThrow(), geneRecipe))
                            .thenIdle(100)
                            .thenWaitUntil(
                                    () ->
                                            helper.assertTrue(
                                                    logicRef.produced() >= needProduced,
                                                    "gene produced " + captured.path()))
                            .thenExecute(
                                    () ->
                                            SupremeBeProductionSupport.recordMachineProduct(
                                                    helper, captured, mutMachine, false, false))
                            .thenIdle(30);
            need[0] = needProduced + 1;
        }
        return seq;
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
        CoreForgeLogic forgeLogic =
                (CoreForgeLogic) forge.placed().flatMap(PlacedMachine::logic).orElseThrow();
        BlockMenu forgeMenu = forge.menu().orElseThrow();
        SupremeBeProductionSupport.fillCoreForgeGrid(forgeMenu, "minecraft:cobblestone");

        return sequence
                .thenIdle(200)
                .thenWaitUntil(() -> helper.assertTrue(forgeLogic.produced() > 0, "core_stone forge produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, ResourceCores.CORE_STONE, forge, false, false))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.fillCoreForgeGrid(
                                        forge.menu().orElseThrow(), "minecraft:coal"))
                .thenIdle(120)
                .thenWaitUntil(() -> helper.assertTrue(forgeLogic.produced() > 1, "core_coal forge produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, ResourceCores.CORE_COAL, forge, false, false))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.fillCoreForgeGrid(
                                        forge.menu().orElseThrow(), "minecraft:gravel"))
                .thenIdle(100)
                .thenWaitUntil(() -> helper.assertTrue(forgeLogic.produced() > 2, "core_gravel forge produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, ResourceCores.CORE_GRAVEL, forge, false, false))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.fillCoreForgeGrid(
                                        forge.menu().orElseThrow(), "minecraft:sand"))
                .thenIdle(100)
                .thenWaitUntil(() -> helper.assertTrue(forgeLogic.produced() > 3, "core_sand forge produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, ResourceCores.CORE_SAND, forge, false, false))
                .thenIdle(40);
    }

    /** Stone quarry tick proof only (no vanilla id in 510). Supreme quarry drops recorded separately. */
    static GameTestSequence appendQuarryBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level) {
        BlockPos stonePos = helper.absolutePos(new BlockPos(112, 2, 64));
        BlockPos stoneGenPos = helper.absolutePos(new BlockPos(111, 2, 64));
        MachineBlockEntity stoneQuarry =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.STONE_QUARRY, stonePos);
        MachineBlockEntity stoneGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, stoneGenPos);
        SupremeBeProductionSupport.energizeAt(
                helper, level, stoneGen, stoneQuarry, helper.absolutePos(new BlockPos(112, 2, 65)));
        SupremeQuarryLogic stoneLogic =
                (SupremeQuarryLogic) stoneQuarry.placed().flatMap(PlacedMachine::logic).orElseThrow();

        BlockPos nuggetPos = helper.absolutePos(new BlockPos(120, 2, 64));
        BlockPos nuggetGenPos = helper.absolutePos(new BlockPos(119, 2, 64));
        MachineBlockEntity nuggetQuarry =
                SupremeBeProductionSupport.requireMachineAt(
                        helper, level, Machines.SUPREME_NUGGETS_QUARRY, nuggetPos);
        MachineBlockEntity nuggetGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, nuggetGenPos);
        SupremeBeProductionSupport.energizeAt(
                helper, level, nuggetGen, nuggetQuarry, helper.absolutePos(new BlockPos(120, 2, 65)));
        SupremeQuarryLogic nuggetLogic =
                (SupremeQuarryLogic) nuggetQuarry.placed().flatMap(PlacedMachine::logic).orElseThrow();

        BlockPos thornPos = helper.absolutePos(new BlockPos(128, 2, 64));
        BlockPos thornGenPos = helper.absolutePos(new BlockPos(127, 2, 64));
        MachineBlockEntity thornQuarry =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.THORNIUM_QUARRY, thornPos);
        MachineBlockEntity thornGen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, thornGenPos);
        SupremeBeProductionSupport.energizeAt(
                helper, level, thornGen, thornQuarry, helper.absolutePos(new BlockPos(128, 2, 65)));
        SupremeQuarryLogic thornLogic =
                (SupremeQuarryLogic) thornQuarry.placed().flatMap(PlacedMachine::logic).orElseThrow();

        return sequence
                .thenIdle(200)
                .thenWaitUntil(() -> helper.assertTrue(stoneLogic.produced() > 0, "stone quarry BE ticking"))
                .thenIdle(80)
                .thenWaitUntil(
                        () -> helper.assertTrue(nuggetLogic.produced() > 0, "supreme_nugget quarry produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, Materials.SUPREME_NUGGET, nuggetQuarry, false, true))
                .thenIdle(80)
                .thenWaitUntil(
                        () -> helper.assertTrue(thornLogic.produced() > 0, "thornium_bit quarry produced"))
                .thenExecute(
                        () ->
                                SupremeBeProductionSupport.recordMachineProduct(
                                        helper, Materials.THORNIUM_BIT, thornQuarry, false, true))
                .thenIdle(40);
    }

    private static GameTestSequence appendTechGeneratorCardBatch(
            GameTestSequence sequence,
            GameTestHelper helper,
            ServerLevel level,
            BlockPos machineRel,
            SlimefunItemId[] cards,
            int producedBaseline) {
        BlockPos machinePos = helper.absolutePos(machineRel);
        BlockPos genPos = helper.absolutePos(machineRel.west());
        BlockPos regPos = helper.absolutePos(machineRel.south());
        MachineBlockEntity cardMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.TECH_GENERATOR, machinePos);
        MachineBlockEntity gen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, genPos);
        SupremeBeProductionSupport.energizeAt(helper, level, gen, cardMachine, regPos);
        TechGeneratorLogic logic =
                (TechGeneratorLogic) cardMachine.placed().flatMap(PlacedMachine::logic).orElseThrow();

        int[] producedFloor = {producedBaseline};
        GameTestSequence seq = sequence;
        for (SlimefunItemId card : cards) {
            SlimefunItemId captured = card;
            int needProduced = producedFloor[0] + 1;
            producedFloor[0] = needProduced;
            seq =
                    seq.thenIdle(20)
                            .thenExecute(
                                    () ->
                                            cardMachine
                                                    .menu()
                                                    .orElseThrow()
                                                    .insert(LogicalItemStack.ofSlimefun(captured, 1)))
                            .thenWaitUntil(
                                    () ->
                                            helper.assertTrue(
                                                    logic.produced() >= needProduced,
                                                    "tech generator produced for " + captured.path()))
                            .thenExecute(
                                    () ->
                                            SupremeBeProductionSupport.recordMachineProduct(
                                                    helper, captured, cardMachine, false, false))
                            .thenIdle(25);
        }
        return seq;
    }

    private static LivingEntity spawnMob(
            GameTestHelper helper,
            ServerLevel level,
            BlockPos spawn,
            net.minecraft.world.entity.EntityType<? extends LivingEntity> type) {
        LivingEntity entity =
                type.create(
                        level,
                        null,
                        spawn,
                        net.minecraft.world.entity.EntitySpawnReason.STRUCTURE,
                        false,
                        false);
        if (entity == null) {
            helper.fail(Component.literal("mob spawn failed for " + type));
            return null;
        }
        entity.snapTo(spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, 0, 0);
        level.addFreshEntity(entity);
        return entity;
    }

    private static void equipCollectorTool(GameTestHelper helper, ServerPlayer player) {
        var tool = SupremeBeProductionSupport.boundSlimefunStack(Materials.MOB_COLLECTOR_TOOL_I);
        helper.assertFalse(tool.isEmpty(), "mob_collector_tool_i bind");
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, tool);
    }

    private static void playerKill(
            GameTestHelper helper, ServerLevel level, ServerPlayer player, LivingEntity target) {
        DamageSources sources = level.damageSources();
        player.snapTo(target.getX(), target.getY(), target.getZ(), 0f, 0f);
        if (target.isAlive()) {
            target.hurt(sources.playerAttack(player), 1000f);
        }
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