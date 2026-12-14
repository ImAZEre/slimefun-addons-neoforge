package io.github.imazere.fnamplifications.gameplay;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Named platform gaps that block upstream-identical FX. Every entry must stay in sync with
 * {@code docs/fnamplifications-intentional-residuals.md} and {@link FnIndependentConfirmTest}.
 */
public final class FnIntentionalResiduals {
    public record Residual(String itemPath, String reason) {}

    private static final Map<String, Residual> BY_PATH = new LinkedHashMap<>();

    static {
        register(
                "fn_gem_loot",
                "Upstream deposits Vault money on kill (Slimefun Vault integration). "
                        + "slimefun4-neoforge composite exposes no economy/Vault API for addons; "
                        + "combat hook is intentionally inert (see FnGemCombatEffects).");
    }

    private FnIntentionalResiduals() {}

    public static void register(String itemPath, String reason) {
        if (itemPath == null || itemPath.isBlank() || reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("itemPath and reason required");
        }
        BY_PATH.put(itemPath, new Residual(itemPath, reason));
    }

    public static boolean isIntentional(String itemPath) {
        return BY_PATH.containsKey(itemPath);
    }

    public static Optional<Residual> get(String itemPath) {
        return Optional.ofNullable(BY_PATH.get(itemPath));
    }

    public static Set<String> allPaths() {
        return Set.copyOf(BY_PATH.keySet());
    }

    public static Map<String, Residual> all() {
        return Map.copyOf(BY_PATH);
    }
}