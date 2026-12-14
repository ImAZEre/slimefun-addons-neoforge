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

/** Upstream ItemSetup ECT craft expectations @ SchnTgaiSpock/Gastronomicon 734bf94 lineage. */
public final class GastroUpstreamCraftCatalog {
    private static final Map<String, CraftExpectation> BY_RESULT_PATH = load();

    private GastroUpstreamCraftCatalog() {}

    /** Gson fields match {@code gastro-upstream-crafts.json}. */
    public record CraftExpectation(String result, String type, List<String> grid) {}

    public static Optional<CraftExpectation> forPortId(SlimefunItemId id) {
        if (!Gastronomicon.MOD_ID.equals(id.namespace())) {
            return Optional.empty();
        }
        String path = normalizePortPath(id.path());
        return Optional.ofNullable(BY_RESULT_PATH.get(path));
    }

    public static int craftRosterSize() {
        return BY_RESULT_PATH.size();
    }

    private static String normalizePortPath(String path) {
        return switch (path) {
            case "grain_mill", "mill" -> "mill";
            case "electric_kitchen", "electric_kitchen_i" -> "electric_kitchen_i";
            case "fishing_net", "fishing_net_i" -> "fishing_net_i";
            default -> path;
        };
    }

    private static Map<String, CraftExpectation> load() {
        try (InputStream in =
                GastroUpstreamCraftCatalog.class.getResourceAsStream("/gastro-upstream-crafts.json")) {
            if (in == null) {
                throw new IllegalStateException("missing gastro-upstream-crafts.json");
            }
            String json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            List<CraftExpectation> list = new Gson()
                    .fromJson(json, new TypeToken<List<CraftExpectation>>() {}.getType());
            Map<String, CraftExpectation> map = new HashMap<>();
            for (CraftExpectation row : list) {
                map.put(row.result(), row);
            }
            return Collections.unmodifiableMap(map);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}