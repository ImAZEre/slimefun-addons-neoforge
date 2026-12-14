package io.github.imazere.exoticgarden.items;

/**
 * Upstream ExoticGarden registerable roster
 * (https://github.com/Slimefun-Addon-Community/ExoticGarden).
 *
 * <p>Counts come from MT-92 {@code features-vs-port.txt}: 217 upstream {@code .register()} stacks,
 * plus five upstream {@link Foods} recipe types and two researches wired in {@link
 * io.github.imazere.exoticgarden.guide.ExoticGuide}.
 */
public final class UpstreamExoticGarden {
    /** Upstream SlimefunItem stacks that call {@code .register()} (excludes invent soft-ids). */
    public static final int UPSTREAM_REGISTERABLE_COUNT = 217;

    public static final int RECIPE_TYPE_COUNT = 5;
    public static final int RESEARCH_COUNT = 2;

    /** Fillable parity units: registerable stacks + recipe types + upstream researches. */
    public static final int FILLABLE_FEATURE_COUNT =
            UPSTREAM_REGISTERABLE_COUNT + RECIPE_TYPE_COUNT + RESEARCH_COUNT;

    private UpstreamExoticGarden() {}
}