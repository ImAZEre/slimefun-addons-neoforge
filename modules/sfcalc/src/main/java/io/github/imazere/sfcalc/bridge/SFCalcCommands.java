package io.github.imazere.sfcalc.bridge;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import io.github.imazere.sfcalc.calc.Calculator;
import io.github.imazere.sfcalc.calc.StringRegistry;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/**
 * NeoForge {@code /sfcalc} bridge mirroring upstream SFCalc {@code CalcCommand}.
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
                                        .suggests(SFCalcCommands::suggestItemIds)
                                        .executes(ctx -> calculate(ctx, 1, false))
                                        .then(
                                                Commands.argument("amount", IntegerArgumentType.integer(1, 1_000_000))
                                                        .executes(
                                                                ctx -> calculate(
                                                                        ctx,
                                                                        IntegerArgumentType.getInteger(
                                                                                ctx, "amount"),
                                                                        false))
                                                        .then(
                                                                Commands.literal("needed")
                                                                        .executes(
                                                                                ctx -> calculate(
                                                                                        ctx,
                                                                                        IntegerArgumentType
                                                                                                .getInteger(
                                                                                                        ctx,
                                                                                                        "amount"),
                                                                                        true))))
                                        .then(
                                                Commands.literal("needed")
                                                        .executes(ctx -> calculate(ctx, 1, true)))));
    }

    static CompletableFuture<Suggestions> suggestItemIds(
            CommandContext<CommandSourceStack> context, SuggestionsBuilder builder) {
        String prefix = builder.getRemainingLowerCase();
        for (SlimefunItem item : Slimefun.api().items().all()) {
            String path = item.getId().path().toLowerCase(Locale.ROOT);
            if (path.contains(prefix)) {
                builder.suggest(path);
            }
        }
        return builder.buildFuture();
    }

    private static int usage(CommandContext<CommandSourceStack> context) {
        Calculator calc = new Calculator(Slimefun.api());
        context.getSource().sendSuccess(() -> Component.literal(calc.strings().usage()), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int calculate(CommandContext<CommandSourceStack> context, int amount, boolean needed)
            throws CommandSyntaxException {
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

        Map<String, Long> inventory = needed ? readPlayerInventory(context.getSource()) : Map.of();

        results.entrySet().stream()
                .filter(entry -> entry.getValue() > 0)
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> {
                    String name = calc.displayKey(entry.getKey());
                    int maxStack = calc.maxStackSizeForKey(entry.getKey());
                    if (needed) {
                        long inInv = inventory.getOrDefault(entry.getKey(), 0L);
                        long still = Math.max(0L, entry.getValue() - inInv);
                        if (still <= 0) {
                            return;
                        }
                        String parsed = calc.formatAmount(still, maxStack);
                        String line =
                                StringRegistry.format(strings.needed(), name, parsed);
                        context.getSource().sendSuccess(() -> Component.literal(line), false);
                    } else {
                        String parsed = calc.formatAmount(entry.getValue(), maxStack);
                        String line =
                                StringRegistry.format(strings.amount(), name, parsed);
                        context.getSource().sendSuccess(() -> Component.literal(line), false);
                    }
                });
        return Command.SINGLE_SUCCESS;
    }

    private static Map<String, Long> readPlayerInventory(CommandSourceStack source) throws CommandSyntaxException {
        Player player = source.getPlayerOrException();
        Inventory inv = player.getInventory();
        Map<String, Long> totals = new java.util.LinkedHashMap<>();
        for (int slot = 0; slot < inv.getContainerSize(); slot++) {
            var logical = LogicalItemStackBridge.fromItemStack(inv.getItem(slot));
            if (logical.isEmpty()) {
                continue;
            }
            String key =
                    logical.slimefunId()
                            .map(SlimefunItemId::toString)
                            .orElseGet(() -> logical.vanillaItemId().orElse(""));
            if (key.isEmpty()) {
                continue;
            }
            totals.merge(key, (long) logical.count(), Long::sum);
        }
        return totals;
    }
}