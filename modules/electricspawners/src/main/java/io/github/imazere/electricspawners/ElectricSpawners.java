package io.github.imazere.electricspawners;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.electricspawners.content.ElectricSpawnersContent;
import io.github.imazere.electricspawners.machines.MachineBehaviors;
import io.github.imazere.electricspawners.registry.ModBlocks;
import io.github.imazere.electricspawners.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for ElectricSpawners (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(ElectricSpawners.MOD_ID)
public class ElectricSpawners {
    public static final String MOD_ID = "electricspawners";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static ElectricSpawners instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public ElectricSpawners(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = ElectricSpawnersContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "ElectricSpawners first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static ElectricSpawners getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ElectricSpawners is not loaded yet");
        }
        return instance;
    }
}
