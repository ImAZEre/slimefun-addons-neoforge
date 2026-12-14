package io.github.imazere.gastronomicon.items;

/**
 * Upstream Gastronomicon registerable roster
 * (https://github.com/SchnTgaiSpock/Gastronomicon).
 *
 * <p>Counts from MT-92 {@code features-vs-port.txt}: 299 upstream {@code GN_*} stacks, plus seven
 * workstation {@link Machines} recipe types and sixteen {@code GastroResearch} entries wired in
 * {@link io.github.imazere.gastronomicon.guide.GastroGuide} (research ids are not duplicated in the
 * item roster).
 */
public final class UpstreamGastronomicon {
    /** Upstream SlimefunItem stacks in {@code GastroStacks} (excludes guide-only icons). */
    public static final int UPSTREAM_REGISTERABLE_COUNT = 299;

    /** Fillable workstation recipe families on the NeoForge port. */
    public static final int RECIPE_TYPE_COUNT = 8;

    /** Upstream {@code GastroResearch} keys mirrored in {@code GastroGuide}. */
    public static final int RESEARCH_COUNT = 16;

    /** Fillable parity units: registerable stacks + recipe types + researches. */
    public static final int FILLABLE_FEATURE_COUNT =
            UPSTREAM_REGISTERABLE_COUNT + RECIPE_TYPE_COUNT + RESEARCH_COUNT;

    private UpstreamGastronomicon() {}
}