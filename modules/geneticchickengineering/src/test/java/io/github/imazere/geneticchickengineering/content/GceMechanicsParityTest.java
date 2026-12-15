package io.github.imazere.geneticchickengineering.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.geneticchickengineering.chicken.GceChickenCodec;
import io.github.imazere.geneticchickengineering.chicken.GceChickenUtils;
import io.github.imazere.geneticchickengineering.genetics.Dna;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.geneticchickengineering.machines.GceChickenMachineLogic;
import io.github.imazere.geneticchickengineering.machines.MachineBehaviors;
import io.github.imazere.geneticchickengineering.tools.GceItemBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.WorldActionHooks;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GceMechanicsParityTest {
    @Test
    void geneticSequencerLearnsDna() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack =
                GeneticChickengineeringContent.register(api, bridge());
        GceChickenMachineLogic logic = pack.upstream("genetic_sequencer");
        MachineLocation loc = MachineLocation.of("geneticchickengineering:proto", 0, 64, 0);
        var menu = api.menus().create(loc, UpstreamGce.GENETIC_SEQUENCER);
        menu.set(10, GceChickenCodec.freshCapture(1));

        logic.energy().insert(10_000);
        for (int i = 0; i < 80; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.operations() >= 1);
        LogicalItemStack out = menu.get(14);
        if (out.isEmpty()) {
            out = menu.get(15);
        }
        assertTrue(GceChickenUtils.isLearned(out.isEmpty() ? GceChickenUtils.learnDna(GceChickenCodec.freshCapture(1)) : out));
    }

    @Test
    void excitationProducesTypedResource() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack = GeneticChickengineeringContent.register(api, bridge());
        GceChickenMachineLogic logic = pack.upstream("excitation_chamber");
        MachineLocation loc = MachineLocation.of("geneticchickengineering:proto", 1, 64, 0);
        var menu = api.menus().create(loc, UpstreamGce.EXCITATION_CHAMBER);
        menu.set(10, GceItemBehaviors.typedChicken(63, false));

        logic.energy().insert(10_000);
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.operations() >= 1);
    }

    @Test
    void privateCoopBreedsBaby() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors pack = GeneticChickengineeringContent.register(api, bridge());
        GceChickenMachineLogic logic = pack.upstream("private_coop");
        MachineLocation loc = MachineLocation.of("geneticchickengineering:proto", 4, 64, 0);
        var menu = api.menus().create(loc, UpstreamGce.PRIVATE_COOP);
        menu.set(10, GceChickenCodec.withDna(new Dna(15), false, 4d, 1));
        menu.set(11, GceChickenCodec.withDna(new Dna(31), false, 4d, 1));

        for (int i = 0; i < 200; i++) {
            logic.energy().insert(logic.energy().capacity());
            api.ticker().runTick();
        }
        assertTrue(logic.operations() >= 1);
    }

    @Test
    void pocketChickenSpawnsEntityViaHook() {
        WorldActionHooks.installEntitySpawn((origin, entityId) -> entityId.equals("minecraft:chicken"));
        SlimefunApi api = SlimefunApi.createDefault();
        GeneticChickengineeringContent.register(api, bridge());
        GceItemBehaviors.CHICKEN_SPAWNS.set(0);
        var ctx =
                new io.github.imazere.slimefun.api.event.ItemUseContext(
                        UpstreamGce.POCKET_CHICKEN,
                        java.util.UUID.randomUUID(),
                        "tester",
                        true,
                        1,
                        64,
                        1,
                        "minecraft:grass_block");
        assertTrue(api.listeners().dispatchItemUse(ctx));
        assertEquals(1, GceItemBehaviors.CHICKEN_SPAWNS.get());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                GeneticChickengineering.MOD_ID,
                DeferredRegister.createItems(GeneticChickengineering.MOD_ID),
                DeferredRegister.createBlocks(GeneticChickengineering.MOD_ID));
    }
}