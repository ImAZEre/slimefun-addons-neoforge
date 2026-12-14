package io.github.imazere.galactifun.travel;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Brief placed-rocket marker at the launch pad (upstream launch animation placeholder). */
public final class GalRocketLaunchFx {
    private GalRocketLaunchFx() {}

    public static void spawnPadRocket(ServerLevel level, int x, int y, int z, SlimefunItemId rocketId) {
        ArmorStand stand = new ArmorStand(EntityTypes.ARMOR_STAND, level);
        stand.snapTo(x + 0.5, y + 1.0, z + 0.5, 0, 0);
        stand.setInvisible(true);
        stand.setNoGravity(true);
        stand.setShowArms(false);
        ItemStack rocket = LogicalItemStackBridge.toItemStack(
                io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(rocketId, 1));
        stand.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, rocket);
        level.addFreshEntity(stand);
        level.getServer().execute(stand::discard);
    }
}