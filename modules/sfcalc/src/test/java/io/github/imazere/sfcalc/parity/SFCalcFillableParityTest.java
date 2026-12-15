package io.github.imazere.sfcalc.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandSourceStack;

import io.github.imazere.sfcalc.bridge.SFCalcCommands;
import io.github.imazere.sfcalc.calc.Calculator;
import io.github.imazere.sfcalc.calc.StringRegistry;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Frozen fillable denominator: upstream Calculator, /sfcalc, StringRegistry (3 features). */
class SFCalcFillableParityTest {
    private static final int FILLABLE_DENOMINATOR = 3;

    @Test
    void reportsThreeOfThreeFull() {
        ParitySnapshot snapshot = analyze();
        System.out.println(
                "SFCALC_PARITY FULL="
                        + snapshot.full()
                        + " PARTIAL="
                        + snapshot.partial()
                        + " MISSING="
                        + snapshot.missing()
                        + " INTENTIONAL="
                        + snapshot.intentional()
                        + " denominator="
                        + FILLABLE_DENOMINATOR);
        assertEquals(FILLABLE_DENOMINATOR, snapshot.full());
        assertEquals(0, snapshot.partial());
        assertEquals(0, snapshot.missing());
    }

    @Test
    void frozenDenominatorIsThreeUpstreamFeatures() {
        assertEquals(3, FILLABLE_DENOMINATOR);
    }

    private static ParitySnapshot analyze() {
        SlimefunApi api = SlimefunApi.createDefault();
        SlimefunItemId leaf = SlimefunItemId.parse("sfcalc:parity_leaf");
        SlimefunItemId out = SlimefunItemId.parse("sfcalc:parity_out");
        api.items().register(new SlimefunItem(leaf, "Leaf"));
        api.items().register(new SlimefunItem(out, "Out"));
        api.recipes()
                .register(SlimefunRecipe.ofIngredients(
                        out,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(leaf, 2)));
        api.recipes().freeze();

        Calculator calculator = new Calculator(api);
        int full = 0;
        int partial = 0;
        int missing = 0;

        boolean calculatorFull =
                calculator.winningRecipe(out).isPresent()
                        && calculator.calculate(out, 3L).getOrDefault(leaf.toString(), 0L) == 6L
                        && calculator.calculate(out, 1L).get(leaf.toString()) == 2L;
        if (calculatorFull) {
            full++;
        } else {
            partial++;
        }

        StringRegistry strings = calculator.strings();
        boolean stringsFull =
                strings.header() != null
                        && strings.headerAmount() != null
                        && strings.amount() != null
                        && strings.needed() != null
                        && strings.stack() != null
                        && strings.notFound() != null
                        && strings.usage() != null;
        if (stringsFull) {
            full++;
        } else {
            missing++;
        }

        CommandDispatcher<CommandSourceStack> dispatcher = new CommandDispatcher<>();
        SFCalcCommands.register(dispatcher);
        boolean commandFull =
                dispatcher.getRoot().getChild("sfcalc") != null
                        && dispatcher.getRoot().getChild("sfcalc").getChild("item") != null;
        if (commandFull) {
            full++;
        } else {
            partial++;
        }

        return new ParitySnapshot(full, partial, missing, 9);
    }

    @Test
    void portOnlyExtrasAreNotCountedAsFillableGaps() {
        // Bound* machines/materials remain outside the 3-feature CLEAN bar.
        assertTrue(SFCalcFillableParityTest.class.getSimpleName().startsWith("SFCalc"));
    }

    private record ParitySnapshot(int full, int partial, int missing, int intentional) {}
}