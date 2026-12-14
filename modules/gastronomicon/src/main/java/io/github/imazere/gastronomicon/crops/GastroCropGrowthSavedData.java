package io.github.imazere.gastronomicon.crops;

import java.util.List;
import java.util.Objects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import io.github.imazere.gastronomicon.Gastronomicon;

/** Overworld SavedData mirror of {@link CropGrowthTracker}. */
public final class GastroCropGrowthSavedData extends SavedData {
    public static final Codec<GastroCropGrowthSavedData> CODEC = RecordCodecBuilder.create(
            instance -> instance
                    .group(Codec.list(PlantEntry.CODEC)
                            .fieldOf("plants")
                            .forGetter(GastroCropGrowthSavedData::entries))
                    .apply(instance, GastroCropGrowthSavedData::new));

    public static final SavedDataType<GastroCropGrowthSavedData> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(Gastronomicon.MOD_ID, "crop_growth"),
            GastroCropGrowthSavedData::new,
            CODEC);

    private List<PlantEntry> entries;

    public GastroCropGrowthSavedData() {
        this.entries = List.of();
    }

    public GastroCropGrowthSavedData(List<PlantEntry> entries) {
        this.entries = List.copyOf(Objects.requireNonNull(entries, "entries"));
    }

    public List<PlantEntry> entries() {
        return entries;
    }

    public void pullFromTracker() {
        List<PlantEntry> next = new java.util.ArrayList<>();
        for (CropGrowthTracker.PlantSnapshot snap : CropGrowthTracker.snapshot()) {
            next.add(new PlantEntry(snap.key(), snap.seed(), snap.age()));
        }
        this.entries = List.copyOf(next);
        setDirty();
    }

    public void pushToTracker() {
        List<CropGrowthTracker.PlantSnapshot> snaps = new java.util.ArrayList<>();
        for (PlantEntry entry : entries) {
            snaps.add(new CropGrowthTracker.PlantSnapshot(entry.key(), entry.seed(), entry.age()));
        }
        CropGrowthTracker.loadSnapshot(snaps);
    }

    public record PlantEntry(String key, String seed, int age) {
        public static final Codec<PlantEntry> CODEC = RecordCodecBuilder.create(
                instance -> instance
                        .group(
                                Codec.STRING.fieldOf("key").forGetter(PlantEntry::key),
                                Codec.STRING.fieldOf("seed").forGetter(PlantEntry::seed),
                                Codec.INT.fieldOf("age").forGetter(PlantEntry::age))
                        .apply(instance, PlantEntry::new));
    }
}
