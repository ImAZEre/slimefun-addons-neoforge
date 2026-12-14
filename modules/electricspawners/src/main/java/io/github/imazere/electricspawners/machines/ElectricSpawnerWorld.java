package io.github.imazere.electricspawners.machines;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.AABB;

import io.github.imazere.slimefun.api.catalog.gameplay.WorldActionHooks;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** World-side mob cap + spawn for electric spawners. */
public final class ElectricSpawnerWorld {
    private static final double RADIUS = 4.0D;

    private ElectricSpawnerWorld() {}

    public static boolean trySpawn(MachineLocation origin, String entityId) {
        if (nearbyCount(origin, entityId) > ElectricSpawnerLogic.MAX_ENTITY_CAP) {
            return false;
        }
        return WorldActionHooks.entitySpawn().spawn(origin, entityId);
    }

    public static int nearbyCount(MachineLocation origin, String entityId) {
        ServerLevel level = resolveLevel(origin);
        if (level == null) {
            return 0;
        }
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(entityId));
        if (type == null) {
            return 0;
        }
        BlockPos center = blockPos(origin);
        AABB box = new AABB(center).inflate(RADIUS);
        int count = 0;
        for (Entity entity : level.getEntities(type, box, Entity::isAlive)) {
            count++;
        }
        return count;
    }

    private static BlockPos blockPos(MachineLocation origin) {
        return new BlockPos(origin.x().orElse(0), origin.y().orElse(64), origin.z().orElse(0));
    }

    private static ServerLevel resolveLevel(MachineLocation origin) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        String dim = origin.dimension().orElse("minecraft:overworld");
        for (ServerLevel level : server.getAllLevels()) {
            if (level.dimension().identifier().toString().equals(dim)) {
                return level;
            }
        }
        return server.overworld();
    }
}