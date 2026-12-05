package io.github.imazere.simpleutils;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

/**
 * Empty sample addon module for the slimefun-addons-neoforge monorepo.
 *
 * <p>Depends on {@code slimefun} (slimefun4-neoforge). Content ports land in later waves.
 */
@Mod(SimpleUtils.MOD_ID)
public class SimpleUtils {
    public static final String MOD_ID = "simpleutils";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SimpleUtils(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("SimpleUtils scaffold loaded (depends on slimefun)");
    }
}
