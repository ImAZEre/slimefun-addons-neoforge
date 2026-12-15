package io.github.imazere.soundmuffler.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.soundmuffler.guide.SoundMufflerGuide;
import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.soundmuffler.items.Materials;
import io.github.imazere.soundmuffler.items.UpstreamSoundMuffler;
import io.github.imazere.soundmuffler.machines.MachineBehaviors;
import io.github.imazere.soundmuffler.machines.SoundMufflerLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class SoundMufflerContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SoundMuffler.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SoundMuffler.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SoundMuffler.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SoundMufflerContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamSoundMuffler.SOUND_MUFFLER));
        assertTrue(api.items().contains(Materials.ACOUSTIC_FOAM));
        assertTrue(api.items().contains(Machines.SOUND_MUFFLER));
        assertEquals(8 + api.catalog().size(), api.items().size());
        assertEquals(8, bridge.size());
        assertTrue(api.recipes().size() >= 7);
        assertEquals(1, api.ticker().size());
        assertEquals(1, api.energy().nodeCount());
        assertEquals(1, behaviors.consumerCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.SOUND_MUFFLER));
        assertTrue(api.menus().hasPreset(Machines.SOUND_MUFFLER));
        assertTrue(api.guide().itemGroups().get(SoundMufflerGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void soundMufflerDefinitionUsesUpstreamEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        SoundMufflerContent.register(
                api,
                new MinecraftItemBridge(
                        SoundMuffler.MOD_ID,
                        DeferredRegister.createItems(SoundMuffler.MOD_ID),
                        DeferredRegister.createBlocks(SoundMuffler.MOD_ID)));

        assertTrue(api.machineDefinitions().get(Machines.SOUND_MUFFLER).isPresent());
        assertEquals(
                SoundMufflerLogic.ENERGY_CAPACITY,
                api.machineDefinitions().get(Machines.SOUND_MUFFLER).orElseThrow().energyCapacity());
    }
}
