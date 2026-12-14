package io.github.imazere.gastronomicon.crops;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.minecraft.world.item.ItemStack;

class GastroHarvestMathTest {
    @Test
    void immatureCropAlwaysOneDrop() {
        assertEquals(1, GastroHarvestMath.cropDropCount(ItemStack.EMPTY, 3, false));
    }

    @Test
    void matureCropUsesAtLeastBaseDropCount() {
        assertEquals(2, GastroHarvestMath.cropDropCount(ItemStack.EMPTY, 2, true));
    }
}