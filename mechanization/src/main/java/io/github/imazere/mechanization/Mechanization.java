package io.github.imazere.mechanization;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.mechanization.content.MechContent;
import io.github.imazere.mechanization.machines.MachineBehaviors;
import io.github.imazere.mechanization.registry.ModBlocks;
import io.github.imazere.mechanization.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for Mechanization - separate stack port (not a Wave addon peer).
 *
 * <p>Upstream: ICY105/Mechanization datapack. Depends on {@code slimefun} core API for items,
 * energy/tick, place->BE machine definitions, BlockMenu, multiblocks, listeners, and guide.
 */
@Mod(Mechanization.MOD_ID)
public class Mechanization {
    public static final String MOD_ID = "mechanization";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static Mechanization instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public Mechanization(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = MechContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "Mechanization separate-stack catalog loaded (slimefun items={}, mech bindings={}, tickers={})",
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

    public static Mechanization getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Mechanization is not loaded yet");
        }
        return instance;
    }
}
