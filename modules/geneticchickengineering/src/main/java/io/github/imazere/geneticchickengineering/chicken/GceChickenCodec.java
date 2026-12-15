package io.github.imazere.geneticchickengineering.chicken;

import io.github.imazere.geneticchickengineering.genetics.Dna;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Packs pocket-chicken genetics into {@link LogicalItemStack#itemCharge()} for menu/world bridging. */
public final class GceChickenCodec {
  public static final double DEFAULT_HEALTH = 4.0d;
  private static final int HEALTH_STEPS = 16;

  private GceChickenCodec() {}

  public record State(Dna dna, boolean baby, double health) {}

  public static boolean isPocketChicken(LogicalItemStack stack) {
    return stack.slimefunId().filter(UpstreamGce.POCKET_CHICKEN::equals).isPresent()
        && !stack.isEmpty();
  }

  public static State read(LogicalItemStack stack) {
    if (!isPocketChicken(stack)) {
      throw new IllegalArgumentException("not a pocket chicken");
    }
    if (stack.itemCharge().isEmpty()) {
      return new State(new Dna(), true, DEFAULT_HEALTH);
    }
    int bits = Float.floatToRawIntBits((float) stack.itemCharge().getAsDouble());
    int[] dnaState = new int[7];
    for (int i = 0; i < 6; i++) {
      dnaState[i] = (bits >> (i * 2)) & 0x3;
    }
    dnaState[6] = (bits >> 12) & 0x1;
    boolean baby = ((bits >> 13) & 0x1) == 1;
    int healthIx = (bits >> 14) & 0xF;
    double health = healthIx * (DEFAULT_HEALTH / HEALTH_STEPS);
    return new State(new Dna(dnaState), baby, health);
  }

  public static LogicalItemStack write(LogicalItemStack base, State state) {
    SlimefunItemId id =
        base.slimefunId().orElseThrow(() -> new IllegalArgumentException("need slimefun id"));
    if (!UpstreamGce.POCKET_CHICKEN.equals(id)) {
      throw new IllegalArgumentException("not pocket chicken id");
    }
    int bits = 0;
    int[] dnaState = state.dna().getState();
    for (int i = 0; i < 6; i++) {
      bits |= (dnaState[i] & 0x3) << (i * 2);
    }
    bits |= (dnaState[6] & 0x1) << 12;
    if (state.baby()) {
      bits |= 1 << 13;
    }
    int healthIx =
        Math.min(
            HEALTH_STEPS,
            Math.max(0, Math.round((float) (state.health() / DEFAULT_HEALTH * HEALTH_STEPS))));
    bits |= (healthIx & 0xF) << 14;
    float charge = Float.intBitsToFloat(bits);
    LogicalItemStack out = LogicalItemStack.ofSlimefun(id, Math.max(1, base.count()));
    return out.withCharge(charge);
  }

  public static LogicalItemStack freshCapture(int count) {
    return write(
        LogicalItemStack.ofSlimefun(UpstreamGce.POCKET_CHICKEN, count),
        new State(new Dna(), true, DEFAULT_HEALTH));
  }

  public static LogicalItemStack withDna(Dna dna, boolean baby, double health, int count) {
    return write(
        LogicalItemStack.ofSlimefun(UpstreamGce.POCKET_CHICKEN, count),
        new State(dna, baby, health));
  }
}