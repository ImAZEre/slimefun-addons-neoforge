package io.github.imazere.gastronomicon.world;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registers upstream {@code WildHarvestListener.setup()} block and mob tables. */
public final class GastroWildHarvestCatalog {
  private static final Map<Block, Map<GastroClimate, WeightedGastroLoot>> CLIMATE_BLOCKS = new HashMap<>();
  private static final Map<Block, WeightedGastroLoot> BLOCKS = new HashMap<>();
  private static final Map<EntityType<?>, WeightedGastroLoot> MOBS = new HashMap<>();

  static {
    WeightedGastroLoot dryGrass =
        new WeightedGastroLoot()
            .add(
                Crops.CASSAVA,
                Crops.LENTILS,
                Crops.CUMIN_SEEDS,
                Crops.HONEYDEW_MELON_SEEDS,
                Crops.SORGHUM_SEEDS);
    WeightedGastroLoot temperateGrass =
        new WeightedGastroLoot()
            .add(
                6,
                RemainingDishes.RICE,
                Crops.OATS,
                Crops.SOYBEANS,
                Crops.BARLEY_SEEDS,
                Crops.RYE_SEEDS,
                Crops.SORGHUM_SEEDS)
            .add(
                4,
                Crops.TURNIP_SEEDS,
                Crops.RED_BEANS,
                Crops.CANTALOUPE_SEEDS,
                Crops.HONEYDEW_MELON_SEEDS,
                Crops.SESAME_SEEDS,
                Crops.PEANUTS,
                Crops.BEANS,
                Crops.PEAS)
            .add(
                3,
                Crops.BOK_CHOY_SEEDS,
                Crops.CUCUMBER_SEEDS,
                Crops.BASIL_SEEDS,
                Crops.SPINACH_SEEDS,
                Crops.MINT_SEEDS,
                Crops.CHILI_PEPPER_SEEDS,
                Crops.PARSLEY_SEEDS,
                Crops.CASSAVA,
                Crops.LENTILS,
                Crops.ASPARAGUS_SEEDS,
                Crops.GREEN_ONION_SEEDS,
                Crops.CAULIFLOWER_SEEDS,
                Crops.AVOCADO_PIT,
                Crops.TURMERIC,
                Crops.CUMIN_SEEDS,
                Crops.VANILLA_PLANT)
            .add(2, Crops.LYCHEE_SAPLING, Crops.BANANA_SAPLING);
    WeightedGastroLoot coldGrass =
        new WeightedGastroLoot()
            .add(6, Crops.QUINOA, Crops.OATS, Crops.RYE_SEEDS)
            .add(4, Crops.TURNIP_SEEDS, Crops.SQUASH_SEEDS, Crops.PEAS)
            .add(3, Crops.CELERY, Crops.BROCCOLI_SEEDS, Crops.BRUSSLES_SPROUTS)
            .add(2, Crops.LYCHEE_SAPLING);
    WeightedGastroLoot snowyGrass = new WeightedGastroLoot().add(Crops.RYE_SEEDS);
    WeightedGastroLoot fern = new WeightedGastroLoot().add(Crops.FIDDLEHEADS);
    WeightedGastroLoot dirt =
        new WeightedGastroLoot()
            .add(Crops.ENOKI_MUSHROOMS, Crops.KING_OYSTER_MUSHROOM, Crops.BUTTON_MUSHROOM);
    WeightedGastroLoot podzol =
        new WeightedGastroLoot()
            .add(4, Crops.ENOKI_MUSHROOMS, Crops.KING_OYSTER_MUSHROOM, Crops.BUTTON_MUSHROOM)
            .add(Crops.TRUFFLE);
    WeightedGastroLoot seagrass = new WeightedGastroLoot().add(Crops.CLAM);

    registerClimate(Blocks.SHORT_GRASS, GastroClimate.DRY, dryGrass);
    registerClimate(Blocks.TALL_GRASS, GastroClimate.DRY, dryGrass);
    registerClimate(Blocks.SHORT_GRASS, GastroClimate.TEMPERATE, temperateGrass);
    registerClimate(Blocks.TALL_GRASS, GastroClimate.TEMPERATE, temperateGrass);
    registerClimate(Blocks.SHORT_GRASS, GastroClimate.COLD, coldGrass);
    registerClimate(Blocks.TALL_GRASS, GastroClimate.COLD, coldGrass);
    registerClimate(Blocks.SHORT_GRASS, GastroClimate.SNOWY, snowyGrass);
    registerClimate(Blocks.TALL_GRASS, GastroClimate.SNOWY, snowyGrass);

    register(Blocks.FERN, fern);
    register(Blocks.LARGE_FERN, fern);
    register(Blocks.DIRT, dirt);
    register(Blocks.GRASS_BLOCK, dirt);
    register(Blocks.ROOTED_DIRT, dirt);
    register(Blocks.MYCELIUM, dirt);
    register(Blocks.PODZOL, podzol);
    register(Blocks.SEAGRASS, seagrass);

    registerMob("squid", Crops.RAW_SQUID);
    registerMob("guardian", Crops.GUARDIAN_FIN);
    registerMob("elder_guardian", Crops.GUARDIAN_FIN);
    registerMob("goat", Crops.RAW_CHEVON);
    registerMob("salmon", Crops.SALMON_ROE);
  }

  private GastroWildHarvestCatalog() {}

  public static WeightedGastroLoot blockLoot(Block block, GastroClimate climate) {
    Map<GastroClimate, WeightedGastroLoot> byClimate = CLIMATE_BLOCKS.get(block);
    if (byClimate != null) {
      WeightedGastroLoot loot = byClimate.get(climate);
      if (loot != null) {
        return loot;
      }
    }
    return BLOCKS.get(block);
  }

  public static WeightedGastroLoot mobLoot(EntityType<?> type) {
    return MOBS.get(type);
  }

  public static boolean hasBlockLoot(Block block) {
    return CLIMATE_BLOCKS.containsKey(block) || BLOCKS.containsKey(block);
  }

  /** Every gastro item that wild harvest block or mob tables can drop. */
  public static Set<SlimefunItemId> allWorldDropIds() {
    LinkedHashSet<SlimefunItemId> ids = new LinkedHashSet<>();
    for (Map<GastroClimate, WeightedGastroLoot> byClimate : CLIMATE_BLOCKS.values()) {
      for (WeightedGastroLoot loot : byClimate.values()) {
        ids.addAll(loot.ids());
      }
    }
    for (WeightedGastroLoot loot : BLOCKS.values()) {
      ids.addAll(loot.ids());
    }
    for (WeightedGastroLoot loot : MOBS.values()) {
      ids.addAll(loot.ids());
    }
    return Set.copyOf(ids);
  }

  private static void register(Block block, WeightedGastroLoot loot) {
    BLOCKS.put(block, loot);
  }

  private static void registerClimate(Block block, GastroClimate climate, WeightedGastroLoot loot) {
    CLIMATE_BLOCKS.computeIfAbsent(block, ignored -> new EnumMap<>(GastroClimate.class)).put(climate, loot);
  }

  private static void registerMob(String id, SlimefunItemId drop) {
    EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse("minecraft:" + id));
    if (type != null) {
      MOBS.put(type, new WeightedGastroLoot().add(drop));
    }
  }
}