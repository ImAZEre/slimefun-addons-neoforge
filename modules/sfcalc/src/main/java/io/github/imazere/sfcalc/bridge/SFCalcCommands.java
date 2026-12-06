package io.github.imazere.sfcalc.bridge;

import java.util.Map;
import java.util.Optional;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import io.github.imazere.sfcalc.calc.Calculator;
import io.github.imazere.sfcalc.calc.StringRegistry;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.item.SlimefunItem;

/**
 * Minimal NeoForge {@code /sfcalc} bridge mirroring upstream SFCalc command entry.
 */
public final class SFCalcCommands {
    private SFCalcCommands() {}

    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("sfcalc")
                        .executes(SFCalcCommands::usage)
                        .then(
                                Commands.argument("item", StringArgumentType.string())
                                        .executes(ctx -> calculate(ctx, 1))
                                        .then(
                                                Commands.argument("amount", IntegerArgumentType.integer(1, 1_000_000))
                                                        .executes(
                                                                ctx -> calculate(
                                                                        ctx,
                                                                        IntegerArgumentType.getInteger(
                                                                                ctx, "amount"))))));
    }

    private static int usage(CommandContext<CommandSourceStack> context) {
        Calculator calc = new Calculator(Slimefun.api());
        context.getSource().sendSuccess(() -> Component.literal(calc.strings().usage()), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int calculate(CommandContext<CommandSourceStack> context, int amount) {
        Calculator calc = new Calculator(Slimefun.api());
        StringRegistry strings = calc.strings();
        String raw = StringArgumentType.getString(context, "item");
        Optional<SlimefunItem> item = calc.findItem(raw);
        if (item.isEmpty()) {
            context.getSource()
                    .sendFailure(Component.literal(StringRegistry.format(strings.notFound(), raw)));
            return 0;
        }
        Map<String, Long> results = calc.calculate(item.get().getId(), amount);
        String header =
                amount == 1
                        ? StringRegistry.format(strings.header(), item.get().getDisplayName())
                        : StringRegistry.format(
                                strings.headerAmount(), amount, item.get().getDisplayName());
        context.getSource().sendSuccess(() -> Component.literal(header), false);
        for (Map.Entry<String, Long> entry : results.entrySet()) {
            String line = StringRegistry.format(strings.amount(), entry.getKey(), entry.getValue());
            context.getSource().sendSuccess(() -> Component.literal(line), false);
        }
        return Command.SINGLE_SUCCESS;
    }
}
