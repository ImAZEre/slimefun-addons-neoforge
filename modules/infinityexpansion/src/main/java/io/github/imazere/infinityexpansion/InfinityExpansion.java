package io.github.imazere.infinityexpansion;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.infinityexpansion.content.InfinityContent;
import io.github.imazere.infinityexpansion.registry.ModBlocks;
import io.github.imazere.infinityexpansion.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for InfinityExpansion (full catalog port).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines/generators/gear/storage into
 * {@link Slimefun#api()} and binds them to NeoForge items/blocks via a dedicated
 * {@link MinecraftItemBridge}.
 */
@Mod(InfinityExpansion.MOD_ID)
public class InfinityExpansion {
    public static final String MOD_ID = "infinityexpansion";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static InfinityExpansion instance;

    private final MinecraftItemBridge itemBridge;

    public InfinityExpansion(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        InfinityContent.register(Slimefun.api(), itemBridge);

        LOGGER.info(
                "InfinityExpansion full catalog loaded (slimefun items={}, ie bindings={})",
                Slimefun.api().items().size(),
                itemBridge.size());
    }

    public MinecraftItemBridge itemBridge() {
        return itemBridge;
    }

    public static InfinityExpansion getInstance() {
        if (instance == null) {
            throw new IllegalStateException("InfinityExpansion is not loaded yet");
        }
        return instance;
    }
}
