package io.github.imazere.gastronomicon.food;

import java.util.Objects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream GastroStacks food effect parity (SchnTgaiSpock/Gastronomicon). */
public final class GastroUpstreamFoodEffects {
    private GastroUpstreamFoodEffects() {}

    public static void registerEffects(FoodComponent.Builder builder, SlimefunItemId id) {
        Objects.requireNonNull(builder);
        switch (id.path()) {
            case "pbj_sandwich" -> {
                builder.effect(new FoodEffect("minecraft:strength", 1800, 0, 0.5f));
            }
            case "marmalade_sandwich" -> {
                builder.effect(FoodEffect.of("minecraft:strength", 600, 0));
            }
            case "baked_beans_and_toast" -> {
                builder.effect(new FoodEffect("minecraft:resistance", 1800, 0, 0.5f));
            }
            case "avocado_toast" -> {
                builder.effect(new FoodEffect("minecraft:resistance", 1800, 0, 0.5f));
            }
            case "tuna_sandwich" -> {
                builder.effect(FoodEffect.of("minecraft:resistance", 600, 0));
            }
            case "breakfast_sandwich" -> {
                builder.effect(new FoodEffect("minecraft:regeneration", 1800, 0, 0.5f));
            }
            case "ham_sandwich" -> {
                builder.effect(FoodEffect.of("minecraft:regeneration", 600, 0));
            }
            case "egg_salad_sandwich" -> {
                builder.effect(FoodEffect.of("minecraft:speed", 600, 0));
            }
            case "roast_beef_sandwich" -> {
                builder.effect(new FoodEffect("minecraft:speed", 1800, 0, 0.5f));
            }
            case "greek_salad" -> {
                builder.effect(FoodEffect.of("minecraft:absorption", 600, 0));
            }
            case "caesar_salad" -> {
                builder.effect(FoodEffect.of("minecraft:absorption", 600, 0));
            }
            case "fiddlehead_salad" -> {
                builder.effect(FoodEffect.of("minecraft:absorption", 600, 0));
            }
            case "fried_shrimp" -> {
                builder.effect(FoodEffect.of("minecraft:absorption", 600, 0));
            }
            case "tempura_shrimp" -> {
                builder.effect(FoodEffect.of("minecraft:absorption", 600, 0));
            }
            case "tempura_broccoli" -> {
                builder.effect(FoodEffect.of("minecraft:absorption", 600, 0));
            }
            case "glowing_squid_ink_pasta" -> {
                builder.effect(FoodEffect.of("minecraft:glowing", 2400, 0));
            }
            case "tuna_casserole" -> {
                builder.effect(FoodEffect.of("minecraft:resistance", 400, 1));
            }
            case "lentil_soup" -> {
                builder.effect(FoodEffect.of("minecraft:saturation", 100, 0));
            }
            case "beef_and_lentil_soup" -> {
                builder.effect(FoodEffect.of("minecraft:saturation", 200, 1));
            }
            case "butter_chicken" -> {
                builder.effect(FoodEffect.of("minecraft:strength", 600, 0));
            }
            case "butter_chicken_with_naan_bread" -> {
                builder.effect(FoodEffect.of("minecraft:strength", 600, 1));
            }
            case "curry_rice" -> {
                builder.effect(FoodEffect.of("minecraft:strength", 600, 0));
            }
            case "lemon_tart" -> {
                builder.effect(FoodEffect.of("minecraft:speed", 2400, 0));
            }
            case "enchanted_golden_carrot" -> {
                builder.effect(FoodEffect.of("minecraft:night_vision", 18000, 0));
            }
            case "enchanted_glistering_melon_slice" -> {
                builder.effect(FoodEffect.of("minecraft:regeneration", 2400, 0));
            }
            case "v7" -> {
                builder.effect(FoodEffect.of("minecraft:regeneration", 400, 0));
            }
            case "red_wine" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 1200, 2));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            case "beer" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 1200, 2));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            case "apple_cider" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 1200, 2));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            case "rice_wine" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 1200, 2));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            case "vodka" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 2400, 4));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            case "rum" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 2400, 4));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            case "whiskey" -> {
                builder.effect(FoodEffect.of("minecraft:nausea", 2400, 4));
                builder.effect(FoodEffect.of("minecraft:strength", 900, 0));
                builder.effect(FoodEffect.of("minecraft:resistance", 900, 0));
            }
            default -> {}
        }
    }

    public static void applyExtras(Player player, SlimefunItemId id) {
        switch (id.path()) {
            case "greek_salad" -> {
                player.heal(1f);
            }
            case "caesar_salad" -> {
                player.heal(1f);
            }
            case "fiddlehead_salad" -> {
                player.heal(1f);
            }
            case "enchanted_golden_carrot" -> {
                removeEffect(player, "minecraft:blindness");
                removeEffect(player, "minecraft:blindness");
            }
            case "enchanted_glistering_melon_slice" -> {
                removeEffect(player, "minecraft:poison");
            }
            default -> {}
        }
    }

    private static void addEffect(Player player, String potionId, int ticks, int amp) {
        BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(potionId))
                .ifPresent(h -> player.addEffect(new MobEffectInstance(h, ticks, amp)));
    }

    private static void removeEffect(Player player, String potionId) {
        BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(potionId)).ifPresent(player::removeEffect);
    }
}
