package io.github.imazere.simpleutils.bridge;

import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedQueue;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.machines.SimpleElevatorLogic;
import io.github.imazere.simpleutils.machines.SimpleSieveLogic;
import io.github.imazere.simpleutils.tools.SimpleWrenchLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.world.SlimefunBlockBreakHooks;

@EventBusSubscriber(modid = SimpleUtils.MOD_ID)
public final class SimpleUtilsGameEvents {
    private static final ConcurrentLinkedQueue<SimpleSieveLogic.PendingSift> PENDING = new ConcurrentLinkedQueue<>();

    private SimpleUtilsGameEvents() {}

    @SubscribeEvent
    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        ItemStack held = event.getItemStack();
        Optional<SlimefunItemId> tool = LogicalItemStackBridge.fromItemStack(held).slimefunId();

        if (tool.filter(UpstreamUtils.SIMPLE_WRENCH::equals).isPresent()) {
            if (handleWrench(level, player, pos)) {
                event.setCanceled(true);
            }
            return;
        }

        BlockState state = level.getBlockState(pos);
        Optional<SlimefunItemId> blockId = slimefunBlock(state);
        if (blockId.filter(UpstreamUtils.SIMPLE_SIEVE::equals).isPresent() && handleSieve(level, pos, held, player)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (player.level() instanceof ServerLevel serverLevel) {
            drainSieveQueue(serverLevel);
        }
        if (player.isShiftKeyDown()) {
            tryElevator(player, false);
            return;
        }
        if (player.getDeltaMovement().y > 0.08 && player.onGround()) {
            tryElevator(player, true);
        }
    }

    private static void drainSieveQueue(ServerLevel level) {
        long now = level.getGameTime();
        Iterator<SimpleSieveLogic.PendingSift> it = PENDING.iterator();
        while (it.hasNext()) {
            SimpleSieveLogic.PendingSift pending = it.next();
            if (!pending.ready(now)) {
                continue;
            }
            it.remove();
            if (!pending.output().isEmpty()) {
                ItemStack drop = LogicalItemStackBridge.toItemStack(pending.output());
                BlockPos pos = new BlockPos(pending.x(), pending.y(), pending.z());
                net.minecraft.world.Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), drop);
            }
        }
    }

    private static boolean handleSieve(Level level, BlockPos pos, ItemStack held, ServerPlayer player) {
        LogicalItemStack logical = LogicalItemStackBridge.fromItemStack(held);
        String vanilla = logical.vanillaItemId().orElse(null);
        if (!SimpleSieveLogic.canSift(vanilla, logical.slimefunId().orElse(null))) {
            return false;
        }
        if (!held.isEmpty() && !player.isCreative()) {
            held.shrink(1);
        }
        PENDING.add(SimpleSieveLogic.beginSift(pos.getX(), pos.getY(), pos.getZ(), level.getGameTime()));
        return true;
    }

    private static boolean handleWrench(Level level, ServerPlayer player, BlockPos pos) {
        if (!(level instanceof ServerLevel server)) {
            return false;
        }
        BlockState state = level.getBlockState(pos);
        ItemUseContext ctx =
                new ItemUseContext(
                        UpstreamUtils.SIMPLE_WRENCH,
                        player.getUUID(),
                        player.getScoreboardName(),
                        true,
                        pos.getX(),
                        pos.getY(),
                        pos.getZ(),
                        blockRegistryId(state));
        if (state.getBlock() instanceof MachineBlock machineBlock) {
            if (!SimpleWrenchLogic.isEnergyMachine(Slimefun.api(), machineBlock.slimefunId())) {
                return false;
            }
            if (SlimefunBlockBreakHooks.tryBreak(server, pos, player)) {
                return true;
            }
            return false;
        }
        if (SimpleWrenchLogic.isPlayerHead(ctx.targetBlockId().orElse(""))) {
            return SlimefunBlockBreakHooks.tryBreak(server, pos, player)
                    && SimpleWrenchLogic.onItemUse(
                            Slimefun.api(), ctx, Optional.of(new LevelWorldEnvironmentView(server)));
        }
        return false;
    }

    private static void tryElevator(ServerPlayer player, boolean up) {
        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }
        LevelWorldEnvironmentView world = new LevelWorldEnvironmentView(level);
        BlockPos feet = player.blockPosition();
        int x = feet.getX();
        int z = feet.getZ();
        int underY = feet.getY() - 1;
        if (!isElevator(world, level, x, underY, z)) {
            return;
        }
        int minY = level.getMinY();
        int maxY = level.getMaxY();
        Optional<SimpleElevatorLogic.TeleportTarget> dest =
                up ? SimpleElevatorLogic.findUp(x, underY, z, world, maxY)
                        : SimpleElevatorLogic.findDown(x, underY, z, world, minY);
        if (dest.isEmpty()) {
            return;
        }
        SimpleElevatorLogic.TeleportTarget target = dest.get();
        Vec3 to = new Vec3(target.x() + 0.5, target.y() + 1, target.z() + 0.5);
        player.teleportTo(to.x, to.y, to.z);
        SimpleElevatorLogic.TELEPORTS.incrementAndGet();
    }

    private static boolean isElevator(LevelWorldEnvironmentView world, ServerLevel level, int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof MachineBlock machine && UpstreamUtils.SIMPLE_ELEVATOR.equals(machine.slimefunId())) {
            return true;
        }
        return SimpleElevatorLogic.isElevatorBlock(world.blockIdAt(x, y, z).orElse(""));
    }

    private static Optional<SlimefunItemId> slimefunBlock(BlockState state) {
        if (state.getBlock() instanceof MachineBlock block) {
            return Optional.of(block.slimefunId());
        }
        return Optional.empty();
    }

    private static String blockRegistryId(BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
    }
}