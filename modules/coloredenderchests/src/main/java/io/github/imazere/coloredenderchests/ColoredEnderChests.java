package io.github.imazere.coloredenderchests;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.coloredenderchests.content.ColoredEnderChestsContent;
import io.github.imazere.coloredenderchests.machines.MachineBehaviors;
import io.github.imazere.coloredenderchests.registry.ModBlocks;
import io.github.imazere.coloredenderchests.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for ColoredEnderChests (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(ColoredEnderChests.MOD_ID)
public class ColoredEnderChests {
    public static final String MOD_ID = "coloredenderchests";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static ColoredEnderChests instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public ColoredEnderChests(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = ColoredEnderChestsContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "ColoredEnderChests first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static ColoredEnderChests getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ColoredEnderChests is not loaded yet");
        }
        return instance;
    }
}
