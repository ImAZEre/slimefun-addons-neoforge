package io.github.imazere.exoticgarden;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.exoticgarden.content.ExoticContent;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.exoticgarden.registry.ModBlocks;
import io.github.imazere.exoticgarden.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for ExoticGarden (full catalog port).
 *
 * <p>Depends on {@code slimefun} core. Registers plants/foods/trees/magical crops into
 * {@link Slimefun#api()} and binds them to NeoForge items/blocks via a dedicated
 * {@link MinecraftItemBridge}. Logical bush growth + Kitchen tickers are wired through
 * {@link PlantBehaviors}.
 */
@Mod(ExoticGarden.MOD_ID)
public class ExoticGarden {
    public static final String MOD_ID = "exoticgarden";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static ExoticGarden instance;

    private final MinecraftItemBridge itemBridge;
    private final PlantBehaviors plantBehaviors;

    public ExoticGarden(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.plantBehaviors = ExoticContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "ExoticGarden full catalog loaded (slimefun items={}, eg bindings={}, bush tickers={}, kitchen={})",
                Slimefun.api().items().size(),
                itemBridge.size(),
                plantBehaviors.bushes().size(),
                plantBehaviors.kitchen() != null);
    }

    public MinecraftItemBridge itemBridge() {
        return itemBridge;
    }

    public PlantBehaviors plantBehaviors() {
        return plantBehaviors;
    }

    public static ExoticGarden getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ExoticGarden is not loaded yet");
        }
        return instance;
    }
}
