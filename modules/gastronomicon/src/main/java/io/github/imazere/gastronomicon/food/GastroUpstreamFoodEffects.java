package io.github.imazere.gastronomicon.food;

import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream GastroStacks food effects (SchnTgaiSpock/Gastronomicon FoodEffect).
 * Potions go on {@link FoodComponent}; heal/warm/teleport/remove run at eat time.
 */
public final class GastroUpstreamFoodEffects {
    private static final double PERFECT_HEALTH = 1.25;
    private static final double PERFECT_WARM = 1.5;
    private static final double PERFECT_TELEPORT = 1.25;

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
            case "roast_beef_sandwich" -> {
                builder.effect(new FoodEffect("minecraft:speed", 1800, 0, 0.5f));
            }
            case "egg_salad_sandwich" -> {
                builder.effect(FoodEffect.of("minecraft:speed", 600, 0));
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

    public static void applyExtras(Player player, SlimefunItemId id, boolean perfect) {
        switch (id.path()) {
            case "greek_salad" -> {
                heal(player, 1, perfect);
            }
            case "caesar_salad" -> {
                heal(player, 1, perfect);
            }
            case "fiddlehead_salad" -> {
                heal(player, 1, perfect);
            }
            case "chicken_pesto_pasta" -> {
                removeEffect(player, "minecraft:weakness");
            }
            case "chicken_ravioli" -> {
                removeEffect(player, "minecraft:weakness");
            }
            case "mushroom_ravioli" -> {
                removeEffect(player, "minecraft:weakness");
            }
            case "oatmeal" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:hunger");
            }
            case "barley_porridge" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:hunger");
            }
            case "congee" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:hunger");
            }
            case "chicken_soup" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:hunger");
            }
            case "chicken_and_quinoa_soup" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:hunger");
            }
            case "chicken_noodle_soup" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:wither");
                removeEffect(player, "minecraft:hunger");
            }
            case "chicken_noodle_soup_with_bok_choy" -> {
                removeEffect(player, "minecraft:poison");
                removeEffect(player, "minecraft:wither");
                removeEffect(player, "minecraft:hunger");
            }
            case "split_pea_soup" -> {
                removeEffect(player, "minecraft:nausea");
            }
            case "ham_and_split_pea_soup" -> {
                removeEffect(player, "minecraft:nausea");
            }
            case "carrot_soup" -> {
                removeEffect(player, "minecraft:blindness");
            }
            case "mushroom_barley_soup" -> {
                warm(player, 70, perfect);
            }
            case "chicken_barley_soup" -> {
                warm(player, 70, perfect);
            }
            case "beef_barley_soup" -> {
                warm(player, 70, perfect);
            }
            case "cream_of_mushroom_soup" -> {
                heal(player, 2, perfect);
            }
            case "cream_of_broccoli_soup" -> {
                heal(player, 2, perfect);
            }
            case "cream_of_asparagus_soup" -> {
                heal(player, 2, perfect);
            }
            case "cream_of_cauliflower_soup" -> {
                heal(player, 2, perfect);
            }
            case "miso_soup" -> {
                warm(player, 50, perfect);
            }
            case "guardian_fin_soup" -> {
                warm(player, 50, perfect);
            }
            case "beef_stew" -> {
                warm(player, 140, perfect);
            }
            case "clam_stew" -> {
                warm(player, 50, perfect);
            }
            case "crab_hotpot" -> {
                warm(player, 140, perfect);
            }
            case "rice_omelette" -> {
                heal(player, 1, perfect);
            }
            case "beef_udon" -> {
                heal(player, 2, perfect);
            }
            case "chicken_udon" -> {
                heal(player, 2, perfect);
            }
            case "vegetable_udon" -> {
                heal(player, 2, perfect);
            }
            case "chorus_ice_cream" -> {
                teleport(player, 5, perfect);
            }
            case "chorus_pie" -> {
                teleport(player, 5, perfect);
            }
            case "enchanted_golden_carrot" -> {
                removeEffect(player, "minecraft:darkness");
                removeEffect(player, "minecraft:blindness");
            }
            case "enchanted_glistering_melon_slice" -> {
                removeEffect(player, "minecraft:wither");
                removeEffect(player, "minecraft:poison");
            }
            default -> {}
        }
    }

    private static void heal(Player player, int health, boolean perfect) {
        int amount = Math.max(health, 1);
        if (perfect) {
            amount = (int) Math.ceil(amount * PERFECT_HEALTH);
        }
        player.heal((float) amount);
    }

    private static void warm(Player player, int ticks, boolean perfect) {
        int amount = Math.max(ticks, 1);
        if (perfect) {
            amount = (int) Math.ceil(amount * PERFECT_WARM);
        }
        player.setTicksFrozen(Math.max(player.getTicksFrozen() - amount, 0));
    }

    private static void teleport(Player player, int radius, boolean perfect) {
        int r = Mth.clamp(radius, 1, 10);
        if (perfect) {
            r = (int) Math.ceil(r * PERFECT_TELEPORT);
        }
        Level level = player.level();
        RandomSource random = player.getRandom();
        BlockPos origin = player.blockPosition();
        int tries = 10 + r * r * r;
        for (int i = 0; i < tries; i++) {
            int x = origin.getX() + random.nextInt(r);
            int y = origin.getY() + random.nextInt(r);
            int z = origin.getZ() + random.nextInt(r);
            BlockPos feet = new BlockPos(x, y, z);
            BlockState below = level.getBlockState(feet.below());
            if (!below.getCollisionShape(level, feet.below()).isEmpty()
                    && level.getBlockState(feet).isAir()
                    && level.getBlockState(feet.above()).isAir()) {
                Vec3 facing = player.getLookAngle();
                player.teleportTo(x + 0.5, y, z + 0.5);
                player.setYRot(player.getYRot());
                player.setXRot(player.getXRot());
                player.setDeltaMovement(facing.x * 0, player.getDeltaMovement().y, facing.z * 0);
                level.playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT,
                        SoundSource.PLAYERS, 1.0f, 1.0f);
                return;
            }
        }
        level.playSound(null, player.blockPosition(), SoundEvents.ENDERMITE_AMBIENT,
                SoundSource.PLAYERS, 1.0f, 1.0f);
    }

    private static void removeEffect(Player player, String potionId) {
        BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(potionId)).ifPresent(player::removeEffect);
    }
}
