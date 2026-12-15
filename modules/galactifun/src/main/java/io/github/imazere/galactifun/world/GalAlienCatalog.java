package io.github.imazere.galactifun.world;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;

import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code BaseAlien} roster (9 species + Titan King boss). */
public final class GalAlienCatalog {
    public static final String TAG = "galactifun_alien";

    public record Drop(SlimefunItemId item, int min, int max) {}

    public record Alien(String id, String dimensionId, EntityType<?> mob, List<Drop> drops, double weight) {}

    private static final List<Alien> ALIENS =
            List.of(
                    alien("firestorm", "galactifun:io", "minecraft:blaze", List.of(new Drop(Materials.VOLCANIC_INGOT, 1, 2)), 10),
                    alien("mutant_creeper", "galactifun:moon", "minecraft:creeper", List.of(new Drop(Materials.MUNPOWDER, 1, 2)), 5),
                    alien("moon_cow", "galactifun:moon", "minecraft:cow", List.of(new Drop(Materials.MOON_CHEESE, 1, 3)), 40),
                    alien(
                            "martian",
                            "galactifun:mars",
                            "minecraft:zombie",
                            List.of(new Drop(Materials.MARS_DUST, 1, 2), new Drop(Materials.MUNPOWDER, 0, 1)),
                            1),
                    alien("leech", "galactifun:enceladus", "minecraft:silverfish", List.of(new Drop(Materials.MUNPOWDER, 0, 1)), 1),
                    alien("skywhale", "galactifun:earth_orbit", "minecraft:ghast", List.of(new Drop(Materials.MOON_DUST, 2, 4)), 3),
                    alien("titan", "galactifun:titan", "minecraft:iron_golem", List.of(new Drop(Materials.METHANE_ICE, 1, 2)), 5),
                    alien(
                            "titan_king",
                            "galactifun:titan",
                            "minecraft:wither",
                            List.of(new Drop(Materials.MUNPOWDER, 4, 8), new Drop(Materials.LASERITE, 1, 1)),
                            0.1));

    private GalAlienCatalog() {}

    public static List<Alien> all() {
        return ALIENS;
    }

    public static Optional<Alien> byId(String id) {
        return ALIENS.stream().filter(a -> a.id().equals(id)).findFirst();
    }

    public static Optional<Alien> pickForDimension(String dimensionId) {
        return pickForDimension(dimensionId, net.minecraft.util.RandomSource.create());
    }

    public static Optional<Alien> pickForDimension(String dimensionId, net.minecraft.util.RandomSource random) {
        double total =
                ALIENS.stream()
                        .filter(a -> a.dimensionId().equals(dimensionId))
                        .mapToDouble(Alien::weight)
                        .sum();
        if (total <= 0) {
            return Optional.empty();
        }
        double roll = random.nextDouble() * total;
        for (Alien alien : ALIENS) {
            if (!alien.dimensionId().equals(dimensionId)) {
                continue;
            }
            roll -= alien.weight();
            if (roll <= 0) {
                return Optional.of(alien);
            }
        }
        return Optional.empty();
    }

    public static Set<SlimefunItemId> survivalDropIds() {
        return ALIENS.stream()
                .flatMap(a -> a.drops().stream())
                .map(Drop::item)
                .collect(Collectors.toUnmodifiableSet());
    }

    private static Alien alien(
            String id, String dimensionId, String entityId, List<Drop> drops, double weight) {
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(entityId));
        return new Alien(id, dimensionId, type, drops, weight);
    }
}