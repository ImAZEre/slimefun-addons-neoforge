package io.github.imazere.galactifun.world;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.junit.jupiter.api.Test;

class GalAlienDimensionJsonTest {
    private static final List<String> DIMENSIONS =
            List.of("moon", "mars", "venus", "io", "titan", "europa", "enceladus", "earth_orbit");

    @Test
    void alienDimensionsUseNativeChunkGenerator() throws Exception {
        for (String name : DIMENSIONS) {
            String resource = "/data/galactifun/dimension/" + name + ".json";
            try (var in = GalAlienDimensionJsonTest.class.getResourceAsStream(resource)) {
                assertNotNull(in, "missing dimension json " + resource);
                String json = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                assertTrue(json.contains("\"type\": \"galactifun:alien\""), name);
                assertTrue(!json.contains("minecraft:flat"), name);
            }
        }
    }
}