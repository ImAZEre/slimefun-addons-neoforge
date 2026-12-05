package io.github.imazere.transcendence;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.transcendence.content.TranscEndenceContent;
import io.github.imazere.transcendence.machines.MachineBehaviors;
import io.github.imazere.transcendence.registry.ModBlocks;
import io.github.imazere.transcendence.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for TranscEndence (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(TranscEndence.MOD_ID)
public class TranscEndence {
    public static final String MOD_ID = "transcendence";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static TranscEndence instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public TranscEndence(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = TranscEndenceContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "TranscEndence first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static TranscEndence getInstance() {
        if (instance == null) {
            throw new IllegalStateException("TranscEndence is not loaded yet");
        }
        return instance;
    }
}
