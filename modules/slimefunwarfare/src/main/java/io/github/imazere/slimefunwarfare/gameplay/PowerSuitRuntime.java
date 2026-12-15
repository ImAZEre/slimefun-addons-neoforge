package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.machines.ModuleManipulatorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;

public final class PowerSuitRuntime {
    /** Stable key for a live {@link BlockMenu} instance (registry does not expose location on menu). */
    public record SuitBinding(int menuIdentity, int suitSlot) {
        public static SuitBinding of(BlockMenu menu, int suitSlot) {
            return new SuitBinding(System.identityHashCode(menu), suitSlot);
        }
    }

    private record WornPiece(UUID playerId, SuitBinding binding, SlimefunItemId piece) {}

    private static final Map<SuitBinding, Set<SlimefunItemId>> INSTALLED = new ConcurrentHashMap<>();
    private static final Map<UUID, WornPiece> WORN = new ConcurrentHashMap<>();

    private static volatile boolean manipulatorBlockRegistered;
    private static volatile boolean armorEquipBridgeWired;

    private PowerSuitRuntime() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(
                Machines.MODULE_MANIPULATOR,
                ctx -> {
                    manipulatorBlockRegistered = true;
                    return false;
                });
        listeners.onItemUse(PowerSuits.POWER_SUIT_HELMET, ctx -> false);
    }

    public static SuitBinding bindingForEquippedPiece(io.github.imazere.slimefun.api.inventory.LogicalItemStack suit) {
        int pieceHash =
                suit.slimefunId().map(id -> id.path().hashCode()).orElse(0);
        return new SuitBinding(System.identityHashCode(suit), pieceHash);
    }

    public static void duplicateModules(SuitBinding from, SuitBinding to) {
        if (from == null || to == null || from.equals(to)) {
            return;
        }
        Set<SlimefunItemId> modules = INSTALLED.get(from);
        if (modules == null || modules.isEmpty()) {
            return;
        }
        INSTALLED.computeIfAbsent(to, k -> ConcurrentHashMap.newKeySet()).addAll(modules);
    }

    public static void onEquipBridgeSync(UUID player, SlimefunItemId piece, SuitBinding binding) {
        armorEquipBridgeWired = true;
        WORN.put(player, new WornPiece(player, binding, piece));
        PowerSuitEffects.refreshWorn(player, piece, binding, true);
    }

    public static void onEquipBridgeClear(UUID player) {
        armorEquipBridgeWired = true;
        clearWorn(player);
    }

    public static boolean isSuitPiece(SlimefunItemId id) {
        if (id == null) {
            return false;
        }
        return PowerSuits.POWER_SUIT_HELMET.equals(id)
                || PowerSuits.POWER_SUIT_CHESTPLATE.equals(id)
                || PowerSuits.POWER_SUIT_LEGGINGS.equals(id)
                || PowerSuits.POWER_SUIT_BOOTS.equals(id);
    }

    public static boolean installModuleOnBinding(
            SuitBinding binding, SlimefunItemId suitPiece, SlimefunItemId module) {
        Objects.requireNonNull(binding, "binding");
        if (!isSuitPiece(suitPiece) || !PowerSuitModules.isModule(module)) {
            return false;
        }
        INSTALLED.computeIfAbsent(binding, k -> ConcurrentHashMap.newKeySet()).add(module);
        return true;
    }

    public static boolean uninstallOneModule(SuitBinding binding, SlimefunItemId restoreCase) {
        Set<SlimefunItemId> modules = INSTALLED.get(binding);
        if (modules == null || modules.isEmpty()) {
            return false;
        }
        SlimefunItemId removed = modules.iterator().next();
        modules.remove(removed);
        if (modules.isEmpty()) {
            INSTALLED.remove(binding);
        }
        return PowerSuits.MODULE_CASE.equals(restoreCase);
    }

    public static Set<SlimefunItemId> installedModules(SuitBinding binding) {
        Set<SlimefunItemId> modules = INSTALLED.get(binding);
        return modules == null ? Set.of() : Set.copyOf(modules);
    }

    public static void markWorn(UUID player, SlimefunItemId piece, SuitBinding binding) {
        WORN.put(player, new WornPiece(player, binding, piece));
        PowerSuitEffects.refreshWorn(player, piece, binding, false);
    }

    public static void clearWorn(UUID player) {
        WORN.remove(player);
        PowerSuitEffects.refreshWorn(player, null, null, false);
    }

    public static boolean isSuitPieceWorn(UUID player) {
        return player != null && WORN.containsKey(player);
    }

    public static boolean moduleInstallWired(SlimefunApi api) {
        return ModuleManipulatorLogic.menuProductionWired()
                && api.menus().hook(Machines.MODULE_MANIPULATOR).isPresent();
    }

    public static boolean manipulatorRegistered(SlimefunApi api) {
        return moduleInstallWired(api);
    }

    public static boolean suitEnergyRegistered(SlimefunApi api) {
        return armorEquipBridgeWired;
    }

    public static boolean armorEquipProductionWired() {
        return armorEquipBridgeWired;
    }

    /** @deprecated use {@link #moduleInstallWired(SlimefunApi)} */
    @Deprecated
    public static boolean installModule(SlimefunItemId suitPiece, SlimefunItemId module) {
        return installModuleOnBinding(new SuitBinding(0, 0), suitPiece, module);
    }
}