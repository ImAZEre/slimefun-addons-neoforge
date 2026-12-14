package io.github.imazere.fluffymachines.multiblock;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Simple crank generator multiblock: crank block at origin with an iron block below.
 */
public final class CrankGeneratorMultiblock {
    public static final AtomicInteger CRANK_USES = new AtomicInteger();

    private CrankGeneratorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.CRANK_GENERATOR))
                        .at(0, -1, 0, StructureBlockMatcher.vanilla("minecraft:iron_block"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Machines.CRANK_GENERATOR)
                        .displayName("Crank Generator")
                        .pattern(pattern)
                        .handler(interaction -> {
                            CRANK_USES.incrementAndGet();
                            var origin = interaction.matched();
                            var loc = io.github.imazere.slimefun.api.machine.MachineLocation.of(
                                    "minecraft:overworld",
                                    origin.originX(),
                                    origin.originY(),
                                    origin.originZ());
                            io.github.imazere.slimefun.Slimefun.api()
                                    .worldMachines()
                                    .get(loc)
                                    .flatMap(io.github.imazere.slimefun.api.machine.PlacedMachine::energy)
                                    .ifPresent(node -> node.insert(32L));
                            return true;
                        })
                        .build());
    }
}
