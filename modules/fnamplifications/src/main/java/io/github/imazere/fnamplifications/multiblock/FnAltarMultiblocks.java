package io.github.imazere.fnamplifications.multiblock;

import java.util.concurrent.atomic.AtomicBoolean;

import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/** Structure previews for magic and stick altars (upstream multiblock UX). */
public final class FnAltarMultiblocks {
    private static final AtomicBoolean MAGIC = new AtomicBoolean();
    private static final AtomicBoolean STICK = new AtomicBoolean();

    private FnAltarMultiblocks() {}

    public static void register(MultiblockRegistry multiblocks) {
        registerMagic(multiblocks);
        registerStick(multiblocks);
    }

    public static boolean magicAltarRegistered() {
        return MAGIC.get();
    }

    public static boolean stickAltarRegistered() {
        return STICK.get();
    }

    private static void registerMagic(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(UpstreamFnResidual.FN_MAGIC_ALTAR))
                        .at(0, 1, 0, StructureBlockMatcher.vanilla("minecraft:enchanting_table"))
                        .rotatable(true)
                        .build();
        multiblocks.register(
                MultiblockDefinition.builder(UpstreamFnResidual.FN_MAGIC_ALTAR)
                        .displayName("Magic Altar")
                        .pattern(pattern)
                        .handler(FnAltarMultiblocks::onMagic)
                        .build());
        MAGIC.set(true);
    }

    private static void registerStick(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(UpstreamFnResidual.FN_STICK_ALTAR))
                        .at(0, 1, 0, StructureBlockMatcher.vanilla("minecraft:lectern"))
                        .rotatable(true)
                        .build();
        multiblocks.register(
                MultiblockDefinition.builder(UpstreamFnResidual.FN_STICK_ALTAR)
                        .displayName("Stick Altar")
                        .pattern(pattern)
                        .handler(FnAltarMultiblocks::onStick)
                        .build());
        STICK.set(true);
    }

    private static boolean onMagic(MultiblockInteraction interaction) {
        return interaction.matched() != null;
    }

    private static boolean onStick(MultiblockInteraction interaction) {
        return interaction.matched() != null;
    }
}