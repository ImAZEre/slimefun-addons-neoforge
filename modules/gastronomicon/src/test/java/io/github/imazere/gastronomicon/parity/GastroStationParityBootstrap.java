package io.github.imazere.gastronomicon.parity;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Slimefun / ExoticGarden ids referenced by upstream station recipe fixture (parity reachability only). */
public final class GastroStationParityBootstrap {
    private static final Set<SlimefunItemId> IDS = load();

    private GastroStationParityBootstrap() {}

    public static Set<SlimefunItemId> ids() {
        return IDS;
    }

    private static Set<SlimefunItemId> load() {
        try (InputStream in =
                GastroStationParityBootstrap.class.getResourceAsStream("/gastro-upstream-station-recipes.json")) {
            if (in == null) {
                return Set.of();
            }
            String json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            List<GastroUpstreamStationCatalog.StationExpectation> list = new Gson()
                    .fromJson(json, new TypeToken<List<GastroUpstreamStationCatalog.StationExpectation>>() {}.getType());
            Set<SlimefunItemId> ids = new HashSet<>();
            for (GastroUpstreamStationCatalog.StationExpectation row : list) {
                for (String ing : row.ingredients()) {
                    if (ing == null) {
                        continue;
                    }
                    if (ing.startsWith("exoticgarden:")) {
                        ids.add(SlimefunItemId.parse(ing));
                    } else if (ing.startsWith("slimefun:")) {
                        ids.add(SlimefunItemId.parse(ing));
                    }
                }
            }
            return Set.copyOf(ids);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}