package io.github.imazere.gastronomicon.machines;

import java.util.Optional;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** PDC-style payload for which gastro dish a chef android crafts (upstream {@code GastroKeys.CHEF_ANDROID_FOOD}). */
public final class GastroChefAndroidData {
    private static final String FOOD_KEY = "chef_android_food";

    private GastroChefAndroidData() {}

    public static void writeFood(ItemStack stack, SlimefunItemId food) {
        CompoundTag tag = new CompoundTag();
        tag.putString(FOOD_KEY, food.namespace() + ":" + food.path());
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }

    public static Optional<SlimefunItemId> readFood(ItemStack stack) {
        if (stack.isEmpty() || !stack.has(DataComponents.CUSTOM_DATA)) {
            return Optional.empty();
        }
        CompoundTag tag = stack.get(DataComponents.CUSTOM_DATA).copyTag();
        Optional<String> raw = tag.getString(FOOD_KEY);
        if (raw.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(SlimefunItemId.parse(raw.get()));
    }
}