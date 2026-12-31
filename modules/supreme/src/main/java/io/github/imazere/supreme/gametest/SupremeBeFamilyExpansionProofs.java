package io.github.imazere.supreme.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestSequence;
import net.minecraft.server.level.ServerLevel;

import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** Card-family expansion chained after pass-9 gate proofs in one GameTest run. */
public final class SupremeBeFamilyExpansionProofs {
    static final SlimefunItemId[] CARD_BATCH = {
        Cards.CARD_COAL,
        Cards.CARD_IRON,
        Cards.CARD_GRAVEL,
        Cards.CARD_SAND,
        Cards.CARD_CLAY
    };

    private SupremeBeFamilyExpansionProofs() {}

    static GameTestSequence appendCardBatchToSequence(
            GameTestSequence sequence, GameTestHelper helper, ServerLevel level) {
        BlockPos machinePos = helper.absolutePos(new BlockPos(64, 2, 64));
        BlockPos genPos = helper.absolutePos(new BlockPos(63, 2, 64));
        BlockPos regPos = helper.absolutePos(new BlockPos(64, 2, 65));
        MachineBlockEntity cardMachine =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.TECH_GENERATOR, machinePos);
        MachineBlockEntity gen =
                SupremeBeProductionSupport.requireMachineAt(helper, level, Machines.SUPREME_GENERATOR, genPos);
        SupremeBeProductionSupport.energizeAt(helper, level, gen, cardMachine, regPos);

        GameTestSequence seq = sequence;
        for (SlimefunItemId card : CARD_BATCH) {
            SlimefunItemId captured = card;
            seq =
                    seq.thenIdle(40)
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
                            .thenIdle(60);
        }
        return seq;
    }
}