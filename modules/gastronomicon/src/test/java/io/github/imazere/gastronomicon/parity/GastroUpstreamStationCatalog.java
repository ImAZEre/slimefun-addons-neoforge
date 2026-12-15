package io.github.imazere.gastronomicon.parity;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream ItemSetup station recipes (SimpleGastroFoodBuilder / GastroFoodBuilder). */
public final class GastroUpstreamStationCatalog {
    private static final Map<String, StationExpectation> BY_RESULT = load();

    private GastroUpstreamStationCatalog() {}

    public record StationExpectation(
            String result,
            String type,
            List<String> ingredients,
            List<String> tools,
            String temperature,
            String container) {}

    public static Optional<StationExpectation> forPortId(SlimefunItemId id) {
        if (!Gastronomicon.MOD_ID.equals(id.namespace())) {
            return Optional.empty();
        }
        return Optional.ofNullable(BY_RESULT.get(id.path()));
    }

    public static int rosterSize() {
        return BY_RESULT.size();
    }

    public static List<StationExpectation> allExpectations() {
        return List.copyOf(BY_RESULT.values());
    }

    private static Map<String, StationExpectation> load() {
        try (InputStream in =
                GastroUpstreamStationCatalog.class.getResourceAsStream("/gastro-upstream-station-recipes.json")) {
            if (in == null) {
                throw new IllegalStateException("missing gastro-upstream-station-recipes.json");
            }
            String json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            List<StationExpectation> list = new Gson()
                    .fromJson(json, new TypeToken<List<StationExpectation>>() {}.getType());
            Map<String, StationExpectation> map = new HashMap<>();
            for (StationExpectation row : list) {
                if (row.ingredients().stream().anyMatch(s -> s != null && s.startsWith("unresolved:"))) {
                    continue;
                }
                map.put(row.result(), row);
            }
            return Collections.unmodifiableMap(map);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}