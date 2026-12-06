package io.github.imazere.exoticgarden.events;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.machines.SaplingGrowthLogic;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Pastes ExoticGarden tree schematics when placed saplings complete a {@link SaplingGrowthLogic}
 * cycle and mark {@link SaplingGrowthLogic#pendingPaste()}.
 */
@EventBusSubscriber(modid = ExoticGarden.MOD_ID)
public final class SaplingStructurePasteEvents {
    private SaplingStructurePasteEvents() {}

    @SubscribeEvent
    public static void onServerTickPost(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (server == null) {
            return;
        }
        SlimefunApi api = Slimefun.api();
        for (PlacedMachine machine : api.worldMachines().all()) {
            Optional<TickingMachine> logic = machine.logic();
            if (logic.isEmpty() || !(logic.get() instanceof SaplingGrowthLogic sapling)) {
                continue;
            }
            if (!sapling.pendingPaste()) {
                continue;
            }
            MachineLocation location = machine.location();
            boolean pasted = tryPaste(server, location, sapling);
            sapling.clearPendingPaste();
            if (pasted) {
                afterSuccessfulPaste(api, location);
            }
        }
    }

    /**
     * Removes the grown sapling's world machine + live menu so growth does not re-fire after a
     * successful StructureTemplate paste.
     */
    public static void afterSuccessfulPaste(SlimefunApi api, MachineLocation location) {
        api.menus().remove(location);
        api.worldMachines().remove(location);
    }

    private static boolean tryPaste(
            MinecraftServer server, MachineLocation location, SaplingGrowthLogic sapling) {
        try {
            Optional<String> dimension = location.dimension();
            if (dimension.isEmpty()) {
                return false;
            }
            Optional<ServerLevel> level = resolveLevel(server, dimension.get());
            if (level.isEmpty()) {
                return false;
            }
            int x = location.x().orElse(0);
            int y = location.y().orElse(64);
            int z = location.z().orElse(0);
            BlockPos pos = new BlockPos(x, y, z);

            StructureTemplateManager manager = server.getStructureTemplateManager();
            Identifier schematicId = Identifier.parse(sapling.schematicId());
            Optional<StructureTemplate> template = manager.get(schematicId);
            if (template.isEmpty()) {
                return false;
            }

            ServerLevel world = level.get();
            RandomSource random = world.getRandom();
            world.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            StructurePlaceSettings settings = new StructurePlaceSettings()
                    .setRotation(Rotation.getRandom(random))
                    .setIgnoreEntities(true);
            return template.get().placeInWorld(world, pos, pos, settings, random, 2);
        } catch (RuntimeException ignored) {
            // Missing schematics / unloaded dimensions are non-fatal catalog gaps.
            return false;
        }
    }

    private static Optional<ServerLevel> resolveLevel(MinecraftServer server, String dimension) {
        if (dimension == null || dimension.isBlank()) {
            return Optional.empty();
        }
        for (String candidate : dimensionCandidates(dimension)) {
            try {
                Identifier id = Identifier.tryParse(candidate);
                if (id == null) {
                    continue;
                }
                ResourceKey<Level> levelKey = ResourceKey.create(Registries.DIMENSION, id);
                ServerLevel level = server.getLevel(levelKey);
                if (level != null) {
                    return Optional.of(level);
                }
            } catch (RuntimeException ignored) {
                // try next candidate
            }
        }
        return Optional.empty();
    }

    private static String[] dimensionCandidates(String dimension) {
        if (dimension.contains(":")) {
            return new String[] {dimension};
        }
        return new String[] {dimension, "minecraft:" + dimension};
    }
}
