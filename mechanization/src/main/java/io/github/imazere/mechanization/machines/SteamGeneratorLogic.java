package io.github.imazere.mechanization.machines;

import java.util.Objects;

import io.github.imazere.mechanization.nuclear.ReactorHeatLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Steam generator: drains {@link ReactorHeatLogic#STEAM_FLUID_ID} from a fluid tank and inserts SF
 * energy. Without steam the generator idles (unlike plain {@link GeneratorLogic}).
 */
public final class SteamGeneratorLogic implements TickingMachine {
    /** Milli-buckets of steam consumed per energy tick. */
    public static final long STEAM_PER_TICK_MB = 8L;

    private final EnergyNode energy;
    private final FluidTank steamTank;
    private final long energyPerTick;
    private long generated;
    private long steamConsumedMb;

    public SteamGeneratorLogic(EnergyNode energy, FluidTank steamTank, long energyPerTick) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.steamTank = Objects.requireNonNull(steamTank, "steamTank");
        this.energyPerTick = energyPerTick;
    }

    public EnergyNode energy() {
        return energy;
    }

    public FluidTank steamTank() {
        return steamTank;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public long generated() {
        return generated;
    }

    public long steamConsumedMb() {
        return steamConsumedMb;
    }

    @Override
    public int tick() {
        if (steamTank.storedMb() < STEAM_PER_TICK_MB) {
            return 0;
        }
        if (energy.freeCapacity() <= 0) {
            return 0;
        }
        FluidStack extracted = steamTank.extract(STEAM_PER_TICK_MB);
        if (extracted.isEmpty() || extracted.amountMb() < STEAM_PER_TICK_MB) {
            if (!extracted.isEmpty()) {
                steamTank.insert(extracted);
            }
            return 0;
        }
        long inserted = energy.insert(energyPerTick);
        if (inserted <= 0) {
            steamTank.insert(extracted);
            return 0;
        }
        generated += inserted;
        steamConsumedMb += extracted.amountMb();
        return 1;
    }

    /** Seeds the steam tank for unit tests / bootstrap. */
    public long seedSteam(long amountMb) {
        return steamTank.insert(FluidStack.of(ReactorHeatLogic.STEAM_FLUID_ID, amountMb));
    }
}
