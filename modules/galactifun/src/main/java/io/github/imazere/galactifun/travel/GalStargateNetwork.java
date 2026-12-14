package io.github.imazere.galactifun.travel;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;

/** Paired stargate addresses (upstream dial / activate between controllers). */
public final class GalStargateNetwork {
    public record Endpoint(String dimensionId, BlockPos controllerPos, boolean active) {}

    private final ConcurrentHashMap<String, List<Endpoint>> endpoints = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<UUID, String> playerAddress = new ConcurrentHashMap<>();

    public void cycleAddress(UUID playerId) {
        List<String> keys = new ArrayList<>(endpoints.keySet());
        if (keys.isEmpty()) {
            for (int i = 1; i <= 9; i++) {
                keys.add(Integer.toString(i));
            }
        }
        String current = playerAddress.get(playerId);
        if (current == null) {
            playerAddress.put(playerId, keys.getFirst());
            return;
        }
        int index = keys.indexOf(current);
        if (index < 0) {
            index = 0;
        } else {
            index = (index + 1) % keys.size();
        }
        playerAddress.put(playerId, keys.get(index));
    }

    public String selectedAddress(UUID playerId) {
        return playerAddress.getOrDefault(playerId, "1");
    }

    public String addressForGate(String dimensionId, BlockPos controllerPos) {
        String raw = dimensionId + "-" + controllerPos.getX() + "-" + controllerPos.getY() + "-" + controllerPos.getZ();
        return Integer.toHexString(raw.hashCode());
    }

    public void register(String address, String dimensionId, BlockPos controllerPos, boolean active) {
        List<Endpoint> list = endpoints.computeIfAbsent(address, ignored -> new ArrayList<>());
        list.removeIf(
                e ->
                        e.dimensionId().equals(dimensionId)
                                && e.controllerPos().equals(controllerPos));
        list.add(new Endpoint(dimensionId, controllerPos, active));
        if (list.size() > 8) {
            list.removeFirst();
        }
    }

    public Optional<Endpoint> travelTarget(
            String address, String fromDimension, BlockPos fromController) {
        List<Endpoint> list = endpoints.get(address);
        if (list == null) {
            return Optional.empty();
        }
        return list.stream()
                .filter(Endpoint::active)
                .filter(
                        e ->
                                !(e.dimensionId().equals(fromDimension)
                                        && e.controllerPos().equals(fromController)))
                .findFirst();
    }
}