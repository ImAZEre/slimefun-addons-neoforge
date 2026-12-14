package io.github.imazere.galactifun.travel;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Finishes rocket travel after the pad launch animation. */
public final class GalRocketLaunchExecutor {
    private GalRocketLaunchExecutor() {}

    public static void completeLaunch(
            ServerPlayer player,
            GalRocketLaunch launch,
            SlimefunItemId rocketId,
            boolean consumeHeldRocket) {
        var server = player.level().getServer();
        if (server == null) {
            return;
        }
        ServerLevel targetLevel = server.getLevel(launch.destination().dimension());
        if (targetLevel == null) {
            return;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        int cargoSlots =
                GalRocketProfile.forRocket(rocketId)
                        .map(GalRocketProfile::storageCapacity)
                        .orElse(0);
        if (cargoSlots > 0) {
            runtime.rocketCargo()
                    .stash(player.getUUID(), GalRocketCargo.collect(player, cargoSlots, rocketId));
        }
        GalLandingPositions.Landing landing =
                GalLandingPositions.resolve(
                        targetLevel, launch.destination().dimension().identifier().toString());
        player.teleportTo(
                targetLevel,
                landing.feet().getX() + 0.5,
                landing.feet().getY(),
                landing.feet().getZ() + 0.5,
                java.util.Set.of(),
                player.getYRot(),
                player.getXRot(),
                false);
        if (landing.viaHatch()) {
            player.sendSystemMessage(Component.literal("Landing hatch secured. Welcome."));
            GalLandingHatchFx.pulseOpen(targetLevel, landing.hatchBase());
        } else {
            player.sendSystemMessage(Component.literal("Touchdown at surface coordinates."));
        }
        for (var cargo : runtime.rocketCargo().take(player.getUUID())) {
            ItemStack stack = LogicalItemStackBridge.toItemStack(cargo);
            if (!stack.isEmpty() && !player.getInventory().add(stack)) {
                targetLevel.addFreshEntity(
                        new ItemEntity(targetLevel, player.getX(), player.getY(), player.getZ(), stack));
            }
        }
        if (consumeHeldRocket) {
            ItemStack held = player.getMainHandItem();
            if (!held.isEmpty()) {
                held.shrink(1);
            }
        }
        ItemStack landed =
                LogicalItemStackBridge.toItemStack(
                        io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(rocketId, 1));
        if (!landed.isEmpty() && !player.getInventory().add(landed)) {
            targetLevel.addFreshEntity(
                    new ItemEntity(targetLevel, player.getX(), player.getY(), player.getZ(), landed));
        }
    }
}