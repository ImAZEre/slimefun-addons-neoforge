package io.github.imazere.galactifun.bridge;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.atmosphere.GalRoomFloodFill;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.galactifun.universe.GalAtmosphericEffect;
import io.github.imazere.galactifun.universe.GalKnowledgeLevel;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.galactifun.travel.GalLandingPositions;
import io.github.imazere.galactifun.world.GalAlienCatalog;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Upstream {@code /galactifun} admin utilities (galactiport, sealed, effects, structure, alien). */
public final class GalactifunCommands {
    public static final int SEALED_COMMAND_MAX_RANGE = 10_000;
    private static final Map<UUID, BlockPos> STRUCT_POS1 = new ConcurrentHashMap<>();
    private static final Map<UUID, BlockPos> STRUCT_POS2 = new ConcurrentHashMap<>();
    private static final Map<String, SavedStructure> STRUCT_SAVES = new ConcurrentHashMap<>();

    private GalactifunCommands() {}

    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("galactifun")
                        .then(
                                Commands.literal("world")
                                        .then(
                                                Commands.argument("planet", StringArgumentType.word())
                                                        .suggests(GalactifunCommands::suggestPlanets)
                                                        .executes(GalactifunCommands::teleportWorld)))
                        .then(
                                Commands.literal("sealed")
                                        .then(
                                                Commands.argument("range", IntegerArgumentType.integer(1))
                                                        .executes(GalactifunCommands::sealed)))
                        .then(Commands.literal("effects").executes(GalactifunCommands::effects))
                        .then(
                                Commands.literal("structure")
                                        .then(Commands.literal("pos1").executes(GalactifunCommands::structPos1))
                                        .then(Commands.literal("pos2").executes(GalactifunCommands::structPos2))
                                        .then(
                                                Commands.literal("save")
                                                        .then(
                                                                Commands.argument(
                                                                                "name", StringArgumentType.word())
                                                                        .executes(GalactifunCommands::structSave)))
                                        .then(
                                                Commands.literal("paste")
                                                        .then(
                                                                Commands.argument(
                                                                                "name", StringArgumentType.word())
                                                                        .suggests(GalactifunCommands::suggestStructures)
                                                                        .executes(GalactifunCommands::structPaste))))
                        .then(
                                Commands.literal("alien")
                                        .then(
                                                Commands.literal("spawn")
                                                        .then(
                                                                Commands.argument(
                                                                                "id", StringArgumentType.word())
                                                                        .suggests(GalactifunCommands::suggestAliens)
                                                                        .executes(GalactifunCommands::alienSpawn)))
                                        .then(
                                                Commands.literal("remove")
                                                        .then(
                                                                Commands.argument(
                                                                                "target",
                                                                                StringArgumentType.word())
                                                                        .suggests(
                                                                                GalactifunCommands
                                                                                        ::suggestAlienRemove)
                                                                        .executes(GalactifunCommands::alienRemove)))));
    }

    private static int teleportWorld(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        String planetId = StringArgumentType.getString(ctx, "planet");
        Optional<GalPlanet> planet = GalUniverse.byId(planetId);
        if (planet.isEmpty()) {
            ctx.getSource().sendFailure(Component.literal("Invalid world."));
            return 0;
        }
        ServerLevel level = ctx.getSource().getServer().getLevel(planet.get().dimension());
        if (level == null) {
            ctx.getSource().sendFailure(Component.literal("Dimension not loaded."));
            return 0;
        }
        GalLandingPositions.Landing spawn =
                GalLandingPositions.resolve(level, planet.get().dimensionId());
        player.teleportTo(
                level,
                spawn.feet().getX() + 0.5,
                spawn.feet().getY(),
                spawn.feet().getZ() + 0.5,
                Set.of(),
                player.getYRot(),
                player.getXRot(),
                false);
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime != null
                && runtime.knowledge().level(player.getUUID(), planet.get().id()) == GalKnowledgeLevel.NONE) {
            runtime.knowledge().grant(player.getUUID(), planet.get().id(), GalKnowledgeLevel.BASIC);
        }
        ctx.getSource().sendSuccess(() -> Component.literal("Teleported to " + planet.get().displayName()), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int sealed(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        int range = IntegerArgumentType.getInteger(ctx, "range");
        if (range < 1 || range > SEALED_COMMAND_MAX_RANGE) {
            ctx.getSource()
                    .sendFailure(
                            Component.literal(
                                    "Range must be between 1 and " + SEALED_COMMAND_MAX_RANGE + "."));
            return 0;
        }
        long start = System.nanoTime();
        ServerLevel level = asServerLevel(player);
        Optional<Set<BlockPos>> filled =
                GalRoomFloodFill.floodFill(level, player.blockPosition(), range);
        double ms = (System.nanoTime() - start) / 1_000_000.0;
        if (filled.isPresent()) {
            ctx.getSource().sendSuccess(() -> Component.literal("Sealed (" + String.format("%.2f", ms) + " ms)"), false);
        } else {
            ctx.getSource()
                    .sendSuccess(() -> Component.literal("Not sealed (" + String.format("%.2f", ms) + " ms)"), false);
        }
        return Command.SINGLE_SUCCESS;
    }

    private static int effects(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        GalPlanet world = GalUniverse.byDimension(player.level().dimension()).orElse(null);
        if (world == null) {
            ctx.getSource().sendFailure(Component.literal("You must be in a Galactifun world."));
            return 0;
        }
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return 0;
        }
        String dimension = player.level().dimension().identifier().toString();
        BlockPos pos = player.blockPosition();
        Map<GalAtmosphericEffect, Integer> effects =
                runtime.protection().effectsAt(dimension, pos);
        if (effects.isEmpty()) {
            ctx.getSource().sendSuccess(() -> Component.literal("No protections at your position."), false);
            return Command.SINGLE_SUCCESS;
        }
        for (var entry : effects.entrySet()) {
            ctx.getSource()
                    .sendSuccess(
                            () ->
                                    Component.literal(
                                            "Effect: "
                                                    + entry.getKey()
                                                    + ", Level: "
                                                    + entry.getValue()),
                            false);
        }
        return Command.SINGLE_SUCCESS;
    }

    private static int structPos1(CommandContext<CommandSourceStack> ctx) {
        return structMark(ctx, STRUCT_POS1, "pos1");
    }

    private static int structPos2(CommandContext<CommandSourceStack> ctx) {
        return structMark(ctx, STRUCT_POS2, "pos2");
    }

    private static int structMark(CommandContext<CommandSourceStack> ctx, Map<UUID, BlockPos> store, String label) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        BlockPos target = raycastBlock(player, 32);
        if (target == null) {
            ctx.getSource().sendFailure(Component.literal("You must target a block."));
            return 0;
        }
        store.put(player.getUUID(), target);
        ctx.getSource().sendSuccess(() -> Component.literal("Set " + label + " to " + target.toShortString()), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int structSave(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        BlockPos pos1 = STRUCT_POS1.get(player.getUUID());
        BlockPos pos2 = STRUCT_POS2.get(player.getUUID());
        if (pos1 == null || pos2 == null) {
            ctx.getSource().sendFailure(Component.literal("pos1 and pos2 must be set."));
            return 0;
        }
        String name = StringArgumentType.getString(ctx, "name");
        ServerLevel level = asServerLevel(player);
        Map<BlockPos, String> blocks = new HashMap<>();
        int minX = Math.min(pos1.getX(), pos2.getX());
        int maxX = Math.max(pos1.getX(), pos2.getX());
        int minY = Math.min(pos1.getY(), pos2.getY());
        int maxY = Math.max(pos1.getY(), pos2.getY());
        int minZ = Math.min(pos1.getZ(), pos2.getZ());
        int maxZ = Math.max(pos1.getZ(), pos2.getZ());
        BlockPos origin = new BlockPos(minX, minY, minZ);
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    if (!level.getBlockState(pos).isAir()) {
                        blocks.put(
                                pos.subtract(origin),
                                net.minecraft.core.registries.BuiltInRegistries.BLOCK
                                        .getKey(level.getBlockState(pos).getBlock())
                                        .toString());
                    }
                }
            }
        }
        STRUCT_SAVES.put(name, new SavedStructure(player.level().dimension().identifier().toString(), blocks));
        ctx.getSource().sendSuccess(() -> Component.literal("Saved as '" + name + "'."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int structPaste(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        BlockPos target = raycastBlock(player, 32);
        if (target == null) {
            ctx.getSource().sendFailure(Component.literal("You must target a block."));
            return 0;
        }
        String name = StringArgumentType.getString(ctx, "name");
        if ("fallen_satellite".equals(name)) {
            placeRelic(asServerLevel(player), target.above(), Relics.FALLEN_SATELLITE_RELIC.toString());
            ctx.getSource().sendSuccess(() -> Component.literal("Pasted builtin fallen_satellite."), false);
            return Command.SINGLE_SUCCESS;
        }
        if ("broken_solar_panel".equals(name)) {
            placeRelic(asServerLevel(player), target.above(), Relics.BROKEN_SOLAR_PANEL_RELIC.toString());
            ctx.getSource().sendSuccess(() -> Component.literal("Pasted builtin broken_solar_panel."), false);
            return Command.SINGLE_SUCCESS;
        }
        SavedStructure saved = STRUCT_SAVES.get(name);
        if (saved == null) {
            ctx.getSource().sendFailure(Component.literal("Unknown structure '" + name + "'."));
            return 0;
        }
        ServerLevel level = asServerLevel(player);
        BlockPos anchor = target.above();
        for (var entry : saved.blocks().entrySet()) {
            net.minecraft.resources.Identifier blockId = net.minecraft.resources.Identifier.parse(entry.getValue());
            var block = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(blockId);
            if (block != null) {
                level.setBlockAndUpdate(anchor.offset(entry.getKey()), block.defaultBlockState());
            }
        }
        ctx.getSource().sendSuccess(() -> Component.literal("Pasted."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static void placeRelic(ServerLevel level, BlockPos pos, String slimefunId) {
        var stack =
                LogicalItemStackBridge.toItemStack(
                        io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofSlimefun(
                                io.github.imazere.slimefun.api.item.SlimefunItemId.parse(slimefunId), 1));
        if (stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem) {
            level.setBlockAndUpdate(pos, blockItem.getBlock().defaultBlockState());
        }
    }

    private static int alienSpawn(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        String id = StringArgumentType.getString(ctx, "id");
        var alien = GalAlienCatalog.byId(id);
        if (alien.isEmpty()) {
            ctx.getSource().sendFailure(Component.literal("Unknown alien."));
            return 0;
        }
        ServerLevel level = asServerLevel(player);
        var mob = alien.get().mob().create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND);
        if (mob == null) {
            ctx.getSource().sendFailure(Component.literal("Could not spawn mob."));
            return 0;
        }
        mob.setPos(player.getX(), player.getY(), player.getZ());
        if (mob instanceof net.minecraft.world.entity.Mob m) {
            GalAlienGameEvents.markAlien(m, alien.get().id());
        }
        level.addFreshEntity(mob);
        ctx.getSource().sendSuccess(() -> Component.literal("Spawned " + id), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int alienRemove(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        String target = StringArgumentType.getString(ctx, "target");
        ServerLevel level = asServerLevel(player);
        int removed = 0;
        if ("all".equalsIgnoreCase(target)) {
            for (Entity entity : level.getAllEntities()) {
                if (isTaggedAlien(entity)) {
                    entity.discard();
                    removed++;
                }
            }
        } else {
            try {
                UUID uuid = UUID.fromString(target);
                Entity entity = level.getEntity(uuid);
                if (entity == null || !isTaggedAlien(entity)) {
                    ctx.getSource().sendFailure(Component.literal("Invalid UUID."));
                    return 0;
                }
                entity.discard();
                removed = 1;
            } catch (IllegalArgumentException ex) {
                ctx.getSource().sendFailure(Component.literal("Invalid UUID."));
                return 0;
            }
        }
        int count = removed;
        ctx.getSource().sendSuccess(() -> Component.literal("Removed " + count + " alien(s)."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static BlockPos raycastBlock(ServerPlayer player, int range) {
        HitResult hit =
                player.pick(
                        range,
                        0f,
                        false);
        if (hit instanceof BlockHitResult blockHit && blockHit.getType() == HitResult.Type.BLOCK) {
            return blockHit.getBlockPos();
        }
        return null;
    }

    private static CompletableFuture<Suggestions> suggestPlanets(
            CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        GalUniverse.travelDestinations().forEach(p -> builder.suggest(p.id()));
        builder.suggest(GalUniverse.EARTH_ID);
        return builder.buildFuture();
    }

    private static CompletableFuture<Suggestions> suggestAliens(
            CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        GalAlienCatalog.all().forEach(a -> builder.suggest(a.id()));
        return builder.buildFuture();
    }

    private static CompletableFuture<Suggestions> suggestAlienRemove(
            CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        builder.suggest("all");
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null && player.level() instanceof ServerLevel level) {
            for (Entity entity : level.getAllEntities()) {
                if (isTaggedAlien(entity)) {
                    builder.suggest(entity.getUUID().toString());
                }
            }
        }
        return builder.buildFuture();
    }

    private static boolean isTaggedAlien(Entity entity) {
        return entity.getPersistentData().getString(GalAlienCatalog.TAG).isPresent();
    }

    private static CompletableFuture<Suggestions> suggestStructures(
            CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        builder.suggest("fallen_satellite");
        builder.suggest("broken_solar_panel");
        STRUCT_SAVES.keySet().forEach(builder::suggest);
        return builder.buildFuture();
    }

    private static ServerLevel asServerLevel(ServerPlayer player) {
        return (ServerLevel) player.level();
    }

    private record SavedStructure(String dimensionId, Map<BlockPos, String> blocks) {}
}