package io.github.imazere.geneticchickengineering;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.geneticchickengineering.bridge.GceGameplayHooks;
import io.github.imazere.geneticchickengineering.content.GeneticChickengineeringContent;
import io.github.imazere.geneticchickengineering.machines.MachineBehaviors;
import io.github.imazere.geneticchickengineering.registry.ModBlocks;
import io.github.imazere.geneticchickengineering.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for GeneticChickengineering (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(GeneticChickengineering.MOD_ID)
public class GeneticChickengineering {
    public static final String MOD_ID = "geneticchickengineering";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static GeneticChickengineering instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public GeneticChickengineering(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = GeneticChickengineeringContent.register(Slimefun.api(), itemBridge);
        GceGameplayHooks.register();

        LOGGER.info(
                "GeneticChickengineering first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static GeneticChickengineering getInstance() {
        if (instance == null) {
            throw new IllegalStateException("GeneticChickengineering is not loaded yet");
        }
        return instance;
    }
}
