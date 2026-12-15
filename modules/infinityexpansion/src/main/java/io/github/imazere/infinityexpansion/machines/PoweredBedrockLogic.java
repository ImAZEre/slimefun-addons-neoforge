package io.github.imazere.infinityexpansion.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.WorldActionHooks;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Places bedrock above the machine when powered (upstream powered bedrock). */
public final class PoweredBedrockLogic extends IeMenuProcessing {
    private final WorldEnvironmentView environment;
    private final MachineLocation location;
    private int placed;

    public PoweredBedrockLogic(
            EnergyNode energy,
            WorldEnvironmentView environment,
            MachineLocation location,
            Supplier<Optional<BlockMenu>> menu) {
        super(energy, 200L, 10, menu);
        this.environment = Objects.requireNonNull(environment, "environment");
        this.location = Objects.requireNonNull(location, "location");
    }

    public int bedrockPlaced() {
        return placed;
    }

    @Override
    protected boolean runCycle(BlockMenu menu) {
        int x = location.x().orElse(0);
        int y = location.y().orElse(64);
        int z = location.z().orElse(0);
        MachineLocation above = MachineLocation.of(location.dimension().orElse("overworld"), x, y + 1, z);
        boolean ok =
                WorldActionHooks.blockPlacer()
                        .place(above, LogicalItemStack.ofVanilla("minecraft:bedrock", 1));
        if (ok) {
            environment.setBlockIdAt(x, y + 1, z, "minecraft:bedrock");
            placed++;
        }
        return ok;
    }
}