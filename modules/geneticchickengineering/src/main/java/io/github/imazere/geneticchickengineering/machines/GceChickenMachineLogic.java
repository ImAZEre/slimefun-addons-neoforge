package io.github.imazere.geneticchickengineering.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.geneticchickengineering.chicken.GceChickenCodec;
import io.github.imazere.geneticchickengineering.chicken.GceChickenUtils;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Upstream GCE machine processing (genetics, excitation, coop, heal, growth). */
public final class GceChickenMachineLogic implements TickingMachine {
  public enum Kind {
    GENETIC_SEQUENCER(3, 30),
    EXCITATION_CHAMBER(5, 14, 1),
    EXCITATION_CHAMBER_2(10, 14, 2),
    EXCITATION_CHAMBER_3(50, 14, 10),
    PRIVATE_COOP(1, 60),
    RESTORATION_CHAMBER(2, 4),
    GROWTH_CHAMBER(20, 40);

    private final long energyPerTick;
    private final int defaultTicks;
    private final int speed;

    Kind(long energyPerTick, int defaultTicks) {
      this(energyPerTick, defaultTicks, 1);
    }

    Kind(long energyPerTick, int defaultTicks, int speed) {
      this.energyPerTick = energyPerTick;
      this.defaultTicks = defaultTicks;
      this.speed = speed;
    }
  }

  private final String name;
  private final Kind kind;
  private final EnergyNode energy;
  private final Supplier<Optional<BlockMenu>> menu;
  private final int resourceFailPercent;
  private int pendingTicks;
  private int progress;
  private int operations;
  private LogicalItemStack pendingOutput = LogicalItemStack.EMPTY;

  public GceChickenMachineLogic(
      String name,
      Kind kind,
      EnergyNode energy,
      Supplier<Optional<BlockMenu>> menu,
      int resourceFailPercent) {
    this.name = Objects.requireNonNull(name, "name");
    this.kind = Objects.requireNonNull(kind, "kind");
    this.energy = Objects.requireNonNull(energy, "energy");
    this.menu = Objects.requireNonNull(menu, "menu");
    this.resourceFailPercent = resourceFailPercent;
  }

  public String name() {
    return name;
  }

  public EnergyNode energy() {
    return energy;
  }

  public int operations() {
    return operations;
  }

  @Override
  public int tick() {
    if (energy.extract(kind.energyPerTick) < kind.energyPerTick) {
      return 0;
    }
    if (pendingTicks > 0) {
      pendingTicks--;
      if (pendingTicks == 0) {
        finishOperation();
      }
      return 1;
    }
    Optional<BlockMenu> live = menu.get();
    if (live.isEmpty()) {
      return 1;
    }
    startOperation(live.get());
    return 1;
  }

  private void startOperation(BlockMenu blockMenu) {
    switch (kind) {
      case GENETIC_SEQUENCER -> tryGeneticSequencer(blockMenu);
      case EXCITATION_CHAMBER, EXCITATION_CHAMBER_2, EXCITATION_CHAMBER_3 -> tryExcitation(blockMenu);
      case PRIVATE_COOP -> tryCoop(blockMenu);
      case RESTORATION_CHAMBER -> tryRestoration(blockMenu);
      case GROWTH_CHAMBER -> tryGrowth(blockMenu);
    }
  }

  private void tryGeneticSequencer(BlockMenu menu) {
    for (int slot : inputSlots(menu)) {
      LogicalItemStack stack = menu.get(slot);
      if (!GceChickenUtils.isPocketChicken(stack) || GceChickenUtils.isLearned(stack)) {
        continue;
      }
      LogicalItemStack learned = GceChickenUtils.learnDna(stack);
      if (!canFit(menu, learned)) {
        continue;
      }
      menu.set(slot, LogicalItemStack.EMPTY);
      pendingOutput = learned;
      pendingTicks = Kind.GENETIC_SEQUENCER.defaultTicks;
      return;
    }
  }

  private void tryExcitation(BlockMenu menu) {
    for (int slot : inputSlots(menu)) {
      LogicalItemStack chicken = menu.get(slot);
      if (!GceChickenUtils.isAdult(chicken)) {
        continue;
      }
      LogicalItemStack out = GceChickenUtils.rollExcitationOutput(chicken, resourceFailPercent);
      if (!canFit(menu, out)) {
        continue;
      }
      menu.set(slot, LogicalItemStack.EMPTY);
      pendingOutput = out;
      pendingTicks = GceChickenUtils.excitationTicks(chicken, kind.speed);
      return;
    }
  }

  private void tryCoop(BlockMenu menu) {
    LogicalItemStack[] parents = parents(menu);
    if (parents == null) {
      return;
    }
    LogicalItemStack baby = GceChickenUtils.breed(parents[0], parents[1]);
    if (baby.isEmpty() || !canFit(menu, baby)) {
      return;
    }
    consumeOne(menu, parents[0]);
    consumeOne(menu, parents[1]);
    pendingOutput = baby;
    pendingTicks = Kind.PRIVATE_COOP.defaultTicks;
  }

