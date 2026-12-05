package io.github.imazere.advancedtech;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.advancedtech.content.AdvancedTechContent;
import io.github.imazere.advancedtech.machines.MachineBehaviors;
import io.github.imazere.advancedtech.registry.ModBlocks;
import io.github.imazere.advancedtech.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for AdvancedTech (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(AdvancedTech.MOD_ID)
public class AdvancedTech {
    public static final String MOD_ID = "advancedtech";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static AdvancedTech instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public AdvancedTech(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = AdvancedTechContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "AdvancedTech first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static AdvancedTech getInstance() {
        if (instance == null) {
            throw new IllegalStateException("AdvancedTech is not loaded yet");
        }
        return instance;
    }
}
