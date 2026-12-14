package io.github.imazere.galactifun.travel;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;

/** Paired stargate addresses (upstream dial / activate between controllers). */
public final class GalStargateNetwork {
    public record Endpoint(String dimensionId, BlockPos controllerPos, boolean active) {}

    private final ConcurrentHashMap<String, List<Endpoint>> endpoints = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<UUID, String> playerAddress = new ConcurrentHashMap<>();
    private final Set<String> lockedPortals = ConcurrentHashMap.newKeySet();
    private final ConcurrentHashMap<String, String> destinationByAddress = new ConcurrentHashMap<>();

    public void cycleAddress(UUID playerId) {
        List<String> keys = new ArrayList<>(endpoints.keySet());
        if (keys.isEmpty()) {
            playerAddress.put(playerId, "1");
            return;
        }
        String current = playerAddress.getOrDefault(playerId, keys.getFirst());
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

    public void setDestination(String fromAddress, String destAddress) {
        destinationByAddress.put(fromAddress, destAddress);
    }

    public Optional<String> destination(String fromAddress) {
        return Optional.ofNullable(destinationByAddress.get(fromAddress));
    }

    public void lockPortals(String dimensionId, Iterable<BlockPos> positions, boolean lock) {
        for (BlockPos pos : positions) {
            String key = dimensionId + "@" + pos.getX() + "," + pos.getY() + "," + pos.getZ();
            if (lock) {
                lockedPortals.add(key);
            } else {
                lockedPortals.remove(key);
            }
        }
    }

    public boolean isLocked(String dimensionId, BlockPos pos) {
        return lockedPortals.contains(
                dimensionId + "@" + pos.getX() + "," + pos.getY() + "," + pos.getZ());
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