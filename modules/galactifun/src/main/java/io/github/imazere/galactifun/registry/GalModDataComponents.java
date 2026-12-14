package io.github.imazere.galactifun.registry;

import com.mojang.serialization.Codec;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;

/** Item-stored suit oxygen and upgrade counters (upstream {@code SpaceSuitProfile}). */
public final class GalModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Galactifun.MOD_ID);

    /** Upstream chest oxygen tank max is 3,600 units. */
    public static final int SUIT_OXYGEN_MAX = 3_600;

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SUIT_OXYGEN =
            DATA_COMPONENTS.registerComponentType(
                    "suit_oxygen",
                    builder -> builder
                            .persistent(Codec.intRange(0, SUIT_OXYGEN_MAX))
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> HEAT_UPGRADES =
            DATA_COMPONENTS.registerComponentType(
                    "heat_upgrades",
                    builder -> builder
                            .persistent(Codec.intRange(0, 3))
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> COLD_UPGRADES =
            DATA_COMPONENTS.registerComponentType(
                    "cold_upgrades",
                    builder -> builder
                            .persistent(Codec.intRange(0, 3))
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> RADIATION_UPGRADES =
            DATA_COMPONENTS.registerComponentType(
                    "radiation_upgrades",
                    builder -> builder
                            .persistent(Codec.intRange(0, 2))
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    private GalModDataComponents() {}
}