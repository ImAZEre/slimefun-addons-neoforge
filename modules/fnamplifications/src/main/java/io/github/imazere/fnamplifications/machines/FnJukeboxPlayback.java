package io.github.imazere.fnamplifications.machines;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Jukebox menu machines play disc audio at the placed machine (upstream ElectricJukebox). */
public final class FnJukeboxPlayback {
    private FnJukeboxPlayback() {}

    public static boolean menuPlaybackWired() {
        Identifier mapped = discSoundIdForItem(Identifier.parse("minecraft:music_disc_13"));
        return "music_disc.13".equals(mapped.getPath());
    }

    /** Item id {@code music_disc_13} → sound id {@code music_disc.13}. */
    public static Identifier discSoundIdForItem(Identifier itemId) {
        String path = itemId.getPath();
        if (path.startsWith("music_disc_")) {
            path = "music_disc." + path.substring("music_disc_".length());
        }
        return Identifier.fromNamespaceAndPath(itemId.getNamespace(), path);
    }

    public static boolean discSoundResolvable(Identifier itemId) {
        Identifier soundId = discSoundIdForItem(itemId);
        return BuiltInRegistries.SOUND_EVENT.containsKey(soundId);
    }

    public static void onDiscProduced(String machinePath, LogicalItemStack output, MachineLocation location) {
        if (!machinePath.startsWith("fn_jukebox_") || output == null || output.isEmpty()) {
            return;
        }
        Optional<String> vanillaId = output.vanillaItemId();
        if (vanillaId.isEmpty() || !vanillaId.get().contains("music_disc_")) {
            return;
        }
        ServerLevel level = resolveLevel(location);
        if (level == null) {
            return;
        }
        int x = location.x().orElse(0);
        int y = location.y().orElse(64);
        int z = location.z().orElse(0);
        BlockPos pos = new BlockPos(x, y, z);
        Identifier itemId = Identifier.parse(vanillaId.get());
        ItemStack disc = new ItemStack(BuiltInRegistries.ITEM.get(itemId).map(h -> h.value()).orElse(Blocks.AIR.asItem()));
        SoundEvent sound = resolveDiscSound(itemId);
        if (sound != null) {
            level.playSound(null, pos, sound, SoundSource.RECORDS, 4f, 1f);
        }
        BlockState state = level.getBlockState(pos);
        if (state.is(Blocks.JUKEBOX)) {
            BlockEntity entity = level.getBlockEntity(pos);
            if (entity instanceof JukeboxBlockEntity jukebox) {
                jukebox.setTheItem(disc.copy());
                level.setBlock(pos, state.setValue(JukeboxBlock.HAS_RECORD, true), 3);
            }
        }
    }

    private static SoundEvent resolveDiscSound(Identifier itemId) {
        Identifier soundId = discSoundIdForItem(itemId);
        return BuiltInRegistries.SOUND_EVENT.get(soundId).map(h -> h.value()).orElse(null);
    }

    private static ServerLevel resolveLevel(MachineLocation origin) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        String dim = origin.dimension().orElse("minecraft:overworld");
        for (ServerLevel level : server.getAllLevels()) {
            if (level.dimension().identifier().toString().equals(dim)) {
                return level;
            }
        }
        return server.overworld();
    }
}