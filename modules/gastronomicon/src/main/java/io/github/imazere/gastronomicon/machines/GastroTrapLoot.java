package io.github.imazere.gastronomicon.machines;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.world.GastroClimate;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Biome-weighted passive trap loot (hunting trap + crab trap). */
public final class GastroTrapLoot {
    private GastroTrapLoot() {}

    public static LogicalItemStack rollHunting(MachineLocation location, Optional<WorldEnvironmentView> environment) {
        List<LogicalItemStack> table = huntingTable(climate(location, environment));
        return table.get(ThreadLocalRandom.current().nextInt(table.size()));
    }

    public static LogicalItemStack rollCrab(MachineLocation location, Optional<WorldEnvironmentView> environment) {
        if (!FishingNetPlacement.canProduce(location, environment)) {
            return LogicalItemStack.EMPTY;
        }
        return LogicalItemStack.ofSlimefun(Crops.CRAB, 1);
    }

    private static List<LogicalItemStack> huntingTable(GastroClimate climate) {
        return switch (climate) {
            case DRY ->
                    List.of(
                            LogicalItemStack.ofVanilla("minecraft:beef", 1),
                            LogicalItemStack.ofVanilla("minecraft:porkchop", 1),
                            LogicalItemStack.ofVanilla("minecraft:chicken", 1));
            case COLD, SNOWY ->
                    List.of(
                            LogicalItemStack.ofVanilla("minecraft:mutton", 1),
                            LogicalItemStack.ofVanilla("minecraft:rabbit", 1),
                            LogicalItemStack.ofSlimefun(Crops.RAW_TURKEY, 1));
            default -> GastroMachineRecipes.huntingTrapLoot();
        };
    }

    private static GastroClimate climate(MachineLocation location, Optional<WorldEnvironmentView> environment) {
        if (location.x().isEmpty() || location.y().isEmpty() || location.z().isEmpty()) {
            return GastroClimate.TEMPERATE;
        }
        int x = location.x().getAsInt();
        int y = location.y().getAsInt();
        int z = location.z().getAsInt();
        Optional<String> biome = environment.flatMap(env -> env.biomeId(x, y, z));
        if (biome.isEmpty()) {
            return GastroClimate.TEMPERATE;
        }
        String id = biome.get();
        if (id.contains("nether") || id.contains("crimson") || id.contains("warped")) {
            return GastroClimate.NETHER;
        }
        if (id.contains("end")) {
            return GastroClimate.END;
        }
        if (id.contains("desert") || id.contains("savanna") || id.contains("badlands")) {
            return GastroClimate.DRY;
        }
        if (id.contains("snow") || id.contains("frozen")) {
            return GastroClimate.SNOWY;
        }
        if (id.contains("taiga") || id.contains("grove") || id.contains("cold")) {
            return GastroClimate.COLD;
        }
        return GastroClimate.TEMPERATE;
    }
}