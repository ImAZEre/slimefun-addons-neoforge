package io.github.imazere.slimefunwarfare;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefunwarfare.registry.ModBlocks;
import io.github.imazere.slimefunwarfare.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for SlimefunWarfare (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(SlimefunWarfare.MOD_ID)
public class SlimefunWarfare {
    public static final String MOD_ID = "slimefunwarfare";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static SlimefunWarfare instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public SlimefunWarfare(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = WarfareContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "SlimefunWarfare first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static SlimefunWarfare getInstance() {
        if (instance == null) {
            throw new IllegalStateException("SlimefunWarfare is not loaded yet");
        }
        return instance;
    }
}