  private void tryRestoration(BlockMenu menu) {
    LogicalItemStack chicken = null;
    LogicalItemStack seeds = null;
    for (int slot : inputSlots(menu)) {
      LogicalItemStack stack = menu.get(slot);
      if (stack.isEmpty()) {
        continue;
      }
      if (GceChickenUtils.isPocketChicken(stack)) {
        chicken = stack;
      } else if (GceChickenUtils.isSeedFood(stack)) {
        seeds = stack;
      }
    }
    if (chicken == null || seeds == null) {
      return;
    }
    double health = GceChickenUtils.health(chicken);
    int toConsume = 0;
    while (toConsume < seeds.count() && health < GceChickenCodec.DEFAULT_HEALTH) {
      toConsume++;
      health += 0.25;
    }
    if (toConsume == 0) {
      return;
    }
    LogicalItemStack healed = GceChickenUtils.heal(chicken, toConsume * 0.25d);
    if (!canFit(menu, healed)) {
      return;
    }
    consumeOne(menu, chicken);
    menu.set(findSlot(menu, seeds), seeds.withCount(seeds.count() - toConsume));
    pendingOutput = healed;
    pendingTicks = Kind.RESTORATION_CHAMBER.defaultTicks * toConsume;
  }

  private void tryGrowth(BlockMenu menu) {
    LogicalItemStack chicken = null;
    LogicalItemStack seeds = null;
    for (int slot : inputSlots(menu)) {
      LogicalItemStack stack = menu.get(slot);
      if (stack.isEmpty()) {
        continue;
      }
      if (GceChickenUtils.isPocketChicken(stack) && !GceChickenUtils.isAdult(stack)) {
        chicken = stack;
      } else if (GceChickenUtils.isSeedFood(stack) && stack.count() >= 64) {
        seeds = stack;
      }
    }
    if (chicken == null || seeds == null) {
      return;
    }
    LogicalItemStack adult = GceChickenUtils.growToAdult(chicken);
    if (!canFit(menu, adult)) {
      return;
    }
    consumeOne(menu, chicken);
    menu.set(findSlot(menu, seeds), seeds.withCount(seeds.count() - 64));
    pendingOutput = adult;
    pendingTicks = Kind.GROWTH_CHAMBER.defaultTicks;
  }

  private void finishOperation() {
    Optional<BlockMenu> live = menu.get();
    if (live.isEmpty() || pendingOutput.isEmpty()) {
      pendingOutput = LogicalItemStack.EMPTY;
      return;
    }
    if (MenuProcessing.insertOutput(live.get(), pendingOutput) == 0) {
      operations++;
    }
    pendingOutput = LogicalItemStack.EMPTY;
  }

  private static LogicalItemStack[] parents(BlockMenu menu) {
    LogicalItemStack first = null;
    LogicalItemStack second = null;
    for (int slot : inputSlots(menu)) {
      LogicalItemStack stack = menu.get(slot);
      if (!GceChickenUtils.isAdult(stack)) {
        continue;
      }
      if (first == null) {
        first = stack;
      } else if (second == null && !stack.equals(first)) {
        second = stack;
      } else if (second == null) {
        second = stack;
      }
    }
    if (first == null || second == null) {
      return null;
    }
    return new LogicalItemStack[] {first, second};
  }

  private static void consumeOne(BlockMenu menu, LogicalItemStack target) {
    for (int slot : inputSlots(menu)) {
      LogicalItemStack stack = menu.get(slot);
      if (stack.sameItem(target) && stack.count() > 0) {
        menu.set(slot, stack.withCount(stack.count() - 1));
        return;
      }
    }
  }

  private static int findSlot(BlockMenu menu, LogicalItemStack target) {
    for (int slot = 0; slot < menu.size(); slot++) {
      if (menu.get(slot).sameItem(target)) {
        return slot;
      }
    }
    return 0;
  }

  private static boolean canFit(BlockMenu menu, LogicalItemStack output) {
    if (output.isEmpty()) {
      return false;
    }
    for (int slot = 0; slot < menu.size(); slot++) {
      if (!isOutputSlot(menu, slot)) {
        continue;
      }
      LogicalItemStack current = menu.get(slot);
      if (current.isEmpty() || (current.sameItem(output) && current.count() < 64)) {
        return true;
      }
    }
    return false;
  }

  private static int[] inputSlots(BlockMenu menu) {
    int[] out = new int[menu.size()];
    int n = 0;
    for (int slot = 0; slot < menu.size(); slot++) {
      if (isInputSlot(menu, slot)) {
        out[n++] = slot;
      }
    }
    int[] trimmed = new int[n];
    System.arraycopy(out, 0, trimmed, 0, n);
    return trimmed;
  }

  private static boolean isInputSlot(BlockMenu menu, int slot) {
    MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
    return role == MenuSlotRole.INPUT || role == MenuSlotRole.BOTH;
  }

  private static boolean isOutputSlot(BlockMenu menu, int slot) {
    MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
    return role == MenuSlotRole.OUTPUT || role == MenuSlotRole.BOTH;
  }
}