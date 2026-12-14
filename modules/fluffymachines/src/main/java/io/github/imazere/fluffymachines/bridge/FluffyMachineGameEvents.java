package io.github.imazere.fluffymachines.bridge;

import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.tools.FluffyToolBehaviors;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.RechargeableItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.network.WirelessEndpoint;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;
import io.github.imazere.slimefun.registry.ModDataComponents;

/** World FX for FluffyMachines machines/tools still using parity counters in {@link FluffyToolBehaviors}. */
@EventBusSubscriber(modid = FluffyMachines.MOD_ID)
public final class FluffyMachineGameEvents {
    private static final List<SlimefunItemId> WRENCHES =
            List.of(
                    ToolsAndMisc.FLUFFY_WRENCH,
                    ToolsAndMisc.REINFORCED_FLUFFY_WRENCH,
                    ToolsAndMisc.CARBONADO_FLUFFY_WRENCH,
                    ToolsAndMisc.PAXEL);

    private FluffyMachineGameEvents() {}

    @SubscribeEvent
    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        ItemStack held = event.getItemStack();
        Optional<SlimefunItemId> tool = LogicalItemStackBridge.fromItemStack(held).slimefunId();

        if (tool.filter(WRENCHES::contains).isPresent()) {
            if (handleWrench(level, player, pos, held, player.isShiftKeyDown())) {
                FluffyToolBehaviors.WRENCH_USES.incrementAndGet();
                event.setCanceled(true);
            }
            return;
        }
        if (tool.filter(ToolsAndMisc.CARGO_MANIPULATOR::equals).isPresent()) {
            if (cycleCargoFrequency(level, player, pos)) {
                FluffyToolBehaviors.CARGO_USES.incrementAndGet();
                event.setCanceled(true);
            }
            return;
        }
        if (tool.filter(ToolsAndMisc.DOLLY::equals).isPresent()) {
            if (handleDolly(level, player, pos, held)) {
                FluffyToolBehaviors.DOLLY_USES.incrementAndGet();
                event.setCanceled(true);
            }
            return;
        }
        if (isPortableCharger(tool)) {
            if (chargeNearbyItem(player, joulesFor(tool.get()))) {
                FluffyToolBehaviors.PORTABLE_CHARGES.incrementAndGet();
                event.setCanceled(true);
            }
            return;
        }
        if (isEnderNode(pos, level, Machines.ENDER_CHEST_INSERTION_NODE)) {
            if (insertIntoEnderChest(player)) {
                FluffyToolBehaviors.ENDER_NODE_USES.incrementAndGet();
                event.setCanceled(true);
            }
            return;
        }
        if (isEnderNode(pos, level, Machines.ENDER_CHEST_EXTRACTION_NODE)) {
            if (extractFromEnderChest(player)) {
                FluffyToolBehaviors.ENDER_NODE_USES.incrementAndGet();
                event.setCanceled(true);
            }
        }
    }

  private static boolean handleWrench(Level level, ServerPlayer player, BlockPos pos, ItemStack wrench, boolean pickup) {
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof MachineBlock machineBlock)) {
            return false;
        }
        if (!(level instanceof ServerLevel server)) {
            return false;
        }
        if (pickup) {
            BlockEntitySafeBreak.breakAsItem(server, player, pos, machineBlock.slimefunId());
            return true;
        }
        Optional<Direction> facing = rotateHorizontal(state);
        if (facing.isEmpty()) {
            return false;
        }
        level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.HORIZONTAL_FACING, facing.get()));
        return true;
    }

    private static Optional<Direction> rotateHorizontal(BlockState state) {
        if (!state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
            return Optional.empty();
        }
        Direction current = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
        return Optional.of(current.getClockWise());
    }

    private static boolean cycleCargoFrequency(Level level, ServerPlayer player, BlockPos pos) {
        if (!(level.getBlockEntity(pos) instanceof MachineBlockEntity machine)) {
            return false;
        }
        String path = machine.slimefunId().path();
        if (!path.contains("cargo")) {
            return false;
        }
        MachineLocation loc = MachineLocation.of(
                level.dimension().identifier().toString(), pos.getX(), pos.getY(), pos.getZ());
        machine.ensureAttached();
        Optional<PlacedMachine> placed = Slimefun.api().worldMachines().get(loc);
        if (placed.isEmpty()) {
            return false;
        }
        Optional<WirelessEndpoint> endpoint = placed.get().wireless();
        if (endpoint.isEmpty()) {
            return false;
        }
        int next = Math.floorMod(endpoint.get().frequency() + 1, 16);
        endpoint.get().setFrequency(next);
        endpoint.get().unbindChannel();
        String key =
                loc.dimension().orElse("minecraft:overworld")
                        + "@"
                        + loc.x().orElse(0)
                        + ","
                        + loc.y().orElse(0)
                        + ","
                        + loc.z().orElse(0);
        Slimefun.api().namedStorage().saveCargoFrequency(key, next);
        player.sendSystemMessage(Component.literal("§aCargo frequency: §e" + next));
        return true;
    }

    private static boolean handleDolly(Level level, ServerPlayer player, BlockPos pos, ItemStack dolly) {
        if (!(level instanceof ServerLevel server)) {
            return false;
        }
        String stored = readDollyStored(dolly);
        if (stored != null && !stored.isBlank()) {
            BlockPos target = pos.relative(player.getDirection());
            if (!level.getBlockState(target).canBeReplaced()) {
                return false;
            }
            SlimefunItemId id = SlimefunItemId.parse(stored);
            Block block =
                    FluffyMachines.getInstance().itemBridge().get(id).flatMap(b -> b.block()).map(d -> d.get()).orElse(null);
            if (block == null) {
                return false;
            }
            server.setBlockAndUpdate(target, block.defaultBlockState());
            clearDollyStored(dolly);
            return true;
        }
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof MachineBlock machineBlock)) {
            return false;
        }
        if (!BlockEntitySafeBreak.breakAsItem(server, player, pos, machineBlock.slimefunId())) {
            return false;
        }
        writeDollyStored(dolly, machineBlock.slimefunId().toString());
        return true;
    }

    private static boolean chargeNearbyItem(ServerPlayer player, long joules) {
        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack stack = player.getItemInHand(hand);
            Optional<SlimefunItemId> id = LogicalItemStackBridge.fromItemStack(stack).slimefunId();
            if (id.isEmpty() || !RechargeableItems.isRechargeable(id.get())) {
                continue;
            }
            double cap = RechargeableItems.capacity(id.get()).orElse(0d);
            if (cap <= 0d) {
                continue;
            }
            ItemCharge charge = readCharge(stack, (float) cap);
            float added = charge.insert(joules);
            if (added <= 0f) {
                continue;
            }
            writeCharge(stack, charge);
            return true;
        }
        return false;
    }

    private static boolean isPortableCharger(Optional<SlimefunItemId> id) {
        return id.filter(
                        tool ->
                                ToolsAndMisc.SMALL_PORTABLE_CHARGER.equals(tool)
                                        || ToolsAndMisc.MEDIUM_PORTABLE_CHARGER.equals(tool)
                                        || ToolsAndMisc.BIG_PORTABLE_CHARGER.equals(tool)
                                        || ToolsAndMisc.LARGE_PORTABLE_CHARGER.equals(tool)
                                        || ToolsAndMisc.CARBONADO_PORTABLE_CHARGER.equals(tool))
                .isPresent();
    }

    private static long joulesFor(SlimefunItemId id) {
        return switch (id.path()) {
            case "small_portable_charger" -> 64L;
            case "medium_portable_charger" -> 128L;
            case "big_portable_charger" -> 256L;
            case "large_portable_charger" -> 512L;
            case "carbonado_portable_charger" -> 1024L;
            default -> 64L;
        };
    }

    private static boolean insertIntoEnderChest(ServerPlayer player) {
        ItemStack held = player.getMainHandItem();
        if (held.isEmpty()) {
            return false;
        }
        var inv = player.getEnderChestInventory();
        ItemStack toMove = held.copyWithCount(1);
        for (int slot = 0; slot < inv.getContainerSize(); slot++) {
            if (!inv.getItem(slot).isEmpty()) {
                continue;
            }
            inv.setItem(slot, toMove);
            held.shrink(1);
            return true;
        }
        return false;
    }

    private static boolean extractFromEnderChest(ServerPlayer player) {
        var inv = player.getEnderChestInventory();
        for (int slot = 0; slot < inv.getContainerSize(); slot++) {
            ItemStack stack = inv.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            ItemStack copy = stack.copy();
            if (!player.getInventory().add(copy)) {
                continue;
            }
            inv.setItem(slot, ItemStack.EMPTY);
            return true;
        }
        return false;
    }

    private static boolean isEnderNode(BlockPos pos, Level level, SlimefunItemId nodeId) {
        try {
            return FluffyMachines.getInstance()
                    .itemBridge()
                    .get(nodeId)
                    .flatMap(b -> b.block())
                    .map(block -> block.get().equals(level.getBlockState(pos).getBlock()))
                    .orElse(false);
        } catch (IllegalStateException ignored) {
            return false;
        }
    }

    private static ItemCharge readCharge(ItemStack stack, float capacity) {
        Float stored = stack.get(ModDataComponents.ITEM_CHARGE.get());
        float value = stored == null ? 0f : Math.min(capacity, Math.max(0f, stored));
        return new ItemCharge(capacity, value);
    }

    private static void writeCharge(ItemStack stack, ItemCharge charge) {
        stack.set(ModDataComponents.ITEM_CHARGE.get(), charge.stored());
    }

    private static String readDollyStored(ItemStack dolly) {
        var name = dolly.get(DataComponents.CUSTOM_NAME);
        if (name == null) {
            return null;
        }
        String text = name.getString();
        if (!text.startsWith("fluffy:dolly:")) {
            return null;
        }
        return text.substring("fluffy:dolly:".length());
    }

    private static void writeDollyStored(ItemStack dolly, String slimefunId) {
        dolly.set(DataComponents.CUSTOM_NAME, Component.literal("fluffy:dolly:" + slimefunId));
    }

    private static void clearDollyStored(ItemStack dolly) {
        dolly.remove(DataComponents.CUSTOM_NAME);
    }

    /** Breaks a slimefun machine block and drops its bound item without listing a public API. */
    private static final class BlockEntitySafeBreak {
        private BlockEntitySafeBreak() {}

        static boolean breakAsItem(ServerLevel level, ServerPlayer player, BlockPos pos, SlimefunItemId id) {
            Optional<ItemStack> drop =
                    Optional.of(LogicalItemStackBridge.toItemStack(LogicalItemStack.ofSlimefun(id, 1)))
                            .filter(s -> !s.isEmpty());
            if (drop.isEmpty()) {
                return false;
            }
            BlockState state = level.getBlockState(pos);
            if (!level.destroyBlock(pos, false, player)) {
                return false;
            }
            Vec3 at = Vec3.atCenterOf(pos);
            level.addFreshEntity(
                    new net.minecraft.world.entity.item.ItemEntity(level, at.x, at.y, at.z, drop.get()));
            return true;
        }
    }
}