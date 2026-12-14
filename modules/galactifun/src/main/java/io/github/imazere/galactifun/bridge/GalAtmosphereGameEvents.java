package io.github.imazere.galactifun.bridge;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.atmosphere.GalAtmosphereLogic;
import io.github.imazere.galactifun.atmosphere.GalSuitStat;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.tools.GalToolBehaviors;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalAtmosphereGameEvents {
    private static int tickCounter;
    private GalAtmosphereGameEvents() {}

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null || event.getServer() == null) {
            return;
        }
        if (++tickCounter % 20 != 0) {
            return;
        }
        for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) {
                continue;
            }
            GalPlanet planet =
                    GalUniverse.byDimension(player.level().dimension()).orElse(GalUniverse.EARTH);
            refreshSuitStats(runtime, player);
            String dimensionId = player.level().dimension().identifier().toString();
            net.minecraft.core.BlockPos pos = player.blockPosition();
            boolean sealed =
                    runtime.protection().isOxygenBlock(dimensionId, pos)
                            || runtime.sealedAreas().isSealed(dimensionId, pos);
            GalAtmosphereLogic.TickResult result =
                    GalAtmosphereLogic.tickPlanet(
                            planet,
                            runtime.suits(),
                            runtime.protection(),
                            dimensionId,
                            pos,
                            player.getUUID(),
                            sealed,
                            20);
            if (result.damage() > 0) {
                player.hurt(player.damageSources().magic(), (float) result.damage());
            }
            if (result.suffocating()) {
                GalToolBehaviors.SUIT_OXYGEN_TICKS.incrementAndGet();
            }
        }
    }

    private static void refreshSuitStats(GalactifunRuntime runtime, ServerPlayer player) {
        int heat = 0;
        int cold = 0;
        int rad = 0;
        if (wearing(player, RocketsAndSuits.SPACE_SUIT_HELMET.path())) {
            heat += 1;
            cold += 1;
            rad += 1;
        }
        if (wearing(player, RocketsAndSuits.SPACE_SUIT_CHEST.path())) {
            heat += 2;
            cold += 2;
            rad += 2;
        }
        if (wearing(player, RocketsAndSuits.SPACE_SUIT_PANTS.path())) {
            heat += 1;
            cold += 1;
        }
        if (wearing(player, RocketsAndSuits.SPACE_SUIT_BOOTS.path())) {
            cold += 1;
        }
        var suits = runtime.suits();
        var id = player.getUUID();
        suits.setProtection(id, GalSuitStat.HEAT, heat);
        suits.setProtection(id, GalSuitStat.COLD, cold);
        suits.setProtection(id, GalSuitStat.RADIATION, rad);
    }

    private static boolean wearing(ServerPlayer player, String slimefunPath) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (!slot.isArmor()) {
                continue;
            }
            ItemStack stack = player.getItemBySlot(slot);
            if (LogicalItemStackBridge.fromItemStack(stack).slimefunId().filter(id -> id.path().equals(slimefunPath)).isPresent()) {
                return true;
            }
        }
        return false;
    }
}