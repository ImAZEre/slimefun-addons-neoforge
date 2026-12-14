package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/**
 * Retracts door blocks into the machine inventory when players are near (upstream AutomaticDoor).
 */
public final class GalAutomaticDoorLogic implements TickingMachine {
    private static final int INPUT_SLOT = 4;
    private static final double PLAYER_RANGE = 2.5;

    private final MachineLocation location;
    private final Supplier<Optional<BlockMenu>> menu;
    private boolean active;

    public GalAutomaticDoorLogic(MachineLocation location, Supplier<Optional<BlockMenu>> menu) {
        this.location = location;
        this.menu = menu;
    }

    public boolean active() {
        return active;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> blockMenu = menu.get();
        if (blockMenu.isEmpty() || location.dimension().isEmpty()) {
            return 0;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return 0;
        }
        ServerLevel level = resolveLevel(location.dimension().get());
        if (level == null) {
            return 0;
        }
        BlockPos origin = machinePos();
        boolean playerNear =
                level.players().stream().anyMatch(p -> p.blockPosition().closerThan(origin, PLAYER_RANGE));
        Direction facing = runtime.facing().get(location);
        if (active) {
            if (playerNear) {
                retract(level, origin, facing, blockMenu.get(), runtime);
            }
        } else if (!playerNear) {
            extend(level, origin, facing, blockMenu.get(), runtime);
        }
        return 1;
    }

    private void extend(
            ServerLevel level, BlockPos origin, Direction facing, BlockMenu menu, GalactifunRuntime runtime) {
        LogicalItemStack stack = menu.get(INPUT_SLOT);
        if (stack.isEmpty() || stack.slimefunId().isPresent()) {
            return;
        }
        ItemStack itemStack = LogicalItemStackBridge.toItemStack(stack);
        if (itemStack.isEmpty() || !(itemStack.getItem() instanceof net.minecraft.world.item.BlockItem)) {
            return;
        }
        BlockState placeState = ((net.minecraft.world.item.BlockItem) itemStack.getItem()).getBlock().defaultBlockState();
        BlockPos cursor = origin.relative(facing);
        List<BlockPos> placed = new ArrayList<>();
        int amount = stack.count();
        for (int i = 0; i < amount; i++) {
            if (!level.getBlockState(cursor).isAir()) {
                break;
            }
            level.setBlockAndUpdate(cursor, placeState);
            placed.add(cursor.immutable());
            cursor = cursor.relative(facing);
        }
        if (placed.isEmpty()) {
            return;
        }
        int used = placed.size();
        int left = stack.count() - used;
        menu.set(INPUT_SLOT, left <= 0 ? LogicalItemStack.EMPTY : stack.withCount(left));
        active = true;
        runtime.automaticDoors().rememberRetracted(origin, placed);
    }

    private void retract(
            ServerLevel level,
            BlockPos origin,
            Direction facing,
            BlockMenu menu,
            GalactifunRuntime runtime) {
        BlockPos start = origin.relative(facing);
        if (level.getBlockState(start).isAir()) {
            active = false;
            runtime.automaticDoors().clearRetracted(origin);
            return;
        }
        List<BlockPos> segments = new ArrayList<>(runtime.automaticDoors().retracted(origin));
        if (segments.isEmpty()) {
            segments.add(start);
        }
        LogicalItemStack stored = menu.get(INPUT_SLOT);
        for (BlockPos pos : segments) {
            BlockState state = level.getBlockState(pos);
            if (state.isAir()) {
                continue;
            }
            ItemStack picked = new ItemStack(state.getBlock().asItem());
            LogicalItemStack asLogical = LogicalItemStackBridge.fromItemStack(picked);
            if (asLogical.slimefunId().isPresent()) {
                break;
            }
            if (!stored.isEmpty() && !stored.equals(asLogical)) {
                break;
            }
            level.setBlockAndUpdate(pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());
            if (stored.isEmpty()) {
                menu.set(INPUT_SLOT, asLogical);
                stored = asLogical;
            } else {
                menu.set(INPUT_SLOT, stored.withCount(stored.count() + 1));
                stored = menu.get(INPUT_SLOT);
            }
        }
        runtime.automaticDoors().clearRetracted(origin);
        active = false;
    }

    private BlockPos machinePos() {
        return new BlockPos(
                location.x().orElseThrow(),
                location.y().orElseThrow(),
                location.z().orElseThrow());
    }

    private static ServerLevel resolveLevel(String dimensionId) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        return server.getLevel(
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.registries.Registries.DIMENSION,
                        net.minecraft.resources.Identifier.parse(dimensionId)));
    }
}