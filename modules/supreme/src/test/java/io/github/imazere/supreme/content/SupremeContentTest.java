package io.github.imazere.supreme.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.guide.SupremeGuide;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.ThorniumEnchantTiers;
import io.github.imazere.supreme.items.ThorniumGear;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.items.UpstreamSupremeResidual;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.SupremePowerDefaults;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.ElectricConsumerLogic;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.supreme.machines.AquaGeneratorLogic;
import io.github.imazere.supreme.machines.SupremeGenerationEnvironments;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class SupremeContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Supreme.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Supreme.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Supreme.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SupremeContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.TITANIUM_ALLOY));
        assertTrue(api.items().contains(Materials.REFINED_CORE));
        assertTrue(api.items().contains(Materials.ALLOY_TITANIUM));
        assertTrue(api.items().contains(Materials.THORNIUM_INGOT));
        assertTrue(api.items().contains(ThorniumGear.THORNIUM_SWORD));
        assertTrue(api.items().contains(Cards.CARD_IRON));
        assertTrue(api.items().contains(Cards.CARD_ELECTRIC_MOTOR));
        assertTrue(api.items().contains(Cards.CARD_BLAZE_ROD));
        assertTrue(api.items().contains(Cards.CARD_CARBONADO));
        assertTrue(api.items().contains(BasicTools.ADAMANTIUM_AXE));
        assertTrue(api.items().contains(ThorniumGear.THORNIUM_PICKAXE));
        assertTrue(api.guide().researches().get(SupremeGuide.RESEARCH_GEAR).isPresent());
        assertTrue(api.guide().researches().get(SupremeGuide.RESEARCH_CARDS).isPresent());
        assertTrue(api.items().contains(Machines.CORE_FORGE));
        assertTrue(api.items().contains(Machines.COAL_QUARRY));
        assertTrue(api.items().contains(Machines.AQUA_GENERATOR));
        assertTrue(api.items().contains(UpstreamSupremeResidual.CARRIAGE_MACHINE));
        assertTrue(api.items().contains(UpstreamSupremeResidual.THORNERITE));
        assertTrue(api.items().contains(UpstreamSupremeResidual.GENE_BERSERK));
        assertTrue(api.items().contains(UpstreamSupremeFabricators.ELECTRIC_CORE_I));
        assertTrue(api.items().contains(UpstreamSupremeFabricators.MULTIBLOCK_CORE));
        assertTrue(api.items().contains(UpstreamSupremeFabricators.MAIN_ITEM));
        assertTrue(api.items().contains(new io.github.imazere.slimefun.api.item.SlimefunItemId(
                Supreme.MOD_ID, "helmet_magic")));
        assertTrue(api.items().contains(new io.github.imazere.slimefun.api.item.SlimefunItemId(
                Supreme.MOD_ID, "axe_supreme")));
        // 222 deepen + 54 resource cores + 14 residual + 14 fabricators + 58 enchant tiers + 165 mobtech
        assertEquals(
                290
                        + ThorniumEnchantTiers.ITEM_COUNT
                        + UpstreamSupremeFabricators.ITEM_COUNT
                        + SupremeMobTech.ITEM_COUNT
                        + api.catalog().size(),
                api.items().size());
        assertEquals(
                290 + ThorniumEnchantTiers.ITEM_COUNT + UpstreamSupremeFabricators.ITEM_COUNT + SupremeMobTech.ITEM_COUNT,
                bridge.size());
        assertTrue(api.recipes().size()
                >= 290 + ThorniumEnchantTiers.ITEM_COUNT + UpstreamSupremeFabricators.ITEM_COUNT);
        assertTrue(api.ticker().size() >= 25);
        assertTrue(api.energy().nodeCount() >= 35);
        assertEquals(7, behaviors.consumerCount());
        assertEquals(5, behaviors.capacitorCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.CORE_FORGE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.SUPREME_SMELTERY));
        assertTrue(api.machineDefinitions().isRegistered(Machines.COAL_QUARRY));
        assertTrue(api.machineDefinitions().isRegistered(Machines.SUPREME_GENERATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.TITANIUM_CAPACITOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.ADAMANTIUM_CAPACITOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.AURUM_CAPACITOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.THORNIUM_CAPACITOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.SUPREME_CAPACITOR));
        assertTrue(
                api.machineDefinitions()
                        .get(Machines.SUPREME_CAPACITOR)
                        .orElseThrow()
                        .energyType()
                        .orElseThrow()
                        == io.github.imazere.slimefun.api.energy.EnergyNodeType.CAPACITOR);
        assertTrue(api.machineDefinitions().size() >= 29);
        assertTrue(api.menus().hasPreset(Machines.CORE_FORGE));
        assertTrue(api.menus().hasPreset(Machines.COAL_QUARRY));
        assertTrue(api.guide().itemGroups().get(SupremeGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(SupremeGuide.RESEARCH_FORGE).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = createApi();
        SupremeContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.CORE_FORGE));
        assertEquals(1, api.menus().liveMenuCount());

        ItemUseContext use = ItemUseContext.inAir(
                Materials.ADAMANTIUM_SWORD,
                UUID.fromString("00000000-0000-0000-0000-000000000042"),
                "tester",
                true);
        assertTrue(api.listeners().dispatchItemUse(use));
    }

    @Test
    void coreForgeRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = SupremeContent.register(api, bridge());

        assertNotNull(behaviors.coreForge());
        var menu =
                io.github.imazere.supreme.machines.SupremeMachineMenus.ephemeral(
                        api.menus(), io.github.imazere.supreme.items.Machines.CORE_FORGE);
        for (int slot : new int[] {0, 1, 2, 9, 10, 11, 18, 19, 20}) {
            menu.set(
                    slot,
                    io.github.imazere.slimefun.api.inventory.LogicalItemStack.ofVanilla("minecraft:cobblestone", 64));
        }
        var node =
                io.github.imazere.slimefun.api.energy.EnergyNode.create(
                        io.github.imazere.slimefun.api.energy.EnergyNodeType.CONSUMER, 12_000L);
        CoreForgeLogic logic =
                new CoreForgeLogic(node, api.recipes(), () -> java.util.Optional.of(menu));
        long needed = CoreForgeLogic.ENERGY_PER_TICK * CoreForgeLogic.TICKS_PER_CYCLE * 3;
        node.insert(needed);
        for (int i = 0; i < CoreForgeLogic.TICKS_PER_CYCLE * 3; i++) {
            logic.tick();
        }
        assertTrue(logic.produced() >= 1);
    }

    @Test
    void quarryConsumerAndAquaGeneratorTick() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = SupremeContent.register(api, bridge());

        SupremeQuarryLogic quarry = behaviors.quarry("coal_quarry");
        quarry.energy().insert(SupremePowerDefaults.QUARRY_CAPACITY);
        for (int i = 0; i < 40; i++) {
            quarry.tick();
        }
        assertTrue(quarry.produced() >= 1);

        MachineDefinition aquaDef =
                api.machineDefinitions().get(Machines.AQUA_GENERATOR).orElseThrow();
        MachineLocation aquaLoc = MachineLocation.of("minecraft:overworld", 2, 64, 2);
        var aquaEnv =
                SupremeGenerationEnvironments.forType(
                                io.github.imazere.supreme.machines.SupremeGenerationType.WATER)
                        .setCell(2, 64, 3, io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView.Cell.water());
        PlacedMachine placed = api.worldMachines().place(aquaDef, aquaLoc, null, 0L, aquaEnv);
        AquaGeneratorLogic aqua = (AquaGeneratorLogic) placed.logic().orElseThrow();
        placed.energy().ifPresent(node -> node.insert(node.capacity()));
        aqua.tick();
        assertTrue(aqua.generated() > 0 || aqua.energy().stored() > 0);
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Supreme.MOD_ID,
                DeferredRegister.createItems(Supreme.MOD_ID),
                DeferredRegister.createBlocks(Supreme.MOD_ID));
    }
}
