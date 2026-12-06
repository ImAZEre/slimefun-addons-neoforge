package io.github.imazere.sfcalc;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

import io.github.imazere.sfcalc.bridge.SFCalcCommands;
import io.github.imazere.sfcalc.content.SFCalcContent;
import io.github.imazere.sfcalc.machines.MachineBehaviors;
import io.github.imazere.sfcalc.registry.ModBlocks;
import io.github.imazere.sfcalc.registry.ModItems;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * NeoForge entry for SFCalc (first playable slice).
 *
 * <p>Depends on {@code slimefun} core. Registers materials/machines into {@link Slimefun#api()}
 * and binds them via {@link MinecraftItemBridge}. Logical tick behaviours are registered via
 * {@link MachineBehaviors}.
 */
@Mod(SFCalc.MOD_ID)
public class SFCalc {
    public static final String MOD_ID = "sfcalc";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static SFCalc instance;

    private final MinecraftItemBridge itemBridge;
    private final MachineBehaviors machineBehaviors;

    public SFCalc(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;
        this.itemBridge = new MinecraftItemBridge(MOD_ID, ModItems.ITEMS, ModBlocks.BLOCKS);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        this.machineBehaviors = SFCalcContent.register(Slimefun.api(), itemBridge);
        NeoForge.EVENT_BUS.addListener(SFCalcCommands::onRegisterCommands);

        LOGGER.info(
                "SFCalc first slice loaded (slimefun items={}, bindings={}, tickers={})",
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

    public static SFCalc getInstance() {
        if (instance == null) {
            throw new IllegalStateException("SFCalc is not loaded yet");
        }
        return instance;
    }
}
