package io.github.imazere.slimefunorechunks;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.slimefunorechunks.content.SlimefunOreChunksContent;
import io.github.imazere.slimefunorechunks.machines.MachineBehaviors;
import io.github.imazere.slimefunorechunks.registry.ModBlocks;
import io.github.imazere.slimefunorechunks.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for SlimefunOreChunks (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(SlimefunOreChunks.MOD_ID)
public class SlimefunOreChunks {
    public static final String MOD_ID = "slimefunorechunks";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static SlimefunOreChunks instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public SlimefunOreChunks(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = SlimefunOreChunksContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "SlimefunOreChunks first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static SlimefunOreChunks getInstance() {
        if (instance == null) {
            throw new IllegalStateException("SlimefunOreChunks is not loaded yet");
        }
        return instance;
    }
}
