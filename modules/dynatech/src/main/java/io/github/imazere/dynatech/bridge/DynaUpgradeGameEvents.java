package io.github.imazere.dynatech.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.machines.DynaMachineUpgradeStore;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;

/**
 * Applies auto input/output upgrades with clicked face and mirrors adjacent vanilla chests into the
 * logical upgrade chest store.
 */
@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaUpgradeGameEvents {
    private DynaUpgradeGameEvents() {}

    @SubscribeEvent
    public static void onUseOnMachine(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        ItemStack held = event.getItemStack();
        Optional<io.github.imazere.slimefun.api.item.SlimefunItemId> id =
                LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (id.isEmpty()) {
            return;
        }
        String upgradeId = null;
        if (Tools.AUTO_INPUT_UPGRADE.equals(id.get())) {
            upgradeId = "auto_input";
        } else if (Tools.AUTO_OUTPUT_UPGRADE.equals(id.get())) {
            upgradeId = "auto_output";
        }
        if (upgradeId == null) {
            return;
        }
        BlockPos pos = event.getPos();
        if (!(event.getLevel().getBlockState(pos).getBlock() instanceof MachineBlock)) {
            return;
        }
        Player player = event.getEntity();
        MachineLocation machine =
                MachineLocation.of(
                        player.level().dimension().identifier().toString(), pos.getX(), pos.getY(), pos.getZ());
        String face = DynaMachineUpgradeStore.faceName(event.getFace());
        if (!runtime.upgrades().apply(machine, upgradeId, face)) {
            return;
        }
        if (held.getCount() > 1) {
            held.shrink(1);
        } else {
            player.setItemInHand(event.getHand(), ItemStack.EMPTY);
        }
        mirrorAdjacentChest(event.getLevel(), runtime, machine, face);
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onBreak(BreakBlockEvent event) {
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BlockPos pos = event.getPos();
        if (!(level.getBlockState(pos).getBlock() instanceof MachineBlock)) {
            return;
        }
        MachineLocation loc =
                MachineLocation.of(level.dimension().identifier().toString(), pos.getX(), pos.getY(), pos.getZ());
        runtime.upgrades().clearAndDrop(loc);
        runtime.adjacentChests().clear(loc);
    }

    public static void mirrorAdjacentChest(
            Level level, DynaTechRuntime runtime, MachineLocation machine, String face) {
        MachineLocation chestLoc = runtime.upgrades().adjacent(machine, face);
        BlockPos chestPos =
                new BlockPos(chestLoc.x().orElse(0), chestLoc.y().orElse(64), chestLoc.z().orElse(0));
        BlockEntity be = level.getBlockEntity(chestPos);
        if (!(be instanceof ChestBlockEntity)) {
            return;
        }
        // Logical chest menus are bound explicitly in tests; on server we reuse tick pulls from bound menu.
        BlockMenuMirror.bindChest(runtime, chestLoc, (ChestBlockEntity) be);
    }

    /** Mirrors a vanilla chest into a logical menu for upgrade I/O. */
    private static final class BlockMenuMirror {
        private BlockMenuMirror() {}

        static void bindChest(DynaTechRuntime runtime, MachineLocation loc, ChestBlockEntity chest) {
            io.github.imazere.slimefun.api.inventory.BlockMenu menu =
                    new io.github.imazere.slimefun.api.inventory.BlockMenu(
                            io.github.imazere.slimefun.api.inventory.BlockMenuPreset.builder(
                                            Tools.INVENTORY_FILTER)
                                    .title("Chest")
                                    .rows(3)
                                    .build());
            for (int i = 0; i < Math.min(menu.size(), chest.getContainerSize()); i++) {
                menu.set(i, LogicalItemStackBridge.fromItemStack(chest.getItem(i)));
            }
            runtime.adjacentChests().bind(loc, menu);
        }
    }
}