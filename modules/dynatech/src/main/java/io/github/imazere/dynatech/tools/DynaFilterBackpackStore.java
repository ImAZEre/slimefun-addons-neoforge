package io.github.imazere.dynatech.tools;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/** 9-slot filter backpack (upstream {@code InventoryFilter} / SlimefunBackpack). */
public final class DynaFilterBackpackStore {
    private static final BlockMenuPreset PRESET =
            BlockMenuPreset.builder(Tools.INVENTORY_FILTER)
                    .title("Inventory Filter")
                    .rows(1)
                    .build();

    private final Map<UUID, BlockMenu> menus = new LinkedHashMap<>();

    public BlockMenu openOrCreate(UUID backpackId) {
        Objects.requireNonNull(backpackId, "backpackId");
        return menus.computeIfAbsent(backpackId, id -> new BlockMenu(PRESET));
    }

    public Optional<BlockMenu> get(UUID backpackId) {
        return Optional.ofNullable(menus.get(backpackId));
    }

    public boolean wouldReject(UUID backpackId, LogicalItemStack pickup) {
        Optional<BlockMenu> menu = get(backpackId);
        if (menu.isEmpty() || pickup.isEmpty()) {
            return false;
        }
        for (int i = 0; i < menu.get().size(); i++) {
            LogicalItemStack filter = menu.get().get(i);
            if (filter.isEmpty()) {
                continue;
            }
            if (filter.sameItem(pickup)) {
                return true;
            }
        }
        return false;
    }

}