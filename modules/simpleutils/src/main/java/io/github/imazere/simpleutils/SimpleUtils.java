package io.github.imazere.simpleutils;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.simpleutils.content.SimpleUtilsContent;
import io.github.imazere.simpleutils.machines.MachineBehaviors;
import io.github.imazere.simpleutils.registry.ModBlocks;
import io.github.imazere.simpleutils.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for SimpleUtils (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(SimpleUtils.MOD_ID)
public class SimpleUtils {
    public static final String MOD_ID = "simpleutils";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static SimpleUtils instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public SimpleUtils(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = SimpleUtilsContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "SimpleUtils first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static SimpleUtils getInstance() {
        if (instance == null) {
            throw new IllegalStateException("SimpleUtils is not loaded yet");
        }
        return instance;
    }
}
