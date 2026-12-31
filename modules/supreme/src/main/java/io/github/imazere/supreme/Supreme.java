package io.github.imazere.supreme;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.supreme.content.SupremeContent;
import io.github.imazere.supreme.gametest.SupremeGameTestRegistration;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.registry.ModBlocks;
import io.github.imazere.supreme.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for Supreme (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(Supreme.MOD_ID)
public class Supreme {
    public static final String MOD_ID = "supreme";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static Supreme instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public Supreme(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(SupremeGameTestRegistration::registerGameTests);

        this.machineBehaviors = SupremeContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "Supreme first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static Supreme getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Supreme is not loaded yet");
        }
        return instance;
    }
}
