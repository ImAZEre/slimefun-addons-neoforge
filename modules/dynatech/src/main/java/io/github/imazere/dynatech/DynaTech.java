package io.github.imazere.dynatech;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.dynatech.content.DynaContent;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.dynatech.registry.DynaTechModDataComponents;
import io.github.imazere.dynatech.registry.ModBlocks;
import io.github.imazere.dynatech.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for DynaTech (full catalog).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines/tools into {@link Slimefun#api()}
 * and binds them to NeoForge items/blocks via a dedicated {@link MinecraftItemBridge}. Logical
 * generators / machines tick behaviours are registered via {@link MachineBehaviors}.
 */
@Mod(DynaTech.MOD_ID)
public class DynaTech {
    public static final String MOD_ID = "dynatech";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static DynaTech instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public DynaTech(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        DynaTechModDataComponents.DATA_COMPONENTS.register(modEventBus);

        this.machineBehaviors = DynaContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "DynaTech full catalog loaded (slimefun items={}, dt bindings={}, tickers={})",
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

    public static DynaTech getInstance() {
        if (instance == null) {
            throw new IllegalStateException("DynaTech is not loaded yet");
        }
        return instance;
    }
}
