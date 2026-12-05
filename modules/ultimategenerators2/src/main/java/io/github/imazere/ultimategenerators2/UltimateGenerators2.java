package io.github.imazere.ultimategenerators2;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.ultimategenerators2.content.UltimateGenerators2Content;
import io.github.imazere.ultimategenerators2.machines.MachineBehaviors;
import io.github.imazere.ultimategenerators2.registry.ModBlocks;
import io.github.imazere.ultimategenerators2.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for UltimateGenerators2 (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(UltimateGenerators2.MOD_ID)
public class UltimateGenerators2 {
    public static final String MOD_ID = "ultimategenerators2";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static UltimateGenerators2 instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public UltimateGenerators2(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = UltimateGenerators2Content.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "UltimateGenerators2 first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static UltimateGenerators2 getInstance() {
        if (instance == null) {
            throw new IllegalStateException("UltimateGenerators2 is not loaded yet");
        }
        return instance;
    }
}
