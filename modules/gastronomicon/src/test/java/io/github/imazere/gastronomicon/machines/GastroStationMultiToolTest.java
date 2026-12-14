package io.github.imazere.gastronomicon.machines;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;

class GastroStationMultiToolTest {
    @Test
    void scrambledEggsNeedsFryingPanAndWhisk() {
        SlimefunApi api = SlimefunApi.createDefault();
        io.github.imazere.gastronomicon.menu.GastroMenus.register(api.menus());
        var menu = api.menus().create(MachineLocation.of("prototype", 1, 64, 0), Machines.MULTI_STOVE);
        menu.set(10, LogicalItemStack.ofSlimefun(Tools.FRYING_PAN, 1));
        assertFalse(GastroStationTools.hasRequiredTools(menu, Foods.SCRAMBLED_EGGS, GastroStationToolSlots.COMPACT));
        menu.set(16, LogicalItemStack.ofSlimefun(Tools.WHISK, 1));
        assertTrue(GastroStationTools.hasRequiredTools(menu, Foods.SCRAMBLED_EGGS, GastroStationToolSlots.COMPACT));
    }

    @Test
    void beefBarleySoupNeedsKnifeAndSteelPot() {
        SlimefunApi api = SlimefunApi.createDefault();
        io.github.imazere.gastronomicon.menu.GastroMenus.register(api.menus());
        var menu = api.menus().create(MachineLocation.of("prototype", 2, 64, 0), Machines.MULTI_STOVE);
        menu.set(10, LogicalItemStack.ofSlimefun(Materials.KITCHEN_KNIFE, 1));
        assertFalse(GastroStationTools.hasRequiredTools(menu, Foods.BEEF_BARLEY_SOUP, GastroStationToolSlots.COMPACT));
        menu.set(9, LogicalItemStack.ofSlimefun(Materials.KITCHEN_KNIFE, 1));
        menu.set(10, LogicalItemStack.ofSlimefun(Tools.STEEL_POT, 1));
        assertTrue(GastroStationTools.hasRequiredTools(menu, Foods.BEEF_BARLEY_SOUP, GastroStationToolSlots.COMPACT));
    }

    @Test
    void firstToolOnlyCheckWasInsufficient() {
        assertFalse(
                GastroUpstreamStationMetadata.toolKeys(RemainingDishes.BACON_PIEROGIES).size() <= 1,
                "bacon_pierogies exercises three-tool matching");
    }
}