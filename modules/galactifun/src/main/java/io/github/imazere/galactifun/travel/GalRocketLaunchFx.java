package io.github.imazere.galactifun.travel;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Rideable pad rocket entity (armor-stand mount with rocket model) before delayed teleport. */
public final class GalRocketLaunchFx {
    private GalRocketLaunchFx() {}

    public static void beginLaunchSequence(
            ServerPlayer player,
            ServerLevel level,
            int x,
            int y,
            int z,
            GalRocketLaunch launch,
            SlimefunItemId rocketId) {
        double px = x + 0.5;
        double py = y + 1.0;
        double pz = z + 0.5;
        ItemStack rocket =
                LogicalItemStackBridge.toItemStack(
                        io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(rocketId, 1));

        ArmorStand rocketEntity = new ArmorStand(EntityTypes.ARMOR_STAND, level);
        rocketEntity.snapTo(px, py, pz, player.getYRot(), 0);
        rocketEntity.setNoGravity(true);
        rocketEntity.setNoBasePlate(true);
        rocketEntity.setShowArms(false);
        rocketEntity.setInvisible(true);
        rocketEntity.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, rocket);
        level.addFreshEntity(rocketEntity);
        player.startRiding(rocketEntity, true, true);

        GalRocketLaunchSessions.schedule(player, launch, rocketId, rocketEntity, rocketEntity, true);
    }
}