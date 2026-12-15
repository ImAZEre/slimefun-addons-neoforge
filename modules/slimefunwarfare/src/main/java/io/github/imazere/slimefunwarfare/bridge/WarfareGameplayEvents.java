package io.github.imazere.slimefunwarfare.bridge;

import java.util.Optional;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.bridge.PowerSuitArmorSync;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitGeneratorRuntime;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitRuntime;
import io.github.imazere.slimefunwarfare.gameplay.RadioRuntime;
import io.github.imazere.slimefunwarfare.items.PowerSuits;

@EventBusSubscriber(modid = SlimefunWarfare.MOD_ID)
public final class WarfareGameplayEvents {
    private WarfareGameplayEvents() {}

    @SubscribeEvent
    public static void onChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();
        Optional<ItemStack> radio = findRadio(player);
        if (radio.isEmpty()) {
            return;
        }
        if (RadioRuntime.encryptionKey(player.getUUID()) == null) {
            return;
        }
        if (event.getMessage().getString().startsWith("!")) {
            RadioRuntime.trySendRadioChat(player.getUUID(), event.getMessage().getString().substring(1));
        }
    }

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (event.getEntity().level().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (event.getSlot().getType() != EquipmentSlot.Type.HUMANOID_ARMOR) {
            return;
        }
        PowerSuitArmorSync.onEquipmentChange(player, event.getSlot(), event.getFrom(), event.getTo());
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        boolean generator = carriesGenerator(player);
        boolean suit = PowerSuitRuntime.isSuitPieceWorn(player.getUUID());
        PowerSuitGeneratorRuntime.tickPlayer(player.getUUID(), generator, suit);
    }

    private static Optional<ItemStack> findRadio(ServerPlayer player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (LogicalItemStackBridge.fromItemStack(stack)
                    .slimefunId()
                    .filter(id -> id.equals(io.github.imazere.slimefunwarfare.items.Components.RADIO))
                    .isPresent()) {
                return Optional.of(stack);
            }
        }
        return Optional.empty();
    }

    private static boolean carriesGenerator(ServerPlayer player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (LogicalItemStackBridge.fromItemStack(stack)
                    .slimefunId()
                    .filter(PowerSuitGeneratorRuntime::isGeneratorItem)
                    .isPresent()) {
                return true;
            }
        }
        return false;
    }
}