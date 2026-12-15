package io.github.imazere.geneticchickengineering.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.Prediction;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.geneticchickengineering.chicken.GceChickenCodec;
import io.github.imazere.geneticchickengineering.chicken.GceChickenEntityGenetics;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.geneticchickengineering.tools.GceItemBehaviors;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** NeoForge bridge: chicken net capture + pocket chicken release with genetics round-trip. */
public final class GceGameplayHooks {
    private GceGameplayHooks() {}

    public static void register() {
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.register(GceGameplayHooks.class);
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof LivingEntity living)) {
            return;
        }
        if (!BuiltInRegistries.ENTITY_TYPE.getKey(living.getType())
                .toString()
                .equals("minecraft:chicken")) {
            return;
        }
        Player player = event.getEntity();
        ItemStack held = player.getItemInHand(event.getHand());
        LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(held);
        if (logical.slimefunId().filter(UpstreamGce.CHICKEN_NET::equals).isEmpty()) {
            return;
        }
        event.setCanceled(true);
        LogicalItemStack pocket = GceChickenEntityGenetics.pocketFromEntity(living);
        living.discard();
        ItemStack drop = LogicalItemStackBridge.toItemStack(pocket);
        if (!drop.isEmpty()) {
            player.drop(drop, false, Prediction.PREDICTED);
        }
    }

    @SubscribeEvent
    public static void onReleasePocketChicken(PlayerInteractEvent.RightClickBlock event) {
        ItemStack held = event.getItemStack();
        if (held.isEmpty()) {
            return;
        }
        LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(held);
        if (logical.slimefunId().filter(UpstreamGce.POCKET_CHICKEN::equals).isEmpty()) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        event.setCanceled(true);
        GceChickenCodec.State state = GceChickenCodec.read(logical);
        BlockPos place = event.getPos().relative(event.getFace());
        EntityType<?> type =
                BuiltInRegistries.ENTITY_TYPE.getValue(
                        net.minecraft.resources.Identifier.parse("minecraft:chicken"));
        if (type == null) {
            return;
        }
        LivingEntity spawned =
                (LivingEntity)
                        type.create(level, net.minecraft.world.entity.EntitySpawnReason.SPAWN_ITEM_USE);
        if (spawned == null) {
            return;
        }
        spawned.setPos(place.getX() + 0.5d, place.getY(), place.getZ() + 0.5d);
        GceChickenEntityGenetics.applyToEntity(spawned, state);
        level.addFreshEntity(spawned);
        if (!event.getEntity().isCreative()) {
            held.shrink(1);
        }
        GceItemBehaviors.CHICKEN_SPAWNS.incrementAndGet();
    }
}