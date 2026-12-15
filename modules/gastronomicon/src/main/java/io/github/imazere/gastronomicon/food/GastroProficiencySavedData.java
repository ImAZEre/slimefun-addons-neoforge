package io.github.imazere.gastronomicon.food;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Overworld SavedData mirror of {@link GastroProficiency} per-player food scores. */
public final class GastroProficiencySavedData extends SavedData {
    public static final Codec<GastroProficiencySavedData> CODEC = RecordCodecBuilder.create(
            instance -> instance
                    .group(Codec.list(ScoreEntry.CODEC)
                            .fieldOf("scores")
                            .forGetter(GastroProficiencySavedData::entries))
                    .apply(instance, GastroProficiencySavedData::new));

    public static final SavedDataType<GastroProficiencySavedData> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(Gastronomicon.MOD_ID, "food_proficiency"),
            GastroProficiencySavedData::new,
            CODEC);

    private List<ScoreEntry> entries;

    public GastroProficiencySavedData() {
        this.entries = List.of();
    }

    public GastroProficiencySavedData(List<ScoreEntry> entries) {
        this.entries = List.copyOf(Objects.requireNonNull(entries, "entries"));
    }

    public List<ScoreEntry> entries() {
        return entries;
    }

    public void pullFromRuntime() {
        List<ScoreEntry> next = new ArrayList<>();
        for (GastroProficiency.ScoreSnapshot snap : GastroProficiency.snapshotScores()) {
            next.add(
                    new ScoreEntry(
                            snap.playerId().toString(),
                            snap.food().namespace() + ":" + snap.food().path(),
                            snap.score()));
        }
        this.entries = List.copyOf(next);
        setDirty();
    }

    public void pushToRuntime() {
        for (ScoreEntry entry : entries) {
            try {
                UUID player = UUID.fromString(entry.player());
                SlimefunItemId food = SlimefunItemId.parse(entry.food());
                GastroProficiency.loadScore(player, food, entry.score());
            } catch (RuntimeException ignored) {
                // skip corrupt rows
            }
        }
    }

    public record ScoreEntry(String player, String food, int score) {
        public static final Codec<ScoreEntry> CODEC = RecordCodecBuilder.create(
                instance -> instance
                        .group(
                                Codec.STRING.fieldOf("player").forGetter(ScoreEntry::player),
                                Codec.STRING.fieldOf("food").forGetter(ScoreEntry::food),
                                Codec.INT.fieldOf("score").forGetter(ScoreEntry::score))
                        .apply(instance, ScoreEntry::new));
    }
}