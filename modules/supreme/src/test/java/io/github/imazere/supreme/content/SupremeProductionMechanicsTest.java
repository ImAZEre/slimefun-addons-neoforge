package io.github.imazere.supreme.content;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.supreme.bridge.SupremeGeneratorGameEvents;
import io.github.imazere.supreme.bridge.SupremeMachineProduction;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.machines.TechGeneratorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Placed machines + production entry points (DynaTech #145 / IE #171 pattern). */
class SupremeProductionMechanicsTest {
    @Test
    void ventusGeneratorTransfersThroughProductionPlacement() {
        SlimefunApi api = api();
        MachineLocation genLoc = MachineLocation.of("minecraft:overworld", 4, 64, 4);
        MachineLocation capLoc = MachineLocation.of("minecraft:overworld", 5, 64, 4);
        PlacedMachine gen =
                SupremeGeneratorGameEvents.placeGenerator(
                        api,
                        Machines.BASIC_VENTUS_GENERATOR,
                        genLoc,
                        SupremeGeneratorGameEvents.typeFor(Machines.BASIC_VENTUS_GENERATOR));
        PlacedMachine cap = SupremeMachineProduction.place(api, Machines.AURUM_CAPACITOR, capLoc);
        long before = cap.energy().orElseThrow().stored();
        for (int i = 0; i < 30; i++) {
            gen.logic().orElseThrow().tick();
            var gNode = gen.energy().orElseThrow();
            var cNode = cap.energy().orElseThrow();
            if (gNode.stored() > 0) {
                api.energy().transfer(gNode.id(), cNode.id(), gNode.stored());
            }
            if (cNode.stored() > before) {
                return;
            }
        }
        assertTrue(cap.energy().orElseThrow().stored() > before);
    }

    @Test
    void techGeneratorProcessesCardOnPlacedMachine() {
        SlimefunApi api = api();
        MachineLocation machineLoc = MachineLocation.of("minecraft:overworld", 22, 64, 20);
        MachineLocation genLoc = SupremeMachineProduction.neighbor(machineLoc, -1, 0, 0);
        SupremeMachineProduction.placeSupremeGeneratorForEnergy(api, genLoc);
        PlacedMachine placed = SupremeMachineProduction.place(api, Machines.TECH_GENERATOR, machineLoc);
        SupremeMachineProduction.energizeFromGenerator(api, genLoc, machineLoc, 100);
        TechGeneratorLogic logic = (TechGeneratorLogic) placed.logic().orElseThrow();
        BlockMenu menu = api.menus().create(machineLoc, Machines.TECH_GENERATOR);
        menu.insert(LogicalItemStack.ofSlimefun(Cards.CARD_STONE, 1));
        for (int i = 0; i < 150; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return;
            }
        }
        assertTrue(logic.produced() > 0);
    }

    private static SlimefunApi api() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Supreme.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Supreme.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Supreme.MOD_ID, items, blocks);
        SupremeContent.register(api, bridge);
        return api;
    }
}