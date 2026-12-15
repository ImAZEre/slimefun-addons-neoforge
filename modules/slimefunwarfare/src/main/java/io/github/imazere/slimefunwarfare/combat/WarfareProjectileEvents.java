package io.github.imazere.slimefunwarfare.combat;

import java.util.Optional;
import java.util.UUID;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.gameplay.WarfareNuclearBomb;

/**
 * In-world gun / explosive use → {@link WarfareProjectileBridge} with ammo, cooldown, and energy debit.
 */
@EventBusSubscriber(modid = SlimefunWarfare.MOD_ID)
public final class WarfareProjectileEvents {
    private WarfareProjectileEvents() {}

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        Optional<SlimefunItemId> held =
                LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        if (held.isEmpty()) {
            return;
        }
        SlimefunItemId itemId = held.get();
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        GuideIndex guide = Slimefun.api().guide();
        boolean handled = false;
        if (GunsCompat.isGun(itemId)) {
            handled = WarfareGunFire.fireNeoForge(guide, Slimefun.api(), player.getUUID(), itemId, level, player);
        } else if (WarfareThrowableFire.isThrowable(itemId)) {
            if (io.github.imazere.slimefunwarfare.items.Explosives.NUCLEAR_BOMB.equals(itemId)) {
                WarfareNuclearBomb.markDetonationPathWired();
            }
            handled =
                    WarfareThrowableFire.launchNeoForge(
                            guide, Slimefun.api(), player.getUUID(), itemId, level, player);
        }
        if (!handled) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
    }

    /** Avoid importing {@link io.github.imazere.slimefunwarfare.items.Guns} circularly in event fan-out tests. */
    private static final class GunsCompat {
        private GunsCompat() {}

        static boolean isGun(SlimefunItemId id) {
            return io.github.imazere.slimefunwarfare.items.Guns.allFillable().contains(id);
        }
    }
}