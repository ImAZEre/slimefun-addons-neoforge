package io.github.imazere.galactifun.universe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

class GalKnowledgeStateTest {
    @Test
    void observeGrantsBasicKnowledge() {
        GalKnowledgeState state = new GalKnowledgeState();
        UUID player = UUID.randomUUID();
        assertTrue(state.startObserve(player, "moon", 1));
        state.tickObserveJobs();
        assertEquals(GalKnowledgeLevel.BASIC, state.level(player, "moon"));
        assertTrue(state.canTravelTo(player, GalUniverse.byId("moon").orElseThrow()));
    }

    @Test
    void cannotDoubleObserve() {
        GalKnowledgeState state = new GalKnowledgeState();
        UUID player = UUID.randomUUID();
        assertTrue(state.startObserve(player, "mars", 10));
        assertFalse(state.startObserve(player, "moon", 10));
    }
}