package io.github.imazere.galactifun.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.universe.GalAtmosphericEffect;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;

/** Subset of upstream {@code WorldManager} planet rules (water buckets, orbit void, Enceladus mobs). */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalWorldManagerGameEvents {
    private GalWorldManagerGameEvents() {}

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        var planet = GalUniverse.byDimension(event.getLevel().dimension());
        if (planet.isEmpty() || planet.get().id().equals(GalUniverse.EARTH_ID)) {
            return;
        }
        var stack = event.getItemStack();
        if (!stack.is(Items.WATER_BUCKET) && !stack.is(Items.LAVA_BUCKET)) {
            return;
        }
        var atmo = planet.get().atmosphere();
        int cold = atmo.effectLevel(GalAtmosphericEffect.COLD);
        int heat = atmo.effectLevel(GalAtmosphericEffect.HEAT);
        BlockPos pos = event.getPos().relative(event.getFace());
        if (cold > 1 && stack.is(Items.WATER_BUCKET)) {
            event.setCanceled(true);
            event.getLevel().setBlockAndUpdate(pos, Blocks.ICE.defaultBlockState());
            if (!player.getAbilities().instabuild) {
                player.setItemInHand(event.getHand(), Items.BUCKET.getDefaultInstance());
            }
        } else if (heat > 1 && stack.is(Items.WATER_BUCKET)) {
            event.setCanceled(true);
        } else if (stack.is(Items.WATER_BUCKET)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (player.getY() > player.level().getMaxY() - 4) {
            return;
        }
        var planet = GalUniverse.byDimension(player.level().dimension());
        if (planet.isEmpty() || !"earth_orbit".equals(planet.get().id())) {
            return;
        }
        if (player.getY() < player.level().getMinY() + 8) {
            GalPlanet parent = GalUniverse.EARTH;
            ServerLevel earth =
                    player.level().getServer().getLevel(parent.dimension());
            if (earth != null) {
                player.teleportTo(
                        earth,
                        0.5,
                        earth.getMaxY() - 16,
                        0.5,
                        java.util.Set.of(),
                        player.getYRot(),
                        player.getXRot(),
                        false);
            }
        }
    }
}