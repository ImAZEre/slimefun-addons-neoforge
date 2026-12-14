package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Dragon egg mill: generates while durability remains and a dragon egg sits above the controller.
 */
public final class EggMillLogic implements TickingMachine {
    public static final String DRAGON_EGG_BLOCK = "minecraft:dragon_egg";

    private final String key;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int maxDurability;
    private final BooleanSupplier dragonEggAbove;
    private int durability;
    private long generated;

    public EggMillLogic(
            String key,
            EnergyNode energy,
            long energyPerTick,
            int maxDurability,
            BooleanSupplier dragonEggAbove) {
        this.key = Objects.requireNonNull(key, "key");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.maxDurability = Math.max(1, maxDurability);
        this.dragonEggAbove = Objects.requireNonNull(dragonEggAbove, "dragonEggAbove");
        this.durability = maxDurability;
    }

    public static EggMillLogic mk1(EnergyNode energy, BooleanSupplier dragonEggAbove) {
        return new EggMillLogic("egg_mill", energy, 16L, 512, dragonEggAbove);
    }

    public static EggMillLogic mk2(EnergyNode energy, BooleanSupplier dragonEggAbove) {
        return new EggMillLogic("egg_mill_2", energy, 64L, 2048, dragonEggAbove);
    }

    public String key() {
        return key;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int durability() {
        return durability;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        if (durability <= 0) {
            return 0;
        }
        if (!dragonEggAbove.getAsBoolean()) {
            return 0;
        }
        long inserted = energy.insert(energyPerTick);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        durability = Math.max(0, durability - 1);
        return 1;
    }
}