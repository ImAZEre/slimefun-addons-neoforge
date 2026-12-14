package io.github.imazere.galactifun;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

import io.github.imazere.galactifun.bridge.GalactifunCommands;
import io.github.imazere.galactifun.content.GalactifunContent;
import io.github.imazere.galactifun.registry.GalModChunkGenerators;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.galactifun.machines.MachineBehaviors;
import io.github.imazere.galactifun.registry.ModBlocks;
import io.github.imazere.galactifun.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for Galactifun (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers workshop materials/machines into
 * {@link Slimefun#api()} and binds them via {@link MinecraftItemBridge}. Logical Circuit Press /
 * Oxygen Collector tick behaviours are registered via {@link MachineBehaviors}.
 */
@Mod(Galactifun.MOD_ID)
public class Galactifun {
    public static final String MOD_ID = "galactifun";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static Galactifun instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public Galactifun(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        GalModDataComponents.DATA_COMPONENTS.register(modEventBus);
        GalModChunkGenerators.register(modEventBus);

        this.machineBehaviors = GalactifunContent.register(Slimefun.api(), itemBridge);
        NeoForge.EVENT_BUS.addListener(GalactifunCommands::onRegisterCommands);

        LOGGER.info(
                "Galactifun first slice loaded (slimefun items={}, gf bindings={}, tickers={})",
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

    public static Galactifun getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Galactifun is not loaded yet");
        }
        return instance;
    }
}
