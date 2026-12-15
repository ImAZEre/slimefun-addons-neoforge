package io.github.imazere.infinityexpansion.tools;

import java.util.Optional;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import com.google.gson.JsonObject;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Applies milestone infinity armor stats onto worn ItemStacks (FN-style stacking). */
public final class IeInfinityArmorLadder {
    private static final int DEFAULT_SYNC_LEVEL = 10;

    private IeInfinityArmorLadder() {}

    public static void syncPiece(
            ItemStack stack, SlimefunItemId armorId, int level, net.minecraft.core.RegistryAccess access) {
        if (stack == null || armorId == null || level < 1 || !IeInfinityArmorAttributes.isArmor(armorId)) {
            return;
        }
        ItemAttributeModifiers mods = modifiersForLevel(armorId, level, access);
        if (mods != null) {
            stack.set(DataComponents.ATTRIBUTE_MODIFIERS, mods);
        }
    }

    public static ItemAttributeModifiers modifiersForLevel(
            SlimefunItemId armorId, int level, net.minecraft.core.RegistryAccess access) {
        if (armorId == null || level < 1 || !IeInfinityArmorAttributes.isArmor(armorId)) {
            return null;
        }
        if (level < 5) {
            return null;
        }
        EquipmentSlotGroup slotGroup = slotGroupFor(armorId);
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        Registry<Attribute> attributeRegistry = access.lookupOrThrow(Registries.ATTRIBUTE);
        for (int milestone = 5; milestone <= level; milestone += 5) {
            JsonObject block = IeInfinityArmorAttributes.levelBlock(armorId, milestone);
            if (block == null) {
                continue;
            }
            appendFlatStat(builder, attributeRegistry, slotGroup, armorId, milestone, "armor", block);
            appendFlatStat(builder, attributeRegistry, slotGroup, armorId, milestone, "armor-toughness", block);
        }
        return builder.build();
    }

    public static void syncPiece(ItemStack stack, SlimefunItemId armorId, net.minecraft.core.RegistryAccess access) {
        syncPiece(stack, armorId, DEFAULT_SYNC_LEVEL, access);
    }

    public static int modifierCount(ItemStack stack) {
        var mods = stack.get(DataComponents.ATTRIBUTE_MODIFIERS);
        if (mods == null) {
            return 0;
        }
        return mods.modifiers().size();
    }

    public static double armorTotal(ItemStack stack, net.minecraft.core.RegistryAccess access) {
        var mods = stack.get(DataComponents.ATTRIBUTE_MODIFIERS);
        if (mods == null) {
            return 0;
        }
        ResourceKey<Attribute> armorKey =
                ResourceKey.create(Registries.ATTRIBUTE, Identifier.fromNamespaceAndPath("minecraft", "armor"));
        Optional<Holder.Reference<Attribute>> holder = access.lookupOrThrow(Registries.ATTRIBUTE).get(armorKey);
        if (holder.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (ItemAttributeModifiers.Entry entry : mods.modifiers()) {
            if (entry.attribute().equals(holder.get())) {
                sum += entry.modifier().amount();
            }
        }
        return sum;
    }

    private static void appendFlatStat(
            ItemAttributeModifiers.Builder builder,
            Registry<Attribute> attributeRegistry,
            EquipmentSlotGroup slotGroup,
            SlimefunItemId armorId,
            int milestone,
            String jsonKey,
            JsonObject block) {
        if (!block.has(jsonKey)) {
            return;
        }
        String attrPath =
                switch (jsonKey) {
                    case "armor" -> "armor";
                    case "armor-toughness" -> "armor_toughness";
                    default -> jsonKey.replace('-', '_');
                };
        Optional<Holder.Reference<Attribute>> holder =
                attributeRegistry.get(ResourceKey.create(Registries.ATTRIBUTE, Identifier.fromNamespaceAndPath("minecraft", attrPath)));
        if (holder.isEmpty()) {
            return;
        }
        double value = block.get(jsonKey).getAsDouble();
        builder.add(
                holder.get(),
                new AttributeModifier(
                        Identifier.fromNamespaceAndPath(
                                InfinityExpansion.MOD_ID,
                                armorId.path() + "_l" + milestone + "_" + jsonKey),
                        value,
                        AttributeModifier.Operation.ADD_VALUE),
                slotGroup);
    }

    private static EquipmentSlotGroup slotGroupFor(SlimefunItemId armorId) {
        if (armorId.equals(Gear.INFINITY_BOOTS)) {
            return EquipmentSlotGroup.FEET;
        }
        if (armorId.equals(Gear.INFINITY_LEGGINGS)) {
            return EquipmentSlotGroup.LEGS;
        }
        if (armorId.equals(Gear.INFINITY_CHESTPLATE)) {
            return EquipmentSlotGroup.CHEST;
        }
        if (armorId.equals(Gear.INFINITY_CROWN)) {
            return EquipmentSlotGroup.HEAD;
        }
        return EquipmentSlotGroup.ARMOR;
    }

    public static EquipmentSlot equipmentSlot(SlimefunItemId armorId) {
        if (armorId == null) {
            return null;
        }
        if (armorId.equals(Gear.INFINITY_BOOTS)) {
            return EquipmentSlot.FEET;
        }
        if (armorId.equals(Gear.INFINITY_LEGGINGS)) {
            return EquipmentSlot.LEGS;
        }
        if (armorId.equals(Gear.INFINITY_CHESTPLATE)) {
            return EquipmentSlot.CHEST;
        }
        if (armorId.equals(Gear.INFINITY_CROWN)) {
            return EquipmentSlot.HEAD;
        }
        return null;
    }

}