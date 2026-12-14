package io.github.imazere.galactifun.world;

/** Upstream {@code SimplexOctaveGenerator}-style height noise (2D). */
public final class GalSimplexOctave {
    private final int octaves;
    private final double scale;
    private final int seed;

    public GalSimplexOctave(long worldSeed, int octaves, double scale) {
        this.octaves = Math.max(1, octaves);
        this.scale = scale;
        this.seed = (int) (worldSeed ^ (worldSeed >>> 32));
    }

    public double noise(double x, double z, double frequency, double amplitude) {
        double total = 0;
        double amp = amplitude;
        double freq = frequency;
        for (int o = 0; o < octaves; o++) {
            total += singleOctave(x * freq * scale, z * freq * scale) * amp;
            amp *= 0.5;
            freq *= 2.0;
        }
        return total;
    }

    private double singleOctave(double x, double z) {
        int xi = fastFloor(x);
        int zi = fastFloor(z);
        double xf = x - xi;
        double zf = z - zi;
        double u = fade(xf);
        double v = fade(zf);
        int aa = perm(xi) + zi;
        int ab = perm(xi) + zi + 1;
        int ba = perm(xi + 1) + zi;
        int bb = perm(xi + 1) + zi + 1;
        double x1 = lerp(grad(aa, xf, zf), grad(ba, xf - 1, zf), u);
        double x2 = lerp(grad(ab, xf, zf - 1), grad(bb, xf - 1, zf - 1), u);
        return lerp(x1, x2, v);
    }

    private static int fastFloor(double value) {
        int i = (int) value;
        return value < i ? i - 1 : i;
    }

    private static double fade(double t) {
        return t * t * t * (t * (t * 6 - 15) + 10);
    }

    private static double lerp(double a, double b, double t) {
        return a + t * (b - a);
    }

    private double grad(int hash, double x, double z) {
        int h = hash & 7;
        double u = h < 4 ? x : z;
        double v = h < 4 ? z : x;
        return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);
    }

    private int perm(int coord) {
        int n = coord + seed;
        n = (n << 13) ^ n;
        return (n * (n * n * 15731 + 789221) + 1376312589) & 255;
    }
}