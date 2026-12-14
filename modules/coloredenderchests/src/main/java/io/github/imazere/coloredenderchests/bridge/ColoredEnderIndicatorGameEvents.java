package io.github.imazere.coloredenderchests.bridge;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** Wool armor-stand indicators above colored ender chests (upstream color triplet preview). */
@EventBusSubscriber(modid = ColoredEnderChests.MOD_ID)
public final class ColoredEnderIndicatorGameEvents {
    private static final Map<String, UUID[]> INDICATORS = new ConcurrentHashMap<>();

    private ColoredEnderIndicatorGameEvents() {}

    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        Level level = event.getLevel();
        BlockEntity be = level.getBlockEntity(event.getPos());
        if (!(be instanceof MachineBlockEntity machine)) {
            return;
        }
        SlimefunItemId id = machine.slimefunId();
        Optional<int[]> rgb = parseRgb(id);
        if (rgb.isEmpty()) {
            return;
        }
        syncIndicators((ServerLevel) level, event.getPos(), rgb.get(), id);
    }

    static Optional<int[]> parseRgb(SlimefunItemId id) {
        String path = id.path();
        if (path.equals(Machines.WHITE_ENDER_CHEST.path())) {
            return Optional.of(new int[] {0, 0, 0});
        }
        if (path.equals(Machines.RED_ENDER_CHEST.path())) {
            return Optional.of(new int[] {14, 14, 14});
        }
        if (path.equals(Machines.BLUE_ENDER_CHEST.path())) {
            return Optional.of(new int[] {11, 11, 11});
        }
        if (path.equals(Machines.GREEN_ENDER_CHEST.path())) {
            return Optional.of(new int[] {13, 13, 13});
        }
        if (path.startsWith("colored_ender_chest_small_")
                || path.startsWith("colored_ender_chest_big_")) {
            String suffix;
            if (path.startsWith("colored_ender_chest_small_")) {
                suffix = path.substring("colored_ender_chest_small_".length());
            } else {
                suffix = path.substring("colored_ender_chest_big_".length());
            }
            String[] parts = suffix.split("_");
            if (parts.length != 3) {
                return Optional.empty();
            }
            try {
                return Optional.of(
                        new int[] {
                            Integer.parseInt(parts[0]),
                            Integer.parseInt(parts[1]),
                            Integer.parseInt(parts[2])
                        });
            } catch (NumberFormatException ignored) {
                return Optional.empty();
            }
        }
        return Optional.empty();
    }

    private static void syncIndicators(
            ServerLevel level, BlockPos pos, int[] rgb, SlimefunItemId chestId) {
        String key =
                level.dimension().identifier()
                        + "@"
                        + pos.getX()
                        + ","
                        + pos.getY()
                        + ","
                        + pos.getZ()
                        + "#"
                        + chestId;
        UUID[] existing = INDICATORS.get(key);
        if (existing != null && existing.length == 3 && allPresent(level, existing)) {
            return;
        }
        discardIndicators(level, existing);

        UUID[] ids = new UUID[3];
        double baseX = pos.getX() + 0.5;
        double y = pos.getY() + 1.25;
        double baseZ = pos.getZ() + 0.5;
        for (int i = 0; i < 3; i++) {
            ArmorStand stand = new ArmorStand(EntityTypes.ARMOR_STAND, level);
            stand.setInvisible(true);
            stand.setNoGravity(true);
            ItemStack wool = woolStack(rgb[i]);
            stand.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, wool);
            double offset = (i - 1) * 0.35;
            stand.snapTo(baseX + offset, y, baseZ, 0, 0);
            level.addFreshEntity(stand);
            ids[i] = stand.getUUID();
        }
        INDICATORS.put(key, ids);
    }

    private static boolean allPresent(ServerLevel level, UUID[] ids) {
        for (UUID id : ids) {
            if (id == null || level.getEntity(id) == null) {
                return false;
            }
        }
        return true;
    }

    private static void discardIndicators(ServerLevel level, UUID[] ids) {
        if (ids == null) {
            return;
        }
        for (UUID id : ids) {
            if (id == null) {
                continue;
            }
            Entity entity = level.getEntity(id);
            if (entity != null) {
                entity.discard();
            }
        }
    }

    private static ItemStack woolStack(int colorIndex) {
        if (colorIndex < 0 || colorIndex >= UpstreamColoredChests.WOOL_IDS.length) {
            return ItemStack.EMPTY;
        }
        Identifier woolId = Identifier.parse(UpstreamColoredChests.WOOL_IDS[colorIndex]);
        return BuiltInRegistries.ITEM.getOptional(woolId)
                .map(ItemStack::new)
                .orElse(ItemStack.EMPTY);
    }
}