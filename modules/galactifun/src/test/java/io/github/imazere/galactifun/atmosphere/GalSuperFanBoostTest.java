package io.github.imazere.galactifun.atmosphere;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GalSuperFanBoostTest {
    @Test
    void sequentialFifteenPercentMatchesUpstream() {
        assertEquals(1000, GalSuperFanBoost.boostedRange(1000, 0));
        assertEquals(1150, GalSuperFanBoost.boostedRange(1000, 1));
        assertEquals(1322, GalSuperFanBoost.boostedRange(1000, 2));
    }
}
