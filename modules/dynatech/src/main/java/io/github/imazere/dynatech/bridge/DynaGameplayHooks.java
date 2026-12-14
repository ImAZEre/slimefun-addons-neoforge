package io.github.imazere.dynatech.bridge;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.machines.AreaEffectLogic;
import io.github.imazere.dynatech.machines.DynaAreaEffectHooks;
import io.github.imazere.dynatech.machines.DynaPlayerChargeHooks;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.RechargeableItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.registry.ModDataComponents;

/** NeoForge actors for DynaTech area machines and wireless player charging. */
@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaGameplayHooks {
    private DynaGameplayHooks() {}

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        DynaAreaEffectHooks.install(DynaGameplayHooks::applyArea);
        DynaPlayerChargeHooks.install(DynaGameplayHooks::chargePlayers);
    }

    static int applyArea(AreaEffectLogic.Kind kind, MachineLocation origin, int radius, BlockMenu menu) {
        ServerLevel level = resolveLevel(origin);
        if (level == null) {
            return 0;
        }
        BlockPos center = blockPos(origin);
        AABB box = new AABB(center).inflate(radius);
        return switch (kind) {
            case WEATHER -> 0;
            case ANTIGRAVITY -> enableFlight(level, box);
            case POTION_SPRINKLER -> sprinkle(level, box, menu);
            case BARBED_WIRE -> pushHostiles(level, center, box);
            case EXTERNAL_HEATER -> meltSnow(level, box);
        };
    }

    private static int enableFlight(ServerLevel level, AABB box) {
        int count = 0;
        for (Player player : level.getEntitiesOfClass(Player.class, box, Player::isAlive)) {
            if (!player.getAbilities().mayfly) {
                player.getAbilities().mayfly = true;
                player.onUpdateAbilities();
                count++;
            }
        }
        return count;
    }

    private static int sprinkle(ServerLevel level, AABB box, BlockMenu menu) {
        if (menu == null) {
            return 0;
        }
        LogicalItemStack catalyst = menu.get(13);
        if (catalyst.isEmpty()) {
            return 0;
        }
        MobEffectInstance effect = potionEffect(catalyst);
        if (effect == null) {
            return 0;
        }
        int count = 0;
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, box, LivingEntity::isAlive)) {
            entity.addEffect(effect);
            count++;
        }
        return count;
    }

    private static MobEffectInstance potionEffect(LogicalItemStack stack) {
        return stack
                .vanillaItemId()
                .map(
                        id ->
                                switch (id) {
                                    case "minecraft:potion", "minecraft:splash_potion", "minecraft:lingering_potion" ->
                                            new MobEffectInstance(MobEffects.REGENERATION, 200, 0);
                                    default -> null;
                                })
                .orElse(null);
    }

    private static int pushHostiles(ServerLevel level, BlockPos center, AABB box) {
        int count = 0;
        Vec3 origin = Vec3.atCenterOf(center);
        for (Monster hostile : level.getEntitiesOfClass(Monster.class, box, LivingEntity::isAlive)) {
            Vec3 push = origin.subtract(hostile.position()).normalize().scale(1.2);
            hostile.push(push.x, push.y, push.z);
            count++;
        }
        return count;
    }

    private static int meltSnow(ServerLevel level, AABB box) {
        int[] melted = {0};
        BlockPos.betweenClosedStream(
                        BlockPos.containing(box.minX, box.minY, box.minZ),
                        BlockPos.containing(box.maxX, box.maxY, box.maxZ))
                .forEach(
                        pos -> {
                            var state = level.getBlockState(pos);
                            if (state.is(net.minecraft.world.level.block.Blocks.SNOW)
                                    || state.is(net.minecraft.world.level.block.Blocks.SNOW_BLOCK)
                                    || state.is(net.minecraft.world.level.block.Blocks.ICE)) {
                                level.removeBlock(pos, false);
                                melted[0]++;
                            }
                        });
        return melted[0];
    }

    static long chargePlayers(MachineLocation origin, int radius, long joulesPerTarget) {
        ServerLevel level = resolveLevel(origin);
        if (level == null) {
            return 0L;
        }
        AABB box = new AABB(blockPos(origin)).inflate(radius);
        long applied = 0L;
        for (Player player : level.getEntitiesOfClass(Player.class, box, Player::isAlive)) {
            for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
                var stack = player.getInventory().getItem(slot);
                if (stack.isEmpty()) {
                    continue;
                }
                LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(stack);
                SlimefunItemId id = logical.slimefunId().orElse(null);
                if (id == null || !RechargeableItems.isRechargeable(id)) {
                    continue;
                }
                float capacity = (float) RechargeableItems.capacity(id).orElse(0);
                Float stored = stack.get(ModDataComponents.ITEM_CHARGE.get());
                float current = stored == null ? 0f : stored;
                if (current >= capacity) {
                    continue;
                }
                float next = Math.min(capacity, current + joulesPerTarget);
                stack.set(ModDataComponents.ITEM_CHARGE.get(), next);
                applied += (long) (next - current);
                break;
            }
        }
        return applied;
    }

    private static ServerLevel resolveLevel(MachineLocation origin) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        String dim = origin.dimension().orElse("minecraft:overworld");
        for (ServerLevel level : server.getAllLevels()) {
            if (level.dimension().identifier().toString().equals(dim)) {
                return level;
            }
        }
        return server.overworld();
    }

    private static BlockPos blockPos(MachineLocation origin) {
        return new BlockPos(origin.x().orElse(0), origin.y().orElse(64), origin.z().orElse(0));
    }
}