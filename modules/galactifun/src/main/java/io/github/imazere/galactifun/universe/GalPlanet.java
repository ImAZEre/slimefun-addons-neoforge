package io.github.imazere.galactifun.universe;

import java.util.Objects;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import io.github.imazere.galactifun.Galactifun;

/**
 * One upstream {@code PlanetaryWorld} / {@code AlienWorld} destination with NeoForge dimension binding.
 */
public final class GalPlanet {
    /** Light-years between bodies (upstream {@code Orbit} distances). */
    private final String id;
    private final String displayName;
    private final ResourceKey<Level> dimension;
    private final double distanceLightYears;
    private final GalAtmosphere atmosphere;
    private final double gravityRelativeEarth;
    private final boolean selectableDestination;

    GalPlanet(
            String id,
            String displayName,
            ResourceKey<Level> dimension,
            double distanceLightYears,
            GalAtmosphere atmosphere,
            double gravityRelativeEarth,
            boolean selectableDestination) {
        this.id = Objects.requireNonNull(id, "id");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
        this.dimension = Objects.requireNonNull(dimension, "dimension");
        this.distanceLightYears = distanceLightYears;
        this.atmosphere = Objects.requireNonNull(atmosphere, "atmosphere");
        this.gravityRelativeEarth = gravityRelativeEarth;
        this.selectableDestination = selectableDestination;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public ResourceKey<Level> dimension() {
        return dimension;
    }

    public double distanceLightYears() {
        return distanceLightYears;
    }

    public GalAtmosphere atmosphere() {
        return atmosphere;
    }

    public double gravityRelativeEarth() {
        return gravityRelativeEarth;
    }

    public boolean selectableDestination() {
        return selectableDestination;
    }

    public String dimensionId() {
        return dimension.identifier().toString();
    }

    public static ResourceKey<Level> levelKey(String path) {
        return ResourceKey.create(
                net.minecraft.core.registries.Registries.DIMENSION,
                Identifier.fromNamespaceAndPath(Galactifun.MOD_ID, path));
    }
}