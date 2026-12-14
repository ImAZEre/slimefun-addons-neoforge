package io.github.imazere.foxymachines;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.foxymachines.bridge.FoxyNeoForgeSetup;
import io.github.imazere.foxymachines.content.FoxyContent;
import io.github.imazere.foxymachines.machines.MachineBehaviors;
import io.github.imazere.foxymachines.registry.ModBlocks;
import io.github.imazere.foxymachines.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for FoxyMachines (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(FoxyMachines.MOD_ID)
public class FoxyMachines {
    public static final String MOD_ID = "foxymachines";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static FoxyMachines instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public FoxyMachines(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(FoxyNeoForgeSetup::registerChunkTickets);

        this.machineBehaviors = FoxyContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "FoxyMachines first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static FoxyMachines getInstance() {
        if (instance == null) {
            throw new IllegalStateException("FoxyMachines is not loaded yet");
        }
        return instance;
    }
}
