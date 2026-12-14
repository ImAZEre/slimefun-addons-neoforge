package io.github.imazere.dynatech.bridge;

import java.util.Optional;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.registry.DynaTechModDataComponents;
import io.github.imazere.dynatech.tools.DynaTesseractBinderLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;

/** NeoForge item-use path for {@link Tools#TESSERACT_BINDER} on placed tesseracts. */
@EventBusSubscriber(modid = DynaTech.MOD_ID)
public final class DynaTesseractBinderGameEvents {
    private DynaTesseractBinderGameEvents() {}

    @SubscribeEvent
    public static void onUseBinder(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        ItemStack held = event.getItemStack();
        var id = LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (id.isEmpty() || !Tools.TESSERACT_BINDER.equals(id.get())) {
            return;
        }
        if (!(event.getLevel().getBlockState(event.getPos()).getBlock() instanceof MachineBlock machine)) {
            return;
        }
        if (!Machines.TESSERACT.equals(machine.slimefunId())) {
            return;
        }

        var player = event.getEntity();
        ItemUseContext ctx =
                new ItemUseContext(
                        Tools.TESSERACT_BINDER,
                        player.getUUID(),
                        player.getScoreboardName(),
                        event.getHand() == net.minecraft.world.InteractionHand.MAIN_HAND,
                        event.getPos().getX(),
                        event.getPos().getY(),
                        event.getPos().getZ(),
                        Machines.TESSERACT.namespace() + ":" + Machines.TESSERACT.path());
        Optional<String> stored = Optional.ofNullable(held.get(DynaTechModDataComponents.TESSERACT_BINDER_LOC.get()));
        boolean handled =
                DynaTesseractBinderLogic.onUse(
                        Slimefun.api(),
                        runtime,
                        Slimefun.api().guide(),
                        ctx,
                        player.isShiftKeyDown(),
                        stored);
        if (!handled) {
            return;
        }
        if (!player.isShiftKeyDown()) {
            MachineLocation recorded =
                    MachineLocation.of(
                            player.level().dimension().identifier().toString(),
                            event.getPos().getX(),
                            event.getPos().getY(),
                            event.getPos().getZ());
            held.set(
                    DynaTechModDataComponents.TESSERACT_BINDER_LOC.get(),
                    DynaTesseractBinderLogic.encodeLocation(recorded));
        } else {
            held.remove(DynaTechModDataComponents.TESSERACT_BINDER_LOC.get());
        }
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onBreakTesseract(BreakBlockEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        DynaTechRuntime runtime = DynaTechRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        if (!(event.getState().getBlock() instanceof MachineBlock machine)) {
            return;
        }
        if (!Machines.TESSERACT.equals(machine.slimefunId())) {
            return;
        }
        MachineLocation loc =
                MachineLocation.of(
                        event.getPlayer().level().dimension().identifier().toString(),
                        event.getPos().getX(),
                        event.getPos().getY(),
                        event.getPos().getZ());
        runtime.tesseractPairs().clearAt(loc);
    }
}