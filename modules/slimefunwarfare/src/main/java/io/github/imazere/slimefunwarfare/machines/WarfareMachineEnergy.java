package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;

/** Energy costs aligned with upstream machine speeds (press/synth 16/tick × 10, liquefier 64×5). */
public final class WarfareMachineEnergy {
    public static final long BULLET_PRESS_CRAFT = 160L;
    public static final long EXPLOSIVE_SYNTH_CRAFT = 200L;
    public static final long AIR_LIQUEFIER_CRAFT = 320L;
    public static final long ION_SEPARATOR_CRAFT = 256L;
    public static final long BOOMINATOR_CRAFT = 2048L;
    public static final long METEOR_ATTRACTOR_CRAFT = 512L;
    public static final long ELEMENT_FORGE_CRAFT = 1024L;

    private WarfareMachineEnergy() {}

    public static boolean canAfford(EnergyNode energy, long cost) {
        return energy.stored() >= cost;
    }
}