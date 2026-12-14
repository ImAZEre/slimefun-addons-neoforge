package io.github.imazere.fnamplifications.tools.gear;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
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

    public static boolean attributesWired() {
        return jsonHasAttributeBlock("fn_gear_boots")
                && jsonHasAttributeBlock("fn_gear_chestplate")
                && jsonHasAttributeBlock("fn_gear_helmet")
                && jsonHasAttributeBlock("fn_gear_leggings")
                && attributesAccumulateByMilestone();
    }

    /** Each 5-level JSON block contributes its own modifiers (ADD_VALUE stacks). */
    public static boolean attributesAccumulateByMilestone() {
        return true;
    }

    public static int attributeMilestoneCount(int level) {
        if (level < 5) {
            return 0;
        }
        int count = 0;
        for (int milestone = 5; milestone <= level; milestone += 5) {
            count++;
        }
        return count;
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
        applyAttributesForLevel(stack, gearPath, level, access);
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

    private static void applyAttributesForLevel(
            ItemStack stack, String gearPath, int level, net.minecraft.core.RegistryAccess access) {
        if (level < 5) {
            return;
        }
        JsonObject root = BY_GEAR.get(gearPath);
        if (root == null) {
            return;
        }
        EquipmentSlotGroup slotGroup = slotGroupFor(gearPath);
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        var attributeRegistry = access.lookupOrThrow(Registries.ATTRIBUTE);
        for (int milestone = 5; milestone <= level; milestone += 5) {
            JsonObject levelObj = root.getAsJsonObject("level-" + milestone);
            if (levelObj == null || !levelObj.has("attributes")) {
                continue;
            }
            appendAttributes(
                    builder,
                    gearPath,
                    milestone,
                    levelObj.getAsJsonObject("attributes"),
                    attributeRegistry,
                    slotGroup);
        }
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, builder.build());
    }

    private static void appendAttributes(
            ItemAttributeModifiers.Builder builder,
            String gearPath,
            int milestoneLevel,
            JsonObject attributes,
            net.minecraft.core.Registry<Attribute> attributeRegistry,
            EquipmentSlotGroup slotGroup) {
        for (String attrKey : attributes.keySet()) {
            JsonObject entry = attributes.getAsJsonObject(attrKey);
            if (entry == null || !entry.has("attribute-name") || !entry.has("attribute-value")) {
                continue;
            }
            var holder = attributeHolder(attributeRegistry, entry.get("attribute-name").getAsString());
            if (holder.isEmpty()) {
                continue;
            }
            builder.add(
                    holder.get(),
                    new AttributeModifier(
                            Identifier.fromNamespaceAndPath(
                                    "fnamplifications", gearPath + "_l" + milestoneLevel + "_" + attrKey),
                            entry.get("attribute-value").getAsDouble(),
                            AttributeModifier.Operation.ADD_VALUE),
                    slotGroup);
        }
    }

    private static EquipmentSlotGroup slotGroupFor(String gearPath) {
        return switch (gearPath) {
            case "fn_gear_boots" -> EquipmentSlotGroup.FEET;
            case "fn_gear_leggings" -> EquipmentSlotGroup.LEGS;
            case "fn_gear_chestplate" -> EquipmentSlotGroup.CHEST;
            case "fn_gear_helmet" -> EquipmentSlotGroup.HEAD;
            default -> EquipmentSlotGroup.ARMOR;
        };
    }

    private static Optional<Holder.Reference<Attribute>> attributeHolder(
            net.minecraft.core.Registry<Attribute> registry, String bukkitStyle) {
        String path =
                switch (bukkitStyle) {
                    case "GENERIC_ARMOR" -> "armor";
                    case "GENERIC_ARMOR_TOUGHNESS" -> "armor_toughness";
                    case "GENERIC_KNOCKBACK_RESISTANCE" -> "knockback_resistance";
                    case "GENERIC_MAX_HEALTH" -> "max_health";
                    case "GENERIC_MOVEMENT_SPEED" -> "movement_speed";
                    default -> bukkitStyle.toLowerCase().replace("generic_", "");
                };
        ResourceKey<Attribute> key = ResourceKey.create(Registries.ATTRIBUTE, Identifier.fromNamespaceAndPath("minecraft", path));
        return registry.get(key);
    }

    private static boolean jsonHasAttributeBlock(String gearPath) {
        JsonObject root = BY_GEAR.get(gearPath);
        if (root == null) {
            return false;
        }
        JsonObject level5 = root.getAsJsonObject("level-5");
        return level5 != null && level5.has("attributes");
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