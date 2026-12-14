package io.github.imazere.dynatech.registry;

import com.mojang.serialization.Codec;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;

/** DynaTech item data components (binder stored tesseract location). */
public final class DynaTechModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, DynaTech.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> TESSERACT_BINDER_LOC =
            DATA_COMPONENTS.registerComponentType(
                    "tesseract_binder_location",
                    builder -> builder
                            .persistent(Codec.STRING)
                            .networkSynchronized(ByteBufCodecs.STRING_UTF8));

    private DynaTechModDataComponents() {}
}