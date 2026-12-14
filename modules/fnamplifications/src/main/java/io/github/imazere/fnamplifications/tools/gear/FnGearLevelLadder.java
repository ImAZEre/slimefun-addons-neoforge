package io.github.imazere.fnamplifications.tools.gear;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code fn-gear-level-settings} / default_ench JSON applied on level sync. */
public final class FnGearLevelLadder {
    private static final Map<String, JsonObject> BY_GEAR = new ConcurrentHashMap<>();

    static {
        load("fn_gear_boots");
        load("fn_gear_chestplate");
        load("fn_gear_helmet");
        load("fn_gear_leggings");
    }

    private FnGearLevelLadder() {}

    public static boolean isLoaded(String gearPath) {
        return BY_GEAR.containsKey(gearPath);
    }

    public static boolean isLoaded(SlimefunItemId id) {
        return id != null && isLoaded(id.path());
    }

    public static void syncPiece(ItemStack stack, String gearPath, int level, net.minecraft.core.RegistryAccess access) {
        JsonObject root = BY_GEAR.get(gearPath);
        if (root == null || stack.isEmpty() || level < 1) {
            return;
        }
        JsonObject levelObj = root.getAsJsonObject("level-" + level);
        if (levelObj == null) {
            return;
        }
        applyEnchant(stack, levelObj, access);
    }

    private static void applyEnchant(ItemStack stack, JsonObject levelObj, net.minecraft.core.RegistryAccess access) {
        if (!levelObj.has("enchantment-name") || !levelObj.has("enchantment-level")) {
            return;
        }
        Optional<ResourceKey<Enchantment>> key = enchantKey(levelObj.get("enchantment-name").getAsString());
        if (key.isEmpty()) {
            return;
        }
        int enchLevel = levelObj.get("enchantment-level").getAsInt();
        var registry = access.lookupOrThrow(Registries.ENCHANTMENT);
        var holder = registry.getOrThrow(key.get());
        ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        mutable.set(holder, enchLevel);
        stack.set(DataComponents.ENCHANTMENTS, mutable.toImmutable());
    }

    private static Optional<ResourceKey<Enchantment>> enchantKey(String bukkitStyle) {
        String path = bukkitStyle.trim().toLowerCase().replace(' ', '_');
        return Optional.of(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("minecraft:" + path)));
    }

    private static void load(String gearPath) {
        String resource = "/json/" + gearPath + "_default_ench.json";
        try (var in = FnGearLevelLadder.class.getResourceAsStream(resource)) {
            if (in == null) {
                return;
            }
            JsonElement parsed = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            if (parsed.isJsonObject()) {
                BY_GEAR.put(gearPath, parsed.getAsJsonObject());
            }
        } catch (Exception ignored) {
            // missing resource keeps gearPath unloaded
        }
    }
}