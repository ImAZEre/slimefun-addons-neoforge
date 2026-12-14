package io.github.imazere.fnamplifications;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.fnamplifications.content.FNAmplificationsContent;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.fnamplifications.registry.FnModDataComponents;
import io.github.imazere.fnamplifications.registry.ModBlocks;
import io.github.imazere.fnamplifications.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for FNAmplifications (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(FNAmplifications.MOD_ID)
public class FNAmplifications {
    public static final String MOD_ID = "fnamplifications";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static FNAmplifications instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public FNAmplifications(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        FnModDataComponents.DATA_COMPONENTS.register(modEventBus);

        this.machineBehaviors = FNAmplificationsContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "FNAmplifications first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static FNAmplifications getInstance() {
        if (instance == null) {
            throw new IllegalStateException("FNAmplifications is not loaded yet");
        }
        return instance;
    }
}
