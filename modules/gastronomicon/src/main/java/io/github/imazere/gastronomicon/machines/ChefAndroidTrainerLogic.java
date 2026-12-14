package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;

import io.github.imazere.gastronomicon.food.GastroProficiency;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Programs a chef android with the food in the trainer menu (upstream trainer train button). */
public final class ChefAndroidTrainerLogic implements TickingMachine {
    private static final int ANDROID_SLOT = 11;
    private static final int FOOD_SLOT = 13;
    private static final int OUTPUT_SLOT = 15;

    private final Supplier<Optional<BlockMenu>> menu;
    private final java.util.function.Supplier<java.util.UUID> trainerPlayer;
    private int trained;

    public ChefAndroidTrainerLogic(Supplier<Optional<BlockMenu>> menu) {
        this(menu, () -> null);
    }

    public ChefAndroidTrainerLogic(Supplier<Optional<BlockMenu>> menu, java.util.function.Supplier<java.util.UUID> trainerPlayer) {
        this.menu = Objects.requireNonNull(menu, "menu");
        this.trainerPlayer = Objects.requireNonNull(trainerPlayer, "trainerPlayer");
    }

    public int trained() {
        return trained;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        BlockMenu blockMenu = live.get();
        LogicalItemStack android = blockMenu.get(ANDROID_SLOT);
        LogicalItemStack food = blockMenu.get(FOOD_SLOT);
        if (android.isEmpty()
                || !android.slimefunId().filter(id -> id.equals(Machines.CHEF_ANDROID)).isPresent()
                || food.isEmpty()
                || food.slimefunId().isEmpty()
                || !blockMenu.get(OUTPUT_SLOT).isEmpty()) {
            return 1;
        }
        SlimefunItemId foodId = food.slimefunId().orElseThrow();
        UUID playerId = trainerPlayer.get();
        if (playerId != null && !GastroProficiency.canTrain(playerId, foodId)) {
            return 1;
        }
        var stack = LogicalItemStackBridge.toItemStack(android.withCount(1));
        GastroChefAndroidData.writeFood(stack, foodId);
        blockMenu.set(ANDROID_SLOT, android.withCount(android.count() - 1));
        blockMenu.set(FOOD_SLOT, food.withCount(food.count() - 1));
        blockMenu.set(OUTPUT_SLOT, LogicalItemStackBridge.fromItemStack(stack));
        trained++;
        return 1;
    }
}