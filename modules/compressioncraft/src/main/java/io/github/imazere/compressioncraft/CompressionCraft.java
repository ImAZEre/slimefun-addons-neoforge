package io.github.imazere.compressioncraft;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.compressioncraft.content.CompressionCraftContent;
import io.github.imazere.compressioncraft.machines.MachineBehaviors;
import io.github.imazere.compressioncraft.registry.ModBlocks;
import io.github.imazere.compressioncraft.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for CompressionCraft (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(CompressionCraft.MOD_ID)
public class CompressionCraft {
    public static final String MOD_ID = "compressioncraft";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static CompressionCraft instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public CompressionCraft(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = CompressionCraftContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "CompressionCraft first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static CompressionCraft getInstance() {
        if (instance == null) {
            throw new IllegalStateException("CompressionCraft is not loaded yet");
        }
        return instance;
    }
}
