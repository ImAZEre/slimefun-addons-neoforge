package io.github.imazere.sfcalc.calc;

/** Localized SFCalc message templates (upstream {@code StringRegistry}). */
public final class StringRegistry {
    private final String header = "Ingredients for %s:";
    private final String headerAmount = "Ingredients for %sx %s:";
    private final String amount = "  - %s: %s";
    private final String needed = "  - %s: still need %s";
    private final String stack = "%s (%sx%d + %d)";
    private final String notFound = "Unknown Slimefun item: %s";
    private final String usage = "Usage: /sfcalc <item_id> [amount]";

    public String header() {
        return header;
    }

    public String headerAmount() {
        return headerAmount;
    }

    public String amount() {
        return amount;
    }

    public String needed() {
        return needed;
    }

    public String stack() {
        return stack;
    }

    public String notFound() {
        return notFound;
    }

    public String usage() {
        return usage;
    }

    public static String format(String template, Object... args) {
        return String.format(template, args);
    }
}
