package io.github.imazere.infinityexpansion.tools;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** FN-style milestone attribute JSON for infinity armor (stacks per milestone). */
public final class IeInfinityArmorAttributes {
    private static final Map<String, JsonObject> BY_PIECE = new ConcurrentHashMap<>();

    static {
        load(Gear.INFINITY_CROWN.path());
        load(Gear.INFINITY_CHESTPLATE.path());
        load(Gear.INFINITY_LEGGINGS.path());
        load(Gear.INFINITY_BOOTS.path());
    }

    private IeInfinityArmorAttributes() {}

    public static boolean attributesWired() {
        return BY_PIECE.containsKey(Gear.INFINITY_CROWN.path())
                && BY_PIECE.get(Gear.INFINITY_CROWN.path()).has("level-5")
                && BY_PIECE.containsKey(Gear.INFINITY_BOOTS.path());
    }

    public static boolean isArmor(SlimefunItemId id) {
        return id.equals(Gear.INFINITY_CROWN)
                || id.equals(Gear.INFINITY_CHESTPLATE)
                || id.equals(Gear.INFINITY_LEGGINGS)
                || id.equals(Gear.INFINITY_BOOTS);
    }

    public static int milestoneCount(int level) {
        return level < 5 ? 0 : (level / 5);
    }

    public static JsonObject levelBlock(SlimefunItemId armor, int level) {
        JsonObject root = BY_PIECE.get(armor.path());
        if (root == null) {
            return null;
        }
        return root.getAsJsonObject("level-" + level);
    }

    private static void load(String path) {
        String resource = "/assets/infinityexpansion/ie_armor/" + path + ".json";
        try (var in = IeInfinityArmorAttributes.class.getResourceAsStream(resource)) {
            if (in == null) {
                return;
            }
            JsonObject parsed = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                    .getAsJsonObject();
            BY_PIECE.put(path, parsed);
        } catch (Exception ignored) {
            // test classpath may omit resources until packaged
        }
    }
}