package io.github.imazere.dynatech.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Installable world / player actors for DynaTech area machines (logical tests supply stubs). */
public final class DynaAreaEffectHooks {
  @FunctionalInterface
  public interface AreaActor {
    /**
     * @return number of entities/players affected this pulse
     */
    int apply(AreaEffectLogic.Kind kind, MachineLocation origin, int radius, BlockMenu menu);
  }

  private static volatile AreaActor actor = (kind, origin, radius, menu) -> 0;

  private DynaAreaEffectHooks() {}

  public static void install(AreaActor areaActor) {
    actor = areaActor == null ? (kind, origin, radius, menu) -> 0 : areaActor;
  }

  public static AreaActor actor() {
    return actor;
  }

  public static int apply(AreaEffectLogic.Kind kind, MachineLocation origin, int radius, BlockMenu menu) {
    Objects.requireNonNull(kind, "kind");
    Objects.requireNonNull(origin, "origin");
    return actor.apply(kind, origin, Math.max(1, radius), menu);
  }

  /** Logical stub: records antigravity flight grants without NeoForge player types. */
  public static AreaActor logicalTestActor() {
    return (kind, origin, radius, menu) -> {
      if (kind == AreaEffectLogic.Kind.WEATHER) {
        return 0;
      }
      if (kind == AreaEffectLogic.Kind.POTION_SPRINKLER) {
        LogicalItemStack catalyst = menu == null ? LogicalItemStack.EMPTY : menu.get(13);
        return catalyst.isEmpty() ? 0 : 1;
      }
      return radius > 0 ? 1 : 0;
    };
  }
}