package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Logical ammo backing store (tests) with NeoForge inventory fallback when a server player is online. */
public final class WarfarePlayerAmmo {
    private static final Map<UUID, Map<SlimefunItemId, Integer>> LOGICAL =
            new ConcurrentHashMap<>();
    private static volatile boolean consumePathWired;

    private WarfarePlayerAmmo() {}

    public static void markConsumePathRegistered() {
        consumePathWired = true;
    }

    public static boolean consumePathWired() {
        return consumePathWired;
    }

    public static void grant(UUID player, SlimefunItemId ammo, int count) {
        if (player == null || ammo == null || count <= 0) {
            return;
        }
        LOGICAL.computeIfAbsent(player, k -> new ConcurrentHashMap<>())
                .merge(ammo, count, Integer::sum);
    }

    public static int count(UUID player, SlimefunItemId ammo) {
        if (player == null || ammo == null) {
            return 0;
        }
        return LOGICAL.getOrDefault(player, Map.of()).getOrDefault(ammo, 0);
    }

    public static boolean tryConsume(UUID player, SlimefunItemId ammo) {
        markConsumePathRegistered();
        if (player == null || ammo == null) {
            return false;
        }
        if (tryConsumeLogical(player, ammo)) {
            return true;
        }
        return tryConsumeFromServerPlayer(player, ammo);
    }

    private static boolean tryConsumeLogical(UUID player, SlimefunItemId ammo) {
        Map<SlimefunItemId, Integer> bag = LOGICAL.get(player);
        if (bag == null) {
            return false;
        }
        Integer have = bag.get(ammo);
        if (have == null || have <= 0) {
            return false;
        }
        if (have == 1) {
            bag.remove(ammo);
            if (bag.isEmpty()) {
                LOGICAL.remove(player);
            }
        } else {
            bag.put(ammo, have - 1);
        }
        return true;
    }

    public static boolean tryConsumeFromServerPlayer(UUID playerId, SlimefunItemId ammo) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return false;
        }
        ServerPlayer player = server.getPlayerList().getPlayer(playerId);
        if (player == null) {
            return false;
        }
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (LogicalItemStackBridge.fromItemStack(stack).slimefunId().filter(ammo::equals).isPresent()) {
                stack.shrink(1);
                if (stack.isEmpty()) {
                    player.getInventory().setItem(i, ItemStack.EMPTY);
                }
                return true;
            }
        }
        return false;
    }
}