package io.github.imazere.worldeditslimefun;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.worldeditslimefun.content.WorldEditSlimefunContent;
import io.github.imazere.worldeditslimefun.machines.MachineBehaviors;
import io.github.imazere.worldeditslimefun.registry.ModBlocks;
import io.github.imazere.worldeditslimefun.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for WorldEditSlimefun (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(WorldEditSlimefun.MOD_ID)
public class WorldEditSlimefun {
    public static final String MOD_ID = "worldeditslimefun";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static WorldEditSlimefun instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public WorldEditSlimefun(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = WorldEditSlimefunContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "WorldEditSlimefun first slice loaded (slimefun items={}, bindings={}, tickers={})",
                Slimefun.api().items().size(),
                itemBridge.size(),
                machineBehaviors.behaviors().size());
    }

    public MinecraftItemBridge itemBridge() {
        return itemBridge;
    }

    public MachineBehaviors machineBehaviors() {
        return machineBehaviors;
    }

    public static WorldEditSlimefun getInstance() {
        if (instance == null) {
            throw new IllegalStateException("WorldEditSlimefun is not loaded yet");
        }
        return instance;
    }
}
