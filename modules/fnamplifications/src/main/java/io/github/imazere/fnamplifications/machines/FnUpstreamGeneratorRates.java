package io.github.imazere.fnamplifications.machines;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream solar / PowerX rates from FN-FAL {@code RegisterPowerGenerators}. */
public final class FnUpstreamGeneratorRates {
    public record Profile(long capacity, long dayRate, long nightRate, boolean solar) {}

    private FnUpstreamGeneratorRates() {}

    public static Profile forId(SlimefunItemId id) {
        String path = id.path();
        if (path.startsWith("fn_fal_generator_tier")) {
            int tier = tierSuffix(path, "fn_fal_generator_tier");
            if (tier < 1 || tier > 8) {
                return solarProfile(1);
            }
            return solarProfile(tier);
        }
        if (path.startsWith("fn_power_xpansion_power_r")) {
            int tier = tierSuffix(path, "fn_power_xpansion_power_r");
            if (tier < 1 || tier > 12) {
                return powerXProfile(1);
            }
            return powerXProfile(tier);
        }
        return new Profile(10_000L, 64L, 64L, false);
    }

    private static int tierSuffix(String path, String prefix) {
        try {
            return Integer.parseInt(path.substring(prefix.length()));
        } catch (NumberFormatException ignored) {
            return 1;
        }
    }

    private static Profile solarProfile(int tier) {
        long day = 256L << (tier - 1);
        long capacity = 4096L << (tier - 1);
        return new Profile(capacity, day, 0L, true);
    }

    private static Profile powerXProfile(int tier) {
        long day = switch (tier) {
            case 1 -> 236L;
            case 2 -> 472L;
            case 3 -> 944L;
            case 4 -> 1_888L;
            case 5 -> 3_776L;
            case 6 -> 7_552L;
            case 7 -> 9_440L;
            case 8 -> 11_328L;
            case 9 -> 12_272L;
            case 10 -> 13_216L;
            case 11 -> 14_160L;
            case 12 -> 14_584L;
            default -> 236L;
        };
        long night = switch (tier) {
            case 1 -> 138L;
            case 2 -> 276L;
            case 3 -> 552L;
            case 4 -> 1_104L;
            case 5 -> 2_208L;
            case 6 -> 4_416L;
            case 7 -> 5_520L;
            case 8 -> 6_624L;
            case 9 -> 7_176L;
            case 10 -> 7_728L;
            case 11 -> 8_280L;
            case 12 -> 9_462L;
            default -> 138L;
        };
        long capacity = 100_000L + (tier - 1) * 127_273L; // R1 100k → R12 ~1.5M
        if (tier == 12) {
            capacity = 1_500_000L;
        }
        return new Profile(capacity, day, night, false);
    }
}