package io.github.imazere.slimefunwarfare.gameplay;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Encryption-key chat for players holding a {@link Components#RADIO}. */
public final class RadioRuntime {
    private static final Map<UUID, String> PLAYER_KEYS = new ConcurrentHashMap<>();
    private static final List<RadioMessage> MESSAGES = Collections.synchronizedList(new ArrayList<>());

    private static volatile boolean wired;

    private RadioRuntime() {}

    public record RadioMessage(UUID sender, String key, String text) {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Components.RADIO, ctx -> {
            wired = true;
            String key = Integer.toHexString(ctx.playerId().hashCode());
            PLAYER_KEYS.put(ctx.playerId(), key);
            return true;
        });
        wired = true;
    }

    public static String encryptionKey(UUID player) {
        return PLAYER_KEYS.get(player);
    }

    public static boolean trySendRadioChat(UUID sender, String plaintext) {
        Objects.requireNonNull(sender, "sender");
        if (plaintext == null || plaintext.isBlank()) {
            return false;
        }
        String key = PLAYER_KEYS.get(sender);
        if (key == null) {
            return false;
        }
        MESSAGES.add(new RadioMessage(sender, key, plaintext));
        return true;
    }

    public static List<RadioMessage> messagesForKey(String key) {
        if (key == null) {
            return List.of();
        }
        synchronized (MESSAGES) {
            return MESSAGES.stream().filter(m -> key.equals(m.key())).toList();
        }
    }

    public static boolean isWired(AddonListenerRegistry listeners) {
        return wired;
    }

    public static boolean roundTripWired(UUID player) {
        return wired && PLAYER_KEYS.containsKey(player);
    }

    public static void clearForTests() {
        PLAYER_KEYS.clear();
        MESSAGES.clear();
    }
}