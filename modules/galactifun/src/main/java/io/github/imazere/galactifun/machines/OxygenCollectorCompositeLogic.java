package io.github.imazere.galactifun.machines;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Runs fluid collection + optional menu canister crafting for the oxygen collector. */
public final class OxygenCollectorCompositeLogic implements TickingMachine {
    private final OxygenCollectorLogic fluid;
    private final GalRecipeMachineLogic canisters;

    public OxygenCollectorCompositeLogic(OxygenCollectorLogic fluid, GalRecipeMachineLogic canisters) {
        this.fluid = fluid;
        this.canisters = canisters;
    }

    public OxygenCollectorLogic fluid() {
        return fluid;
    }

    public GalRecipeMachineLogic canisters() {
        return canisters;
    }

    @Override
    public int tick() {
        int fluidTick = fluid.tick();
        int craftTick = canisters.tick();
        return fluidTick + craftTick > 0 ? 1 : 0;
    }
}