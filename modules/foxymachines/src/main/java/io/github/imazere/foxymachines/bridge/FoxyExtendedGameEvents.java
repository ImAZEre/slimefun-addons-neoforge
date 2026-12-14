package io.github.imazere.foxymachines.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.tools.FoxyToolBehaviors;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

/** Wave-2 world FX for FoxyMachines tools still using parity counters in {@link FoxyToolBehaviors}. */
@EventBusSubscriber(modid = FoxyMachines.MOD_ID)
public final class FoxyExtendedGameEvents {
    private static final int ARMOR_TICK_INTERVAL = 40;

    private FoxyExtendedGameEvents() {}

    @SubscribeEvent
    public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        GuideIndex guide = Slimefun.api().guide();
        ServerLevel level = (ServerLevel) player.level();
        switch (id.get().path()) {
            case "poseidons_fishing_rod" -> {
                if (!guide.progress()
                        .of(player.getUUID())
                        .canAccessItem(guide.researches(), Tools.POSEIDONS_FISHING_ROD)) {
                    return;
                }
                if (player.fishing == null) {
                    FishingHook hook = new FishingHook(player, level, 0, 0);
                    level.addFreshEntity(hook);
                    player.fishing = hook;
                }
                FoxyToolBehaviors.FISHING_CASTS.incrementAndGet();
                event.setCanceled(true);
            }
            case "pixie_dust" -> {
                player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 30 * 20, 1));
                if (!player.getAbilities().instabuild) {
                    event.getItemStack().shrink(1);
                }
                FoxyToolBehaviors.CONSUMABLE_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "vile_seeds" -> {
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60 * 20, 2));
                if (!player.getAbilities().instabuild) {
                    event.getItemStack().shrink(1);
                }
                FoxyToolBehaviors.CONSUMABLE_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "unbreakable_rune" -> {
                ItemStack target = player.getOffhandItem();
                if (target.isEmpty()) {
                    return;
                }
                target.set(DataComponents.UNBREAKABLE, net.minecraft.util.Unit.INSTANCE);
                if (!player.getAbilities().instabuild) {
                    event.getItemStack().shrink(1);
                }
                FoxyToolBehaviors.RUNE_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "pixie_queen_spawn_egg" -> {
                spawnMob(level, player, "minecraft:allay");
                if (!player.getAbilities().instabuild) {
                    event.getItemStack().shrink(1);
                }
                FoxyToolBehaviors.CONSUMABLE_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "headless_horseman_spawn_egg" -> {
                spawnMob(level, player, "minecraft:skeleton_horse");
                if (!player.getAbilities().instabuild) {
                    event.getItemStack().shrink(1);
                }
                FoxyToolBehaviors.CONSUMABLE_USES.incrementAndGet();
                event.setCanceled(true);
            }
            default -> {}
        }
    }

    @SubscribeEvent
    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack held = event.getItemStack();
        Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        ServerLevel level = (ServerLevel) player.level();
        BlockPos pos = event.getPos();
        switch (id.get().path()) {
            case "fill_wand" -> {
                fillCuboid(level, pos, 2);
                FoxyToolBehaviors.WAND_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "sponge_wand" -> {
                spongeArea(level, pos, 3);
                FoxyToolBehaviors.WAND_USES.incrementAndGet();
                event.setCanceled(true);
            }
            case "position_selector" -> {
                held.set(
                        DataComponents.CUSTOM_NAME,
                        Component.literal("foxy:pos:" + pos.getX() + "," + pos.getY() + "," + pos.getZ()));
                player.sendSystemMessage(
                        Component.literal("§aPosition saved: §e" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ()));
                FoxyToolBehaviors.WAND_USES.incrementAndGet();
                event.setCanceled(true);
            }
            default -> {
                if (isChunkLoader(pos, level) && held.isEmpty()) {
                    toggleChunkLoader(level, player, pos);
                    event.setCanceled(true);
                }
            }
        }
    }

    private static void toggleChunkLoader(ServerLevel server, ServerPlayer player, BlockPos pos) {
        GuideIndex guide = Slimefun.api().guide();
        if (!guide.progress().of(player.getUUID()).canAccessItem(guide.researches(), Machines.CHUNK_LOADER)) {
            return;
        }
        int chunkX = pos.getX() >> 4;
        int chunkZ = pos.getZ() >> 4;
        boolean enable = !player.isShiftKeyDown();
        FoxyNeoForgeSetup.CHUNK_LOADER_CONTROLLER.forceChunk(server, pos, chunkX, chunkZ, enable, true);
        player.sendSystemMessage(
                Component.literal(enable ? "§aChunk loader §eenabled" : "§cChunk loader §edisabled"));
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) {
            return;
        }
        if (player.tickCount % ARMOR_TICK_INTERVAL != 0) {
            return;
        }
        boolean applied = false;
        if (wearing(player, Gear.AQUATIC_HELMET)) {
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 100, 0, true, false));
            applied = true;
        }
        if (wearing(player, Gear.RESISTANT_CHESTPLATE)) {
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 100, 0, true, false));
            applied = true;
        }
        if (wearing(player, Gear.FIERY_LEGGINGS)) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 100, 0, true, false));
            applied = true;
        }
        if (wearing(player, Gear.LIGHT_BOOTS)) {
            player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 100, 1, true, false));
            applied = true;
        }
        if (applied) {
            FoxyToolBehaviors.ARMOR_TICKS.incrementAndGet();
        }
    }

    private static boolean wearing(ServerPlayer player, SlimefunItemId armorId) {
        return LogicalItemStackBridge.fromItemStack(player.getItemBySlot(slotFor(armorId)))
                .slimefunId()
                .filter(armorId::equals)
                .isPresent();
    }

    private static EquipmentSlot slotFor(SlimefunItemId id) {
        return switch (id.path()) {
            case "aquatic_helmet" -> EquipmentSlot.HEAD;
            case "resistant_chestplate" -> EquipmentSlot.CHEST;
            case "fiery_leggings" -> EquipmentSlot.LEGS;
            case "light_boots" -> EquipmentSlot.FEET;
            default -> EquipmentSlot.HEAD;
        };
    }

    private static void fillCuboid(ServerLevel level, BlockPos anchor, int radius) {
        BlockState filler = Blocks.COBBLESTONE.defaultBlockState();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -1; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos at = anchor.offset(dx, dy, dz);
                    if (level.getBlockState(at).canBeReplaced()) {
                        level.setBlockAndUpdate(at, filler);
                    }
                }
            }
        }
    }

    private static void spongeArea(ServerLevel level, BlockPos center, int radius) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos at = center.offset(dx, dy, dz);
                    FluidState fluid = level.getFluidState(at);
                    if (!fluid.isEmpty() && fluid.is(FluidTags.WATER)) {
                        level.setBlockAndUpdate(at, Blocks.AIR.defaultBlockState());
                    }
                }
            }
        }
    }

    private static void spawnMob(ServerLevel level, ServerPlayer player, String entityId) {
        var type = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(entityId));
        if (type == null) {
            return;
        }
        var entity = type.create(level, net.minecraft.world.entity.EntitySpawnReason.SPAWN_ITEM_USE);
        if (entity == null) {
            return;
        }
        Vec3 look = player.getLookAngle();
        entity.snapTo(
                player.getX() + look.x,
                player.getY() + player.getEyeHeight(),
                player.getZ() + look.z,
                player.getYRot(),
                0);
        level.addFreshEntity(entity);
    }

    private static boolean isChunkLoader(BlockPos pos, Level level) {
        if (level.getBlockEntity(pos) instanceof MachineBlockEntity machine
                && Machines.CHUNK_LOADER.equals(machine.slimefunId())) {
            return true;
        }
        BlockState state = level.getBlockState(pos);
        return state.getBlock() instanceof MachineBlock block
                && Machines.CHUNK_LOADER.equals(block.slimefunId());
    }
}