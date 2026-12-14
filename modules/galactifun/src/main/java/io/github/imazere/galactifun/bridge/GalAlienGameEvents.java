package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Minimal alien drop source for munpowder until full alien roster lands (PR3). */
@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalAlienGameEvents {
    private static final String MUTANT_TAG = "galactifun_mutant_creeper";

    private GalAlienGameEvents() {}

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Creeper creeper)) {
            return;
        }
        if (!creeper.getPersistentData().getBoolean(MUTANT_TAG).orElse(false)) {
            return;
        }
        ItemStack drop = LogicalItemStackBridge.toItemStack(
                LogicalItemStack.of(Materials.MUNPOWDER, Materials.MUNPOWDER.toString(), 2));
        if (!drop.isEmpty() && event.getEntity().level() instanceof ServerLevel level) {
            event.getEntity().spawnAtLocation(level, drop);
        }
    }
}