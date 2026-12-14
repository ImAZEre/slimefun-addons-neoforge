package io.github.imazere.electricspawners.machines;

import java.util.Locale;
import java.util.Map;

/**
 * Maps upstream config mob keys to Minecraft entity type ids for {@link ElectricSpawnerWorld}.
 */
public final class SpawnerEntityIds {
    private static final Map<String, String> ENTITY_IDS = Map.ofEntries(
            Map.entry("BLAZE", "minecraft:blaze"),
            Map.entry("CAVE_SPIDER", "minecraft:cave_spider"),
            Map.entry("CHICKEN", "minecraft:chicken"),
            Map.entry("COW", "minecraft:cow"),
            Map.entry("CREEPER", "minecraft:creeper"),
            Map.entry("ENDERMAN", "minecraft:enderman"),
            Map.entry("ENDERMITE", "minecraft:endermite"),
            Map.entry("GHAST", "minecraft:ghast"),
            Map.entry("GUARDIAN", "minecraft:guardian"),
            Map.entry("HORSE", "minecraft:horse"),
            Map.entry("IRON_GOLEM", "minecraft:iron_golem"),
            Map.entry("MAGMA_CUBE", "minecraft:magma_cube"),
            Map.entry("MUSHROOM_COW", "minecraft:mooshroom"),
            Map.entry("OCELOT", "minecraft:ocelot"),
            Map.entry("PIG", "minecraft:pig"),
            Map.entry("RABBIT", "minecraft:rabbit"),
            Map.entry("SHEEP", "minecraft:sheep"),
            Map.entry("SILVERFISH", "minecraft:silverfish"),
            Map.entry("SKELETON", "minecraft:skeleton"),
            Map.entry("SLIME", "minecraft:slime"),
            Map.entry("SPIDER", "minecraft:spider"),
            Map.entry("SQUID", "minecraft:squid"),
            Map.entry("VILLAGER", "minecraft:villager"),
            Map.entry("WITHER_SKELETON", "minecraft:wither_skeleton"),
            Map.entry("WITCH", "minecraft:witch"),
            Map.entry("WOLF", "minecraft:wolf"),
            Map.entry("ZOMBIE", "minecraft:zombie"));

    /** Upstream {@code config.yml} mob list order. */
    private static final String[] CONFIG_ORDER = {
        "BLAZE", "CAVE_SPIDER", "CHICKEN", "COW", "CREEPER", "ENDERMAN", "ENDERMITE", "GHAST", "GUARDIAN",
        "HORSE", "IRON_GOLEM", "MAGMA_CUBE", "MUSHROOM_COW", "OCELOT", "PIG", "RABBIT", "SHEEP", "SILVERFISH",
        "SKELETON", "SLIME", "SPIDER", "SQUID", "VILLAGER", "WITHER_SKELETON", "WITCH", "WOLF", "ZOMBIE"
    };

    private SpawnerEntityIds() {}

    public static String[] configMobs() {
        return CONFIG_ORDER.clone();
    }

    public static String entityId(String mobKey) {
        String id = ENTITY_IDS.get(mobKey.toUpperCase(Locale.ROOT));
        if (id == null) {
            throw new IllegalArgumentException("unknown mob key: " + mobKey);
        }
        return id;
    }

    public static String logicKey(String mobKey) {
        return "electric_spawner_" + mobKey.toLowerCase(Locale.ROOT);
    }

    /** Vanilla spawn egg id matching {@link #entityId(String)} for shaped ECT crafts. */
    public static String spawnEggItemId(String mobKey) {
        String path = entityId(mobKey).substring("minecraft:".length());
        return "minecraft:" + path + "_spawn_egg";
    }
}