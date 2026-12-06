package io.github.imazere.mechanization.nuclear;

/**
 * Simplified neutron flux / rotation loop from datapack {@code reactor_core} + {@code neutron/*}.
 *
 * <p>Upstream stores flux in {@code mechanization.fluid.in} and rotation in {@code
 * mechanization.fluid.out} (0..11). Each fuel tick emits {@code flux/3 + 1} neutrons and advances
 * rotation.
 */
public final class ReactorNeutronLogic {
    public static final int MAX_ROTATION = 12;

    private int flux;
    private int rotation;
    private long neutronsEmitted;
    private long interactions;

    public int flux() {
        return flux;
    }

    public int rotation() {
        return rotation;
    }

    public long neutronsEmitted() {
        return neutronsEmitted;
    }

    public long interactions() {
        return interactions;
    }

    public void setFlux(int flux) {
        this.flux = Math.max(0, flux);
    }

    public void addFlux(int amount) {
        if (amount > 0) {
            flux += amount;
        }
    }

    /**
     * Emits neutrons for one reactor tick while fuel enrichment is active.
     *
     * @return neutrons emitted this tick
     */
    public int emitTick() {
        int emit = flux / 3 + 1;
        flux = Math.max(0, flux - emit);
        neutronsEmitted += emit;
        rotation = (rotation + 1) % MAX_ROTATION;
        return emit;
    }

    /**
     * Applies a datapack-style interaction (control rod / moderator / water / reflector).
     *
     * @param absorbFraction 0..1 of current flux absorbed
     * @param reflectBonus flux added on reflector bounce
     */
    public int interact(double absorbFraction, int reflectBonus) {
        if (absorbFraction < 0 || absorbFraction > 1) {
            throw new IllegalArgumentException("absorbFraction must be in [0,1]");
        }
        int absorbed = (int) Math.round(flux * absorbFraction);
        flux = Math.max(0, flux - absorbed);
        if (reflectBonus > 0) {
            flux += reflectBonus;
        }
        interactions++;
        return absorbed;
    }

    /** Control rod: absorbs most neutrons. */
    public int interactControlRod() {
        return interact(0.85, 0);
    }

    /** Moderator: softens flux (partial absorb, small reflect). */
    public int interactModerator() {
        return interact(0.35, 1);
    }

    /** Water / heavy water: moderate absorb. */
    public int interactWater() {
        return interact(0.5, 0);
    }

    /** Reflector: bounce neutrons back into the core. */
    public int interactReflector() {
        return interact(0.1, 2);
    }
}
