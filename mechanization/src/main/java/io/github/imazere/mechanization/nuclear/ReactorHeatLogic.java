package io.github.imazere.mechanization.nuclear;

import java.util.Objects;

import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Nuclear heat / radiation / fuel / neutron / radial-ring loop aligned with datapack reactor + heat
 * exchanger.
 *
 * <p>Fuel rods raise heat; control rods dampen gain; heat exchanger coolant (water) boils to steam
 * and lowers heat; radial heat rings dump excess; neutrons emit while fuel is enriching; excess heat
 * raises radiation and can trip / melt down the core (explosion grief via {@link
 * ReactorExplosionConfig}). Spent rods replace depleted fuel. Energy is produced while the core
 * runs below the trip threshold.
 */
public final class ReactorHeatLogic implements TickingMachine {
    public static final String STEAM_FLUID_ID = "mechanization:steam";
    public static final String HEAVY_WATER_FLUID_ID = "mechanization:heavy_water";

    /** Heat added per tick for a uranium fuel rod (datapack-scaled). */
    public static final int URANIUM_HEAT_PER_TICK = 8;
    /** Heat added per tick for a plutonium / MOX fuel rod. */
    public static final int PLUTONIUM_HEAT_PER_TICK = 14;
    /** Heat removed per 100 mB of coolant exchanged. */
    public static final int COOL_PER_100_MB = 6;
    /** Heat exchanger transfer quantum (datapack {@code #transfer = 100}). */
    public static final long EXCHANGE_MB = 100L;
    /** Soft trip threshold — radiation ramps above this. */
    public static final int RADIATION_HEAT_THRESHOLD = 80;
    /** Hard trip — generation stops. */
    public static final int TRIP_HEAT = 200;
    /** Fuel lifetime in ticks before becoming a spent rod. */
    public static final int FUEL_LIFETIME_TICKS = 200;

    private final EnergyNode energy;
    private final long energyPerTick;
    private final FluidTank coolant;
    private final FluidTank steamSink;
    private final ReactorHeatRingLogic heatRings = new ReactorHeatRingLogic();
    private final ReactorNeutronLogic neutrons = new ReactorNeutronLogic();
    private final ReactorExplosionConfig explosion = new ReactorExplosionConfig();

    private SlimefunItemId fuelRod = Nuclear.URANIUM_FUEL_ROD;
    private boolean controlRodsInserted = true;
    private int heat;
    private int radiation;
    private int fuelRemaining = FUEL_LIFETIME_TICKS;
    private long generated;
    private long steamProducedMb;
    private int exchanges;
    private boolean tripped;
    private boolean meltedDown;
    private int meltdownCount;

    public ReactorHeatLogic(
            EnergyNode energy, long energyPerTick, FluidTank coolant, FluidTank steamSink) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.coolant = Objects.requireNonNull(coolant, "coolant");
        this.steamSink = Objects.requireNonNull(steamSink, "steamSink");
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int heat() {
        return heat;
    }

    public int radiation() {
        return radiation;
    }

    public int fuelRemaining() {
        return fuelRemaining;
    }

    public SlimefunItemId fuelRod() {
        return fuelRod;
    }

    public boolean controlRodsInserted() {
        return controlRodsInserted;
    }

    public boolean tripped() {
        return tripped;
    }

    public boolean meltedDown() {
        return meltedDown;
    }

    public int meltdownCount() {
        return meltdownCount;
    }

    public long generated() {
        return generated;
    }

    public long steamProducedMb() {
        return steamProducedMb;
    }

    public int exchanges() {
        return exchanges;
    }

    public FluidTank coolant() {
        return coolant;
    }

    public FluidTank steamSink() {
        return steamSink;
    }

    public ReactorHeatRingLogic heatRings() {
        return heatRings;
    }

    public ReactorNeutronLogic neutrons() {
        return neutrons;
    }

    public ReactorExplosionConfig explosion() {
        return explosion;
    }

    public void setFuelRod(SlimefunItemId rod) {
        this.fuelRod = Objects.requireNonNull(rod, "rod");
        this.fuelRemaining = FUEL_LIFETIME_TICKS;
        this.tripped = false;
        this.meltedDown = false;
    }

    public void setControlRodsInserted(boolean inserted) {
        this.controlRodsInserted = inserted;
    }

    /** Seeds neutron flux (datapack enrichment / incoming flux). */
    public void seedNeutronFlux(int flux) {
        neutrons.setFlux(flux);
    }

    /** Seeds coolant (water or heavy water) into the heat-exchanger tank. */
    public long fillCoolant(FluidStack stack) {
        return coolant.insert(Objects.requireNonNull(stack, "stack"));
    }

    @Override
    public int tick() {
        if (meltedDown) {
            return 0;
        }
        if (fuelRod.equals(Nuclear.SPENT_FUEL_ROD) || fuelRemaining <= 0) {
            fuelRod = Nuclear.SPENT_FUEL_ROD;
            fuelRemaining = 0;
            // Residual heat still bleeds / can be cooled / rings dump.
            int cooled = cool();
            int dumped = applyHeatRings();
            return cooled > 0 || dumped > 0 ? 1 : 0;
        }

        int gain = heatGain();
        if (controlRodsInserted) {
            gain = Math.max(0, gain / 2);
            neutrons.interactControlRod();
        }
        heat += gain;
        fuelRemaining--;

        // Neutron emission while enrichment / fuel is active.
        neutrons.addFlux(1 + gain / 4);
        int emitted = neutrons.emitTick();

        int cooled = cool();
        int dumped = applyHeatRings();
        if (heat >= RADIATION_HEAT_THRESHOLD) {
            radiation += 1 + (heat - RADIATION_HEAT_THRESHOLD) / 20;
        }
        if (heat >= TRIP_HEAT) {
            tripped = true;
        }
        if (heat >= ReactorExplosionConfig.MELTDOWN_HEAT) {
            meltedDown = true;
            tripped = true;
            meltdownCount++;
            heat = ReactorExplosionConfig.MELTDOWN_HEAT;
            return 1;
        }

        if (tripped) {
            return cooled > 0 || dumped > 0 || emitted > 0 ? 1 : 0;
        }

        long inserted = energy.insert(energyPerTick);
        if (inserted > 0) {
            generated += inserted;
        }
        if (fuelRemaining <= 0) {
            fuelRod = Nuclear.SPENT_FUEL_ROD;
            fuelRemaining = 0;
        }
        return inserted > 0 || cooled > 0 || dumped > 0 || gain > 0 || emitted > 0 ? 1 : 0;
    }

    private int applyHeatRings() {
        if (heat <= 20) {
            return 0;
        }
        int dump = heatRings.dumpForHeat(heat);
        if (dump <= 0) {
            return 0;
        }
        heat = Math.max(20, heat - dump);
        if (heat < TRIP_HEAT / 2) {
            tripped = false;
        }
        return dump;
    }

    private int heatGain() {
        if (fuelRod.equals(Nuclear.PLUTONIUM_FUEL_ROD)) {
            return PLUTONIUM_HEAT_PER_TICK;
        }
        if (fuelRod.equals(Nuclear.URANIUM_FUEL_ROD) || fuelRod.equals(Nuclear.FUEL_ROD)) {
            return URANIUM_HEAT_PER_TICK;
        }
        return 0;
    }

    /**
     * Datapack heat-exchanger exchange: consume up to 100 mB coolant, emit steam, drop heat.
     *
     * @return heat removed
     */
    private int cool() {
        if (heat <= 0 || coolant.storedMb() <= 0) {
            return 0;
        }
        long move = Math.min(EXCHANGE_MB, coolant.storedMb());
        move = Math.min(move, steamSink.freeCapacityMb());
        if (move <= 0) {
            return 0;
        }
        FluidStack extracted = coolant.extract(move);
        if (extracted.isEmpty()) {
            return 0;
        }
        long steamIn = steamSink.insert(FluidStack.of(STEAM_FLUID_ID, extracted.amountMb()));
        if (steamIn < extracted.amountMb()) {
            coolant.insert(extracted.withAmount(extracted.amountMb() - steamIn));
        }
        if (steamIn <= 0) {
            return 0;
        }
        steamProducedMb += steamIn;
        exchanges++;
        int removed = (int) ((steamIn * COOL_PER_100_MB) / EXCHANGE_MB);
        heat = Math.max(0, heat - Math.max(1, removed));
        if (heat < TRIP_HEAT / 2) {
            tripped = false;
        }
        return removed;
    }

    private int coolOnlyWork() {
        return cool() > 0 ? 1 : 0;
    }
}
