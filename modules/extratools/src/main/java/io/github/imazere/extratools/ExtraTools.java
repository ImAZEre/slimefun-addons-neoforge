package io.github.imazere.extratools;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.extratools.content.ExtraToolsContent;
import io.github.imazere.extratools.machines.MachineBehaviors;
import io.github.imazere.extratools.registry.ModBlocks;
import io.github.imazere.extratools.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for ExtraTools (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(ExtraTools.MOD_ID)
public class ExtraTools {
    public static final String MOD_ID = "extratools";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static ExtraTools instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public ExtraTools(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = ExtraToolsContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "ExtraTools first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static ExtraTools getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ExtraTools is not loaded yet");
        }
        return instance;
    }
}
