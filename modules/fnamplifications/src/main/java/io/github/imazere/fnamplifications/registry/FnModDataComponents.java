package io.github.imazere.fnamplifications.registry;

import com.mojang.serialization.Codec;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;

/** FNAmplifications item data — staff uses, quiver storage, gem sockets/tiers. */
public final class FnModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, FNAmplifications.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STAFF_USES_LEFT =
            DATA_COMPONENTS.registerComponentType(
                    "staff_uses_left",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> QUIVER_ARROWS =
            DATA_COMPONENTS.registerComponentType(
                    "quiver_arrows",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> QUIVER_CAPACITY =
            DATA_COMPONENTS.registerComponentType(
                    "quiver_capacity",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    /** Comma-separated gem item paths socketed on gear. */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> GEM_SOCKETS =
            DATA_COMPONENTS.registerComponentType(
                    "gem_sockets",
                    builder -> builder
                            .persistent(Codec.STRING)
                            .networkSynchronized(ByteBufCodecs.STRING_UTF8));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> GEM_TIER =
            DATA_COMPONENTS.registerComponentType(
                    "gem_tier",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> GEM_RETURN_WEAPON =
            DATA_COMPONENTS.registerComponentType(
                    "gem_return_weapon",
                    builder -> builder
                            .persistent(Codec.BOOL)
                            .networkSynchronized(ByteBufCodecs.BOOL));

    /** Locomotion staff: stored entity UUID. */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> STAFF_LOCOMOTION_ENTITY =
            DATA_COMPONENTS.registerComponentType(
                    "staff_locomotion_entity",
                    builder -> builder
                            .persistent(Codec.STRING)
                            .networkSynchronized(ByteBufCodecs.STRING_UTF8));

    /** FN gear armor XP level stored on piece. */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FN_GEAR_LEVEL =
            DATA_COMPONENTS.registerComponentType(
                    "fn_gear_level",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FN_GEAR_PROGRESS =
            DATA_COMPONENTS.registerComponentType(
                    "fn_gear_progress",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FN_GEAR_PROGRESS_MAX =
            DATA_COMPONENTS.registerComponentType(
                    "fn_gear_progress_max",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> MYSTERY_STICK_ORIGIN =
            DATA_COMPONENTS.registerComponentType(
                    "mystery_stick_origin",
                    builder -> builder
                            .persistent(Codec.STRING)
                            .networkSynchronized(ByteBufCodecs.STRING_UTF8));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> MYSTERY_STICK_DAMAGE =
            DATA_COMPONENTS.registerComponentType(
                    "mystery_stick_damage",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT));

    private FnModDataComponents() {}
}