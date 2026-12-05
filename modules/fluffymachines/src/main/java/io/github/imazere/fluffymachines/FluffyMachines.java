package io.github.imazere.fluffymachines;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.fluffymachines.content.FluffyContent;
import io.github.imazere.fluffymachines.machines.MachineBehaviors;
import io.github.imazere.fluffymachines.registry.ModBlocks;
import io.github.imazere.fluffymachines.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for FluffyMachines (full upstream catalog with logical tick/energy).
 *
 * <p>Depends on {@code slimefun} core. Registers tools/machines into {@link Slimefun#api()} and
 * binds them to NeoForge items/blocks via a dedicated {@link MinecraftItemBridge}.
 */
@Mod(FluffyMachines.MOD_ID)
public class FluffyMachines {
    public static final String MOD_ID = "fluffymachines";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static FluffyMachines instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public FluffyMachines(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = FluffyContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "FluffyMachines full catalog loaded (slimefun items={}, fm bindings={}, tickers={})",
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

    public static FluffyMachines getInstance() {
        if (instance == null) {
            throw new IllegalStateException("FluffyMachines is not loaded yet");
        }
        return instance;
    }
}
