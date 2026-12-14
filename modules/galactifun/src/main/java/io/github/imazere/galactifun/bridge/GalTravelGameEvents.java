package io.github.imazere.galactifun.bridge;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.travel.GalLaunchPadFuelTank;
import io.github.imazere.galactifun.travel.GalRocketFuelCatalog;
import io.github.imazere.galactifun.travel.GalRocketLaunch;
import io.github.imazere.galactifun.travel.GalRocketLaunchService;
import io.github.imazere.galactifun.travel.GalLandingPositions;
import io.github.imazere.galactifun.travel.GalRocketCargo;
import io.github.imazere.galactifun.travel.GalRocketProfile;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.multiblock.MatchedMultiblock;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefun.bridge.multiblock.LevelStructureWorldView;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalTravelGameEvents {
    private GalTravelGameEvents() {}

    @SubscribeEvent
    public static void onPlanetSelect(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        BlockPos pos = event.getPos();
        LevelStructureWorldView view = new LevelStructureWorldView(event.getLevel());
        Optional<String> blockId = view.blockIdAt(pos.getX(), pos.getY(), pos.getZ());
        if (blockId.isEmpty()) {
            return;
        }
        String id = blockId.get();
        if (Machines.PLANETARY_ANALYZER.path().equals(id)) {
            io.github.imazere.galactifun.universe.GalKnowledgeService.beginPlanetAnalysis(runtime, player);
            event.setCanceled(true);
            return;
        }
        if (Machines.OBSERVATORY.path().equals(id)) {
            var here =
                    io.github.imazere.galactifun.universe.GalUniverse.byDimension(
                            player.level().dimension());
            if (here.isPresent()) {
                io.github.imazere.galactifun.universe.GalKnowledgeService.beginObservatorySelection(
                        runtime, player, here.get());
            }
            event.setCanceled(true);
            return;
        }
        if (Machines.LANDING_HATCH.path().equals(id)) {
            Optional<SlimefunItemId> rocketId =
                    LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
            if (rocketId.isPresent() && GalRocketProfile.forRocket(rocketId.get()).isPresent()) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onLaunchPad(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        BlockPos pos = event.getPos();
        LevelStructureWorldView view = new LevelStructureWorldView(level);
        Optional<String> triggerId = view.blockIdAt(pos.getX(), pos.getY(), pos.getZ());
        if (triggerId.isEmpty()) {
            return;
        }
        Optional<MatchedMultiblock> matched =
                Slimefun.api()
                        .multiblocks()
                        .matchAt(view, pos.getX(), pos.getY(), pos.getZ(), triggerId.get());
        if (matched.isEmpty()) {
            return;
        }
        if (Machines.STARGATE_CONTROLLER.equals(matched.get().definition().id())) {
            if (GalGameplayGameEvents.tryStargateDial(
                    runtime, player, player.level().dimension().identifier().toString(), pos)) {
                io.github.imazere.galactifun.multiblock.GalMultiblocks.STARGATE_TRAVELS.incrementAndGet();
            }
            event.setCanceled(true);
            return;
        }
        if (!Machines.LAUNCH_PAD_CORE.equals(matched.get().definition().id())) {
            return;
        }
        MatchedMultiblock pad = matched.get();
        String padKey = GalLaunchPadFuelTank.padKey(
                player.level().dimension().identifier().toString(),
                pad.originX(),
                pad.originY(),
                pad.originZ());
        ItemStack held = event.getItemStack();
        Optional<SlimefunItemId> heldId = LogicalItemStackBridge.fromItemStack(held).slimefunId();
        if (heldId.isPresent() && GalRocketFuelCatalog.isFuelItem(heldId.get())) {
            var tank = runtime.launchPadFuel().tank(padKey);
            int capacity =
                    GalRocketProfile.forRocket(RocketsAndSuits.ROCKET_TIER_THREE)
                            .map(GalRocketProfile::fuelCapacity)
                            .orElse(500);
            if (tank.tryAdd(heldId.get(), 1, capacity)) {
                held.shrink(1);
                event.setCanceled(true);
            }
            return;
        }
        Optional<SlimefunItemId> rocketId = heldId.filter(id -> GalRocketProfile.forRocket(id).isPresent());
        if (rocketId.isEmpty()) {
            MultiblockInteraction interaction =
                    new MultiblockInteraction(pad, player.getUUID(), player.getScoreboardName(), true);
            pad.definition().handler().onInteract(interaction);
            return;
        }
        GalRocketLaunchService launches = runtime.rocketLaunch();
        GalPlanet origin =
                launches.planetForDimension(player.level().dimension().identifier().toString());
        GalRocketLaunch launch =
                launches.planLaunch(
                        player.getUUID(), padKey, origin, rocketId.get(), Optional.empty());
        if (!launch.success()) {
            return;
        }
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return;
        }
        ServerLevel targetLevel = server.getLevel(launch.destination().dimension());
        if (targetLevel == null) {
            return;
        }
        int cargoSlots =
                GalRocketProfile.forRocket(rocketId.get())
                        .map(GalRocketProfile::storageCapacity)
                        .orElse(0);
        if (cargoSlots > 0) {
            runtime.rocketCargo()
                    .stash(player.getUUID(), GalRocketCargo.collect(player, cargoSlots, rocketId.get()));
        }
        net.minecraft.core.BlockPos landing =
                GalLandingPositions.resolve(
                        targetLevel, launch.destination().dimension().identifier().toString());
        player.teleportTo(
                targetLevel,
                landing.getX() + 0.5,
                landing.getY(),
                landing.getZ() + 0.5,
                java.util.Set.of(),
                player.getYRot(),
                player.getXRot(),
                false);
        for (var cargo : runtime.rocketCargo().take(player.getUUID())) {
            ItemStack stack = LogicalItemStackBridge.toItemStack(cargo);
            if (!stack.isEmpty() && !player.getInventory().add(stack)) {
                targetLevel.addFreshEntity(
                        new net.minecraft.world.entity.item.ItemEntity(
                                targetLevel, player.getX(), player.getY(), player.getZ(), stack));
            }
        }
        if (!held.isEmpty()) {
            held.shrink(1);
        }
        ItemStack landed =
                LogicalItemStackBridge.toItemStack(
                        io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(rocketId.get(), 1));
        if (!landed.isEmpty() && !player.getInventory().add(landed)) {
            net.minecraft.world.entity.item.ItemEntity drop =
                    new net.minecraft.world.entity.item.ItemEntity(
                            targetLevel, player.getX(), player.getY(), player.getZ(), landed);
            targetLevel.addFreshEntity(drop);
        }
        if (!GalLandingPositions.isSolidSurface(targetLevel, player.blockPosition())) {
            io.github.imazere.slimefun.api.machine.MachineLocation hatchLoc =
                    io.github.imazere.slimefun.api.machine.MachineLocation.of(
                            targetLevel.dimension().identifier().toString(),
                            player.blockPosition().getX(),
                            player.blockPosition().getY() - 1,
                            player.blockPosition().getZ());
            io.github.imazere.slimefun.bridge.machine.WorldMachineActionHooks.placeBlock(
                    hatchLoc,
                    io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(
                            Machines.LANDING_HATCH, 1));
        }
        event.setCanceled(true);
    }
}