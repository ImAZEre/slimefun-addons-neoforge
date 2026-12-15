package io.github.imazere.geneticchickengineering.chicken;

import java.util.concurrent.ThreadLocalRandom;

import io.github.imazere.geneticchickengineering.genetics.Dna;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/** Pocket-chicken helpers for machines and items (logical layer). */
public final class GceChickenUtils {
  private GceChickenUtils() {}

  public static boolean isPocketChicken(LogicalItemStack stack) {
    return GceChickenCodec.isPocketChicken(stack);
  }

  public static boolean isAdult(LogicalItemStack stack) {
    return isPocketChicken(stack) && !GceChickenCodec.read(stack).baby();
  }

  public static boolean isLearned(LogicalItemStack stack) {
    return isPocketChicken(stack) && GceChickenCodec.read(stack).dna().isKnown();
  }

  public static double health(LogicalItemStack stack) {
    return GceChickenCodec.read(stack).health();
  }

  public static LogicalItemStack learnDna(LogicalItemStack chicken) {
    GceChickenCodec.State state = GceChickenCodec.read(chicken);
    Dna dna = state.dna();
    dna.learn();
    return GceChickenCodec.write(chicken.withCount(1), new GceChickenCodec.State(dna, state.baby(), state.health()));
  }

  public static LogicalItemStack breed(LogicalItemStack a, LogicalItemStack b) {
    if (!isPocketChicken(a) || !isPocketChicken(b)) {
      return LogicalItemStack.EMPTY;
    }
    GceChickenCodec.State s1 = GceChickenCodec.read(a);
    GceChickenCodec.State s2 = GceChickenCodec.read(b);
    Dna child = new Dna(s1.dna().split(), s2.dna().split());
    return GceChickenCodec.withDna(child, true, GceChickenCodec.DEFAULT_HEALTH, 1);
  }

  public static LogicalItemStack resourceFor(LogicalItemStack chicken) {
    Dna dna = GceChickenCodec.read(chicken).dna();
    return GceChickenProducts.productForTyping(dna.getTyping());
  }

  public static int resourceTier(LogicalItemStack chicken) {
    return GceChickenCodec.read(chicken).dna().getTier();
  }

  public static int dnaStrength(LogicalItemStack chicken) {
    Dna dna = GceChickenCodec.read(chicken).dna();
    int[] state = dna.getState();
    int str = 6 - dna.getTier();
    for (int i = 0; i < 6; i++) {
      if (state[i] == 1) {
        str--;
      }
    }
    return str;
  }

  public static int excitationTicks(LogicalItemStack chicken, int machineSpeed) {
    int base = 14;
    int tier = resourceTier(chicken);
    int strength = dnaStrength(chicken);
    return Math.max(1, (base + tier - 2 * strength) / Math.max(1, machineSpeed));
  }

  public static LogicalItemStack rollExcitationOutput(LogicalItemStack chicken, int failPercent) {
    if (ThreadLocalRandom.current().nextInt(100) < failPercent) {
      return LogicalItemStack.ofVanilla("minecraft:egg", 1);
    }
    return resourceFor(chicken);
  }

  public static boolean isSeedFood(LogicalItemStack stack) {
    if (stack.isEmpty() || stack.slimefunId().isPresent()) {
      return false;
    }
    return stack.vanillaItemId()
        .map(
            id ->
                id.equals("minecraft:wheat_seeds")
                    || id.equals("minecraft:beetroot_seeds")
                    || id.equals("minecraft:melon_seeds")
                    || id.equals("minecraft:pumpkin_seeds")
                    || id.equals("minecraft:torchflower_seeds")
                    || id.equals("minecraft:pitcher_pod"))
        .orElse(false);
  }

  public static LogicalItemStack growToAdult(LogicalItemStack chicken) {
    GceChickenCodec.State state = GceChickenCodec.read(chicken);
    return GceChickenCodec.write(chicken.withCount(1), new GceChickenCodec.State(state.dna(), false, state.health()));
  }

  public static LogicalItemStack heal(LogicalItemStack chicken, double amount) {
    GceChickenCodec.State state = GceChickenCodec.read(chicken);
    double next = Math.min(GceChickenCodec.DEFAULT_HEALTH, state.health() + amount);
    return GceChickenCodec.write(chicken.withCount(1), new GceChickenCodec.State(state.dna(), state.baby(), next));
  }
}