package io.github.imazere.betternucleargenerator;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.betternucleargenerator.content.BetterNuclearGeneratorContent;
import io.github.imazere.betternucleargenerator.machines.MachineBehaviors;
import io.github.imazere.betternucleargenerator.registry.ModBlocks;
import io.github.imazere.betternucleargenerator.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for BetterNuclearGenerator (upstream Better Reactor parity + demo slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(BetterNuclearGenerator.MOD_ID)
public class BetterNuclearGenerator {
    public static final String MOD_ID = "betternucleargenerator";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static BetterNuclearGenerator instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public BetterNuclearGenerator(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = BetterNuclearGeneratorContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "BetterNuclearGenerator loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static BetterNuclearGenerator getInstance() {
        if (instance == null) {
            throw new IllegalStateException("BetterNuclearGenerator is not loaded yet");
        }
        return instance;
    }
}
