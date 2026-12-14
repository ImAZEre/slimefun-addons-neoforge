package io.github.imazere.dynatech;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.dynatech.machines.DynaAdjacentChestStore;
import io.github.imazere.dynatech.machines.DynaMachineUpgradeStore;
import io.github.imazere.dynatech.machines.DynaTesseractTransferLogic;
import io.github.imazere.dynatech.machines.DynaUpgradeTickLogic;
import io.github.imazere.dynatech.network.DynaTesseractPairStore;
import io.github.imazere.dynatech.network.DynaTesseractTransferBuffers;
import io.github.imazere.dynatech.tools.DynaDimensionalHomeState;
import io.github.imazere.dynatech.tools.DynaFilterBackpackStore;
import io.github.imazere.slimefun.api.SlimefunApi;

/** Live addon services wired during {@link io.github.imazere.dynatech.content.DynaContent#register}. */
public final class DynaTechRuntime {
    private final DynaMachineUpgradeStore upgrades = new DynaMachineUpgradeStore();
    private final DynaAdjacentChestStore adjacentChests = new DynaAdjacentChestStore();
    private final DynaFilterBackpackStore filterBackpacks = new DynaFilterBackpackStore();
    private final DynaDimensionalHomeState dimensionalHome = new DynaDimensionalHomeState();
    private final AtomicInteger scoopCaptures = new AtomicInteger();
    private final DynaTesseractPairStore tesseractPairs = new DynaTesseractPairStore();
    private final DynaTesseractTransferBuffers tesseractBuffers = new DynaTesseractTransferBuffers();
    private DynaUpgradeTickLogic upgradeTick;
    private DynaTesseractTransferLogic tesseractTransfer;

    public DynaMachineUpgradeStore upgrades() {
        return upgrades;
    }

    public DynaAdjacentChestStore adjacentChests() {
        return adjacentChests;
    }

    public DynaFilterBackpackStore filterBackpacks() {
        return filterBackpacks;
    }

    public DynaDimensionalHomeState dimensionalHome() {
        return dimensionalHome;
    }

    public AtomicInteger scoopCaptures() {
        return scoopCaptures;
    }

    public DynaTesseractPairStore tesseractPairs() {
        return tesseractPairs;
    }

    public DynaTesseractTransferBuffers tesseractBuffers() {
        return tesseractBuffers;
    }

    public DynaTesseractTransferLogic tesseractTransfer() {
        return tesseractTransfer;
    }

    public DynaUpgradeTickLogic upgradeTick() {
        return upgradeTick;
    }

    public void registerUpgradeTick(SlimefunApi api) {
        this.upgradeTick = new DynaUpgradeTickLogic(api, upgrades, adjacentChests);
        api.ticker().register(upgradeTick);
    }

    public void registerTesseractTransfer(SlimefunApi api) {
        this.tesseractTransfer = new DynaTesseractTransferLogic(api, this);
        api.ticker().register(tesseractTransfer);
    }

    private static DynaTechRuntime instance;

    public static void bind(DynaTechRuntime runtime) {
        instance = runtime;
    }

    public static DynaTechRuntime get() {
        if (instance == null) {
            throw new IllegalStateException("DynaTechRuntime not bound");
        }
        return instance;
    }

    public static DynaTechRuntime getOrNull() {
        return instance;
    }
}