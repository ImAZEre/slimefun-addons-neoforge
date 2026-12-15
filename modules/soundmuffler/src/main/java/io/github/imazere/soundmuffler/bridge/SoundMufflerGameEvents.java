package io.github.imazere.soundmuffler.bridge;

import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.PlayLevelSoundEvent;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.soundmuffler.machines.SoundMufflerAudio;
import io.github.imazere.slimefun.Slimefun;

@EventBusSubscriber(modid = SoundMuffler.MOD_ID)
public final class SoundMufflerGameEvents {
    private SoundMufflerGameEvents() {}

    @SubscribeEvent
    public static void onPlayLevelSound(PlayLevelSoundEvent.AtPosition event) {
        if (event.getLevel().isClientSide() || !Slimefun.isLoaded()) {
            return;
        }
        var pos = event.getPosition();
        SoundMufflerAudio.MuffleEffect effect =
                SoundMufflerAudio.resolve(
                        Slimefun.api(),
                        new SoundMufflerAudio.SoundAt(
                                dimensionId(event.getLevel()),
                                Mth.floor(pos.x),
                                Mth.floor(pos.y),
                                Mth.floor(pos.z)),
                        event.getOriginalVolume());
        apply(effect, event);
    }

    private static void apply(SoundMufflerAudio.MuffleEffect effect, PlayLevelSoundEvent.AtPosition event) {
        if (effect.cancelled()) {
            event.setCanceled(true);
            return;
        }
        effect.volumeMultiplier()
                .ifPresent(multiplier -> event.setNewVolume(event.getOriginalVolume() * multiplier));
    }

    private static String dimensionId(Level level) {
        return level.dimension().identifier().toString();
    }
}