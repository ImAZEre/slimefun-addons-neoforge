package io.github.imazere.geneticchickengineering.chicken;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.AgeableMob;

import io.github.imazere.geneticchickengineering.genetics.Dna;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/** World entity ↔ pocket chicken codec (upstream {@code ChickenUtils} / {@code Keys.CHICKEN_DNA}). */
public final class GceChickenEntityGenetics {
  public static final String PERSISTENT_DNA_KEY = "geneticchickengineering:chicken_dna";
  private static final String TAG_BABY = "geneticchickengineering:chicken_baby";
  private static final String TAG_HEALTH = "geneticchickengineering:chicken_health";

  private GceChickenEntityGenetics() {}

  public static GceChickenCodec.State stateFromPersistentTag(CompoundTag persistent) {
    Dna dna;
    if (persistent.contains(PERSISTENT_DNA_KEY)) {
      String raw = persistent.getString(PERSISTENT_DNA_KEY).orElse("");
      if (raw.length() == 7) {
        dna = new Dna(raw);
      } else {
        dna = new Dna();
      }
    } else {
      dna = new Dna();
    }
    boolean baby = persistent.getBooleanOr(TAG_BABY, true);
    float health = persistent.getFloatOr(TAG_HEALTH, (float) GceChickenCodec.DEFAULT_HEALTH);
    return new GceChickenCodec.State(dna, baby, health);
  }

  public static void writeStateToPersistent(CompoundTag persistent, GceChickenCodec.State state) {
    persistent.putString(PERSISTENT_DNA_KEY, state.dna().getStateString());
    persistent.putBoolean(TAG_BABY, state.baby());
    persistent.putFloat(TAG_HEALTH, (float) state.health());
  }

  /** Read genetics from a world chicken before net capture. */
  public static GceChickenCodec.State captureFromEntity(LivingEntity entity) {
    GceChickenCodec.State tagged = stateFromPersistentTag(entity.getPersistentData());
    boolean baby =
        entity instanceof AgeableMob ageable ? ageable.isBaby() : tagged.baby();
    double health = Math.min(GceChickenCodec.DEFAULT_HEALTH, entity.getHealth());
    if (entity.getPersistentData().contains(PERSISTENT_DNA_KEY)) {
      return new GceChickenCodec.State(tagged.dna(), baby, health);
    }
    return new GceChickenCodec.State(new Dna(), baby, health);
  }

  public static LogicalItemStack pocketFromEntity(LivingEntity entity) {
    GceChickenCodec.State state = captureFromEntity(entity);
    return GceChickenCodec.write(
        LogicalItemStack.ofSlimefun(
            io.github.imazere.geneticchickengineering.items.UpstreamGce.POCKET_CHICKEN, 1),
        state);
  }

  /** Apply pocket codec onto a freshly spawned chicken. */
  public static void applyToEntity(LivingEntity entity, GceChickenCodec.State state) {
    writeStateToPersistent(entity.getPersistentData(), state);
    if (entity instanceof AgeableMob ageable) {
      ageable.setBaby(state.baby());
    }
    entity.setHealth((float) Math.min(entity.getMaxHealth(), state.health()));
  }

  public static GceChickenCodec.State recaptureFromEntity(LivingEntity entity) {
    return captureFromEntity(entity);
  }
}