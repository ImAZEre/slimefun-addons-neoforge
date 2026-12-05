package io.github.imazere.fastmachines;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.fastmachines.content.FastMachinesContent;
import io.github.imazere.fastmachines.machines.MachineBehaviors;
import io.github.imazere.fastmachines.registry.ModBlocks;
import io.github.imazere.fastmachines.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for FastMachines (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(FastMachines.MOD_ID)
public class FastMachines {
    public static final String MOD_ID = "fastmachines";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static FastMachines instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public FastMachines(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = FastMachinesContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "FastMachines first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static FastMachines getInstance() {
        if (instance == null) {
            throw new IllegalStateException("FastMachines is not loaded yet");
        }
        return instance;
    }
}
