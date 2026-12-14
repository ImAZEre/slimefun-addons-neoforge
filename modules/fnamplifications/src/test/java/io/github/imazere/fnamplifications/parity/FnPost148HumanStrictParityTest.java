package io.github.imazere.fnamplifications.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.fnamplifications.gameplay.FnIntentionalResiduals;
import io.github.imazere.fnamplifications.gameplay.FnPost148HumanStrictParity;
import io.github.imazere.fnamplifications.tools.gear.FnGearLevelLadder;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

class FnPost148HumanStrictParityTest {
    @Test
    void post148GearBatchFull() {
        int full = 0;
        for (String path : FnPost148HumanStrictParity.post148Paths()) {
            assertTrue(
                    FnPost148HumanStrictParity.isFull(new SlimefunItemId("fnamplifications", path)),
                    "expected human FULL for " + path);
            full++;
        }
        assertEquals(FnPost148HumanStrictParity.POST148_PARTIAL_COUNT, full);
    }

    @Test
    void gearAttributesAccumulateEveryFiveLevels() {
        assertEquals(0, FnGearLevelLadder.attributeMilestoneCount(4));
        assertEquals(1, FnGearLevelLadder.attributeMilestoneCount(9));
        assertEquals(2, FnGearLevelLadder.attributeMilestoneCount(10));
        assertEquals(6, FnGearLevelLadder.attributeMilestoneCount(30));
        assertTrue(FnGearLevelLadder.attributesAccumulateByMilestone());
    }

    @Test
    void intentionalLootOnly() {
        assertTrue(FnIntentionalResiduals.isIntentional("fn_gem_loot"));
        assertEquals(1, FnIntentionalResiduals.allPaths().size());
    }

    @Test
    void harnessStillClean() {
        new FnFillableParityTest().strictBarTarget();
        new FnPost144HumanStrictParityTest().post144BatchFull();
    }
}