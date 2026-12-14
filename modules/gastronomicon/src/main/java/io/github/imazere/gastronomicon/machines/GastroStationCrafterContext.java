package io.github.imazere.gastronomicon.machines;

import java.util.Optional;
import java.util.UUID;

/** Optional player attribution for workstation crafts (prototype menus and tests). */
public final class GastroStationCrafterContext {
    private static final ThreadLocal<UUID> ACTIVE = new ThreadLocal<>();

    private GastroStationCrafterContext() {}

    public static Optional<UUID> current() {
        return Optional.ofNullable(ACTIVE.get());
    }

    public static void runAs(UUID playerId, Runnable action) {
        UUID previous = ACTIVE.get();
        ACTIVE.set(playerId);
        try {
            action.run();
        } finally {
            if (previous == null) {
                ACTIVE.remove();
            } else {
                ACTIVE.set(previous);
            }
        }
    }

    static void clearForTests() {
        ACTIVE.remove();
    }
}