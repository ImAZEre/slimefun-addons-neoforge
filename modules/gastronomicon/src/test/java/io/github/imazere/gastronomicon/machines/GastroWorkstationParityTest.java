package io.github.imazere.gastronomicon.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.parity.GastroUpstreamWorkstationParams;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GastroWorkstationParityTest {
    @Test
    void fishingNetTiersMatchUpstreamParams() {
        var i = GastroUpstreamWorkstationParams.fishingNet(Machines.FISHING_NET_I);
        assertEquals(8L, i.energyPerTick());
        assertEquals(32, i.ticksPerCycle());
        var iii = GastroUpstreamWorkstationParams.fishingNet(Machines.FISHING_NET_III);
        assertEquals(16L, iii.energyPerTick());
        assertEquals(4, iii.batchCount());
    }

    @Test
    void electricKitchenTiersMatchUpstreamParams() {
        assertEquals(32L, GastroUpstreamWorkstationParams.electricKitchen(Machines.ELECTRIC_KITCHEN).energyPerTick());
        assertEquals(64L, GastroUpstreamWorkstationParams.electricKitchen(Machines.ELECTRIC_KITCHEN_III).energyPerTick());
    }

    @Test
    void huntingTrapProducesOnPrototype() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("prototype", 16, 64, 0);
        api.menus().create(loc, Machines.HUNTING_TRAP);
        for (int i = 0; i < GastroUpstreamWorkstationParams.huntingTrapTicks() + 5; i++) {
            api.ticker().runTick();
        }
        int produced =
                behaviors.behaviors().stream()
                        .filter(GastroBiomePassiveProducerLogic.class::isInstance)
                        .mapToInt(m -> ((GastroBiomePassiveProducerLogic) m).produced())
                        .sum();
        assertTrue(produced >= 1);
    }

    @Test
    void crabTrapIsRegisteredMachine() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());
        assertTrue(api.machineDefinitions().isRegistered(Tools.CRAB_TRAP));
    }

    @Test
    void biomeTrapLootRespectsDesertBiome() {
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 0, 64, 0);
        StaticWorldEnvironmentView env = new StaticWorldEnvironmentView("minecraft:overworld");
        env.setCell(0, 64, 0, StaticWorldEnvironmentView.Cell.EMPTY.withBiome("minecraft:desert"));
        LogicalItemStack roll = GastroTrapLoot.rollHunting(loc, java.util.Optional.of(env));
        assertTrue(roll.vanillaItemId().isPresent());
    }

    @Test
    void fermenterRequiresWaterCatalystInSlot14() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("prototype", 4, 64, 0);
        var menu = api.menus().create(loc, Machines.FERMENTER);
        menu.set(10, LogicalItemStack.ofSlimefun(io.github.imazere.gastronomicon.items.Crops.SOYBEANS, 1));
        GastroRecipeMachineLogic logic = behaviors.recipeMachine("fermenter");
        int before = logic.crafted();
        for (int i = 0; i < 30; i++) {
            api.ticker().runTick();
        }
        assertEquals(before, logic.crafted(), "soy_sauce should not run without water catalyst");
        menu.set(14, LogicalItemStack.ofVanilla("minecraft:water_bucket", 1));
        for (int i = 0; i < 30; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.crafted() > before);
        assertEquals("minecraft:water_bucket", menu.get(14).vanillaItemId().orElseThrow());
    }

    @Test
    void waterBucketCraftRefundsEmptyBucket() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());
        var menu = api.menus().create(MachineLocation.of("prototype", 4, 64, 0), Machines.FERMENTER);
        var recipe =
                io.github.imazere.slimefun.api.recipe.SlimefunRecipe.ofIngredients(
                        io.github.imazere.gastronomicon.items.Foods.BARLEY_PORRIDGE,
                        Machines.MULTI_STOVE_TYPE,
                        io.github.imazere.slimefun.api.recipe.RecipeIngredient.ofVanilla("minecraft:water_bucket"));
        GastroFluidIngredients.refundBuckets(menu, recipe, GastroStationToolSlots.FERMENTER);
        assertEquals(
                "minecraft:bucket",
                menu.get(9).vanillaItemId().orElseThrow());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}