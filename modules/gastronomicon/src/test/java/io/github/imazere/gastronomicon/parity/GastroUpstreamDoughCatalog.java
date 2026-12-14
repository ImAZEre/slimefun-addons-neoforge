package io.github.imazere.gastronomicon.parity;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

/** Upstream ItemSetup dough crafts (SimpleGastroFoodBuilder wheat + ShapedGastroRecipe flours). */
public final class GastroUpstreamDoughCatalog {
    private static final List<DoughExpectation> ALL = load();

    private GastroUpstreamDoughCatalog() {}

    public record DoughExpectation(
            String id, String result, String type, String kind, List<String> ingredients, String temperature) {}

    public static List<DoughExpectation> all() {
        return ALL;
    }

    private static List<DoughExpectation> load() {
        try (InputStream in =
                GastroUpstreamDoughCatalog.class.getResourceAsStream("/gastro-upstream-dough-crafts.json")) {
            if (in == null) {
                throw new IllegalStateException("missing gastro-upstream-dough-crafts.json");
            }
            String json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            List<DoughExpectation> list =
                    new Gson().fromJson(json, new TypeToken<List<DoughExpectation>>() {}.getType());
            return Collections.unmodifiableList(list);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}