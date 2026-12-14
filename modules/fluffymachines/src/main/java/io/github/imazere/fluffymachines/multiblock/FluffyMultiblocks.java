package io.github.imazere.fluffymachines.multiblock;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.persistence.FluffyNamedStorageWiring;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Upstream {@code MultiBlockMachine} shells for foundry and experience dispenser (logical parity
 * via {@link MultiblockInteraction} + named storage).
 */
public final class FluffyMultiblocks {
    public static final AtomicInteger FOUNDRY_INTERACTIONS = new AtomicInteger();
    public static final AtomicInteger EXP_DISPENSES = new AtomicInteger();

    private FluffyMultiblocks() {}

    public static void register(MultiblockRegistry multiblocks, FluffyNamedStorageWiring named) {
        registerFoundry(multiblocks, named);
        registerExpDispenser(multiblocks);
    }

    private static void registerFoundry(MultiblockRegistry multiblocks, FluffyNamedStorageWiring named) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.FOUNDRY))
                        .at(0, 1, 0, StructureBlockMatcher.slimefun(Machines.SUPERHEATED_FURNACE))
                        .at(-1, 1, 0, StructureBlockMatcher.vanilla("minecraft:netherite_block"))
                        .at(1, 1, 0, StructureBlockMatcher.vanilla("minecraft:netherite_block"))
                        .at(-1, 0, 0, StructureBlockMatcher.vanilla("minecraft:netherite_block"))
                        .at(1, 0, 0, StructureBlockMatcher.vanilla("minecraft:netherite_block"))
                        .at(-1, -1, 0, StructureBlockMatcher.vanilla("minecraft:netherite_block"))
                        .at(0, -1, 0, StructureBlockMatcher.vanilla("minecraft:cauldron"))
                        .at(1, -1, 0, StructureBlockMatcher.vanilla("minecraft:netherite_block"))
                        .at(0, 1, -1, StructureBlockMatcher.vanilla("minecraft:glass"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Machines.FOUNDRY)
                        .displayName("Foundry")
                        .pattern(pattern)
                        .handler(interaction -> handleFoundry(named, interaction))
                        .build());
    }

    private static boolean handleFoundry(FluffyNamedStorageWiring named, MultiblockInteraction interaction) {
        FOUNDRY_INTERACTIONS.incrementAndGet();
        String key = foundryKey(interaction);
        String state = named.loadWarp(key).orElse("");
        if (state.isEmpty()) {
            named.saveWarp(key, "accessible");
            return true;
        }
        if ("accessible".equals(state) && interaction.heldItemId().isPresent()) {
            named.saveWarp(key, "ignited");
            return true;
        }
        return true;
    }

    static String foundryKey(MultiblockInteraction interaction) {
        var matched = interaction.matched();
        return "foundry:"
                + matched.originX()
                + ","
                + matched.originY()
                + ","
                + matched.originZ();
    }

    private static void registerExpDispenser(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.EXP_DISPENSER))
                        .at(0, -1, 0, StructureBlockMatcher.vanilla("minecraft:dispenser"))
                        .at(0, 1, 0, StructureBlockMatcher.vanilla("minecraft:grindstone"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Machines.EXP_DISPENSER)
                        .displayName("Exp Dispenser")
                        .pattern(pattern)
                        .handler(FluffyMultiblocks::handleExpDispenser)
                        .build());
    }

    private static boolean handleExpDispenser(MultiblockInteraction interaction) {
        int bottles = 0;
        for (LogicalItemStack stack : interaction.inventoryOffer()) {
            if (stack.vanillaItemId().orElse("").equals("minecraft:experience_bottle")) {
                bottles += stack.count();
            }
        }
        if (bottles > 0) {
            EXP_DISPENSES.addAndGet(bottles);
            return true;
        }
        return interaction.heldItemId().isPresent();
    }
}