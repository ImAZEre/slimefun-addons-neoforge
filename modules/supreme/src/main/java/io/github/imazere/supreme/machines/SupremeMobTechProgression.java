package io.github.imazere.supreme.machines;

import java.util.Optional;
import java.util.Set;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Tier roman upgrades for tech robotic / mutation machines. */
public final class SupremeMobTechProgression {
    private static final String[] ROMAN = {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix"};
    private static final Set<String> ROBOTIC_FAMILIES =
            Set.of("acceleration", "efficiency", "cloning", "lock");
    private static final Set<String> MUTATION_FAMILIES = Set.of("berserk", "intelligence", "luck");

    private SupremeMobTechProgression() {}

    public static Optional<SlimefunItemId> nextRoboticTier(SlimefunItemId current) {
        return nextInFamilies(current, ROBOTIC_FAMILIES);
    }

    public static Optional<SlimefunItemId> nextMutationTier(SlimefunItemId current) {
        return nextInFamilies(current, MUTATION_FAMILIES);
    }

    private static Optional<SlimefunItemId> nextInFamilies(SlimefunItemId current, Set<String> families) {
        String path = current.path();
        int underscore = path.lastIndexOf('_');
        if (underscore <= 0) {
            return Optional.empty();
        }
        String roman = path.substring(underscore + 1);
        int index = romanIndex(roman);
        if (index < 0 || index >= ROMAN.length - 1) {
            return Optional.empty();
        }
        String prefix = path.substring(0, underscore);
        int familyEnd = prefix.indexOf('_');
        if (familyEnd <= 0) {
            return Optional.empty();
        }
        String family = prefix.substring(0, familyEnd);
        if (!families.contains(family)) {
            return Optional.empty();
        }
        String nextPath = prefix + "_" + ROMAN[index + 1];
        return Optional.of(new SlimefunItemId(Supreme.MOD_ID, nextPath));
    }

    private static int romanIndex(String roman) {
        for (int i = 0; i < ROMAN.length; i++) {
            if (ROMAN[i].equals(roman)) {
                return i;
            }
        }
        return -1;
    }
}