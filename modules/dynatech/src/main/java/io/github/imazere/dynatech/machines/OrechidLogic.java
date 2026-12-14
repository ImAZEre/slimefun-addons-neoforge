package io.github.imazere.dynatech.machines;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

import io.github.imazere.dynatech.items.UpstreamDynaResidual;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Orechid: scans horizontal adjacent block faces and mutates matching stone/netherrack/deepslate into
 * ores (upstream {@code Orechid#tick}), independent of menu processing.
 */
public final class OrechidLogic implements TickingMachine {
    private static final int[][] HORIZONTAL_OFFSETS = {
        {1, 0, 0},
        {-1, 0, 0},
        {0, 0, 1},
        {0, 0, -1},
        {1, 0, 1},
        {1, 0, -1},
        {-1, 0, 1},
        {-1, 0, -1},
    };

    private final EnergyNode energy;
    private final long energyPerMutation;
    private final int tickInterval;
    private final Supplier<MachineLocation> location;
    private final Supplier<WorldEnvironmentView> environment;
    private final Map<String, List<String>> outputsBySource;
    private final Random random = new Random(42);
    private int tickCounter;
    private int mutations;

    public OrechidLogic(
            EnergyNode energy,
            long energyPerMutation,
            int tickInterval,
            RecipeRegistry recipes,
            Supplier<MachineLocation> location,
            Supplier<WorldEnvironmentView> environment) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerMutation = energyPerMutation;
        this.tickInterval = Math.max(1, tickInterval);
        this.location = Objects.requireNonNull(location, "location");
        this.environment = Objects.requireNonNull(environment, "environment");
        this.outputsBySource = buildMutationTable(recipes);
    }

    public EnergyNode energy() {
        return energy;
    }

    public int mutations() {
        return mutations;
    }

    @Override
    public int tick() {
        tickCounter++;
        if (tickCounter % tickInterval != 0) {
            return 1;
        }
        MachineLocation loc = location.get();
        WorldEnvironmentView world = environment.get();
        int x = loc.x().orElse(0);
        int y = loc.y().orElse(64);
        int z = loc.z().orElse(0);
        for (int[] offset : HORIZONTAL_OFFSETS) {
            if (energy.extract(energyPerMutation) < energyPerMutation) {
                return 1;
            }
            int tx = x + offset[0];
            int ty = y + offset[1];
            int tz = z + offset[2];
            Optional<String> source = world.blockIdAt(tx, ty, tz);
            if (source.isEmpty()) {
                continue;
            }
            List<String> outputs = outputsBySource.get(source.get());
            if (outputs == null || outputs.isEmpty()) {
                continue;
            }
            String target = outputs.get(random.nextInt(outputs.size()));
            if (world.setBlockIdAt(tx, ty, tz, target)) {
                mutations++;
            }
        }
        return 1;
    }

    static Map<String, List<String>> buildMutationTable(RecipeRegistry recipes) {
        Map<String, List<String>> map = new LinkedHashMap<>();
        for (SlimefunRecipe recipe : recipes.recipes()) {
            if (!recipe.type().equals(UpstreamDynaResidual.ORECHID_TYPE)) {
                continue;
            }
            String source =
                    recipe.ingredients().stream()
                            .map(RecipeIngredient::vanillaItemId)
                            .flatMap(Optional::stream)
                            .findFirst()
                            .orElse(null);
            String output = vanillaOreBlock(recipe.result());
            if (source == null || output == null) {
                continue;
            }
            map.computeIfAbsent(source, k -> new ArrayList<>()).add(output);
        }
        return Map.copyOf(map);
    }

    static String vanillaOreBlock(SlimefunItemId result) {
        String path = result.path();
        int arrow = path.indexOf("_to_");
        if (arrow < 0) {
            return null;
        }
        String tail = path.substring(arrow + 4);
        if (tail.endsWith("_core")) {
            tail = tail.substring(0, tail.length() - 5) + "_ore";
        }
        return switch (tail) {
            case "ancient_debris", "basalt", "blackstone" -> "minecraft:" + tail;
            default -> "minecraft:" + tail;
        };
    }
}