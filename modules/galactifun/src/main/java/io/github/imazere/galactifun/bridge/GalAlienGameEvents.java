package io.github.imazere.galactifun.bridge;

import java.util.concurrent.ThreadLocalRandom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.world.GalAlienCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalAlienGameEvents {
    private GalAlienGameEvents() {}

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Mob mob) || !(mob.level() instanceof ServerLevel level)) {
            return;
        }
        String alienId = mob.getPersistentData().getString(GalAlienCatalog.TAG).orElse(null);
        if (alienId == null) {
            return;
        }
        GalAlienCatalog.byId(alienId)
                .ifPresent(
                        alien -> {
                            for (GalAlienCatalog.Drop drop : alien.drops()) {
                                int count =
                                        ThreadLocalRandom.current()
                                                .nextInt(drop.min(), drop.max() + 1);
                                if (count <= 0) {
                                    continue;
                                }
                                ItemStack stack =
                                        LogicalItemStackBridge.toItemStack(
                                                LogicalItemStack.of(
                                                        drop.item(), drop.item().toString(), count));
                                if (!stack.isEmpty()) {
                                    level.addFreshEntity(
                                            new net.minecraft.world.entity.item.ItemEntity(
                                                    level, mob.getX(), mob.getY(), mob.getZ(), stack));
                                }
                            }
                        });
    }

    public static void markAlien(Mob mob, String alienId) {
        mob.getPersistentData().putString(GalAlienCatalog.TAG, alienId);
    }
}