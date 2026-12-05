package io.github.imazere.gastronomicon;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.gastronomicon.registry.ModBlocks;
import io.github.imazere.gastronomicon.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for Gastronomicon (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(Gastronomicon.MOD_ID)
public class Gastronomicon {
    public static final String MOD_ID = "gastronomicon";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static Gastronomicon instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public Gastronomicon(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = GastroContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "Gastronomicon first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static Gastronomicon getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Gastronomicon is not loaded yet");
        }
        return instance;
    }
}
