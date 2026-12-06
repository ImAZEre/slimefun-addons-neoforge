package io.github.imazere.mechanization.nuclear;

/**
 * Datapack nuclear grief controls ({@code #nuclear.cf.small_explosion} and melt-down size).
 *
 * <p>Upstream {@code verify_config} clamps {@code small_explosion} to {@code [0,1]}. When small
 * explosions are enabled the melt-down blast radius is capped to reduce world grief.
 */
public final class ReactorExplosionConfig {
    /** Upstream default: full-size melt-down explosion. */
    public static final int DEFAULT_EXPLOSION_RADIUS = 8;
    /** Cap when {@code #nuclear.cf.small_explosion = 1}. */
    public static final int SMALL_EXPLOSION_RADIUS = 2;
    /** Heat at which the core melts ({@code mechanization.data matches 1001..}). */
    public static final int MELTDOWN_HEAT = 1001;

    private boolean smallExplosion;
    private int explosionRadius = DEFAULT_EXPLOSION_RADIUS;

    public boolean smallExplosion() {
        return smallExplosion;
    }

    public int explosionRadius() {
        return explosionRadius;
    }

    /** Applies datapack {@code #nuclear.cf.small_explosion} ({@code 0} or {@code 1}). */
    public void setSmallExplosion(boolean small) {
        this.smallExplosion = small;
        this.explosionRadius = small ? SMALL_EXPLOSION_RADIUS : DEFAULT_EXPLOSION_RADIUS;
    }

    public void setExplosionRadius(int radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("radius must be >= 0");
        }
        this.explosionRadius = Math.min(radius, 10_000);
        this.smallExplosion = this.explosionRadius <= SMALL_EXPLOSION_RADIUS;
    }
}
