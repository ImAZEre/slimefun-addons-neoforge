package io.github.imazere.supreme.bridge;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.gameplay.SupremeMobCollectionRuntime;
import io.github.imazere.supreme.gameplay.SupremeMobKillMapping;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Survival mobtech samples via collector tools on mob kills (not item-use stubs). */
@EventBusSubscriber(modid = Supreme.MOD_ID)
public final class SupremeMobCollectionGameEvents {
    private SupremeMobCollectionGameEvents() {}

    @SubscribeEvent
    public static void onMobKill(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel)) {
            return;
        }
        if (entity instanceof ServerPlayer) {
            return;
        }
        LivingEntity killer = event.getSource().getEntity() instanceof LivingEntity le ? le : null;
        if (killer == null) {
            return;
        }
        if (killer instanceof ServerPlayer player && player.gameMode.getGameModeForPlayer() != GameType.SURVIVAL) {
            return;
        }
        SlimefunItemId held =
                LogicalItemStackBridge.fromItemStack(killer.getMainHandItem()).slimefunId().orElse(null);
        if (held == null) {
            return;
        }
        String kind = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString();
        enqueueValidatedKill(kind, held);
    }

    /** Shared survival enqueue used by {@link #onMobKill} and parity harness delivery. */
    public static void enqueueValidatedKill(String entityKind, SlimefunItemId heldTool) {
        collectFromKill(entityKind, heldTool);
    }

  /** Production entry: collector tool + exact entity type id → pending mobtech sample. */
  public static void collectFromKill(String entityKind, SlimefunItemId heldTool) {
      SupremeMobKillMapping.mobTechForKill(entityKind, heldTool)
              .ifPresent(SupremeMobCollectionRuntime::enqueueMobSample);
  }
}