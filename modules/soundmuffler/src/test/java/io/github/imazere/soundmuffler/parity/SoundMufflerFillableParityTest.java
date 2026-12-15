package io.github.imazere.soundmuffler.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.PlayLevelSoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.soundmuffler.bridge.SoundMufflerGameEvents;
import io.github.imazere.soundmuffler.content.SoundMufflerContent;
import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.soundmuffler.machines.SoundMufflerAudio;
import io.github.imazere.soundmuffler.machines.SoundMufflerLogic;
import io.github.imazere.soundmuffler.menu.SoundMufflerMenuLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Frozen denominator = 1 ({@code sound_muffler}). Informational counts — do not assert CLEAN. */
class SoundMufflerFillableParityTest {
    private static final int FILLABLE_DENOMINATOR = 1;

    @Test
    void frozenDenominatorIsOne() {
        assertEquals(1, FILLABLE_DENOMINATOR);
    }

    @Test
    void reportsParitySnapshot() {
        SlimefunApi api = register();
        int coreRecipes = SlimefunApi.createDefault().recipes().size();
        SoundMufflerRecipeAudit.Result recipes = SoundMufflerRecipeAudit.analyze(api, coreRecipes);

        int full = 0;
        int partial = 0;
        int missing = 0;
        List<String> partialNames = new ArrayList<>();

        if (recipes.recipeWins() && recipes.obtainable()) {
            if (probeEnergy(api) && probeMenu(api) && probeAudio(api)) {
                full++;
            } else {
                partial++;
                partialNames.add("sound_muffler");
            }
        } else {
            partial++;
            partialNames.add("sound_muffler");
        }

        System.out.println(
                "SOUNDMUFFLER_PARITY FULL=" + full + " PARTIAL=" + partial + " MISSING=" + missing);
        assertEquals(FILLABLE_DENOMINATOR, full + partial + missing);
        if (!partialNames.isEmpty()) {
            System.out.println("SOUNDMUFFLER_PARTIAL_NAMES=" + partialNames);
        }
    }

    @Test
    void shapedRecipeWinsFindCrafting() {
        SlimefunApi api = register();
        RecipeRegistry recipes = api.recipes();
        SlimefunRecipe recipe =
                recipes.byResult(Machines.SOUND_MUFFLER).stream().findFirst().orElseThrow();
        assertEquals(9, recipe.ingredients().size());
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.isEmptySlot()) {
                grid.add(LogicalItemStack.EMPTY);
            } else if (ingredient.slimefunId().isPresent()) {
                grid.add(LogicalItemStack.ofSlimefun(ingredient.slimefunId().get(), 1));
            } else {
                grid.add(LogicalItemStack.ofVanilla(ingredient.vanillaItemId().orElseThrow(), 1));
            }
        }
        assertEquals(
                Machines.SOUND_MUFFLER,
                recipes.findCrafting(RecipeType.ENHANCED_CRAFTING_TABLE, grid)
                        .orElseThrow()
                        .result());
    }

    @Test
    void energyDrainsEightJoulesPerTickWhenEnabled() {
        SlimefunApi api = register();
        SoundMufflerLogic logic = place(api, MachineLocation.of("minecraft:overworld", 0, 64, 0));
        logic.energy().insert(100);
        logic.setEnabled(true);
        long before = logic.energy().stored();
        logic.tick();
        assertEquals(before - SoundMufflerLogic.ENERGY_PER_TICK, logic.energy().stored());
        logic.setEnabled(false);
        long idle = logic.energy().stored();
        logic.tick();
        assertEquals(idle, logic.energy().stored());
    }

    @Test
    void menuVolumeAndEnableDefaultsAndClicks() {
        SlimefunApi api = register();
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 1, 64, 1);
        SoundMufflerLogic logic = place(api, loc);
        assertFalse(logic.enabled());
        assertEquals(SoundMufflerLogic.DEFAULT_VOLUME, logic.volume());

        BlockMenu menu = api.menus().create(loc, Machines.SOUND_MUFFLER);
        SoundMufflerMenuLogic.paint(menu, logic);
        assertEquals("minecraft:paper", menu.get(0).vanillaItemId().orElseThrow());
        assertEquals("minecraft:gunpowder", menu.get(8).vanillaItemId().orElseThrow());

        assertTrue(SoundMufflerMenuLogic.handleClick(logic, 8, true, false));
        assertTrue(logic.enabled());
        SoundMufflerMenuLogic.paint(menu, logic);
        assertEquals("minecraft:redstone", menu.get(8).vanillaItemId().orElseThrow());

        assertTrue(SoundMufflerMenuLogic.handleClick(logic, 0, true, false));
        assertEquals(20, logic.volume());
        assertTrue(SoundMufflerMenuLogic.handleClick(logic, 0, false, true));
        assertEquals(19, logic.volume());
    }

    @Test
    void entityPositionUsesSameAudioResolvePath() {
        SlimefunApi api = register();
        SoundMufflerLogic logic = place(api, MachineLocation.of("minecraft:overworld", 20, 64, 20));
        logic.energy().insert(64);
        logic.setEnabled(true);
        logic.setVolume(50);
        int entityX = 22;
        int entityY = 64;
        int entityZ = 21;
        SoundMufflerAudio.SoundAt atEntityBlock =
                new SoundMufflerAudio.SoundAt("minecraft:overworld", entityX, entityY, entityZ);
        assertEquals(0.5f, SoundMufflerAudio.resolve(api, atEntityBlock, 1f).volumeMultiplier().orElseThrow(), 0.001f);
    }

    @Test
    void findControllerPrefersActiveMufflerOverEarlierDisabled() {
        SlimefunApi api = register();
        place(api, MachineLocation.of("minecraft:overworld", 0, 70, 0));
        SoundMufflerLogic active = place(api, MachineLocation.of("minecraft:overworld", 5, 64, 5));
        active.energy().insert(32);
        active.setEnabled(true);
        active.setVolume(25);
        var effect = SoundMufflerAudio.resolve(
                api, new SoundMufflerAudio.SoundAt("minecraft:overworld", 5, 64, 6), 1f);
        assertEquals(0.25f, effect.volumeMultiplier().orElseThrow(), 0.001f);
    }

    @Test
    void gameEventsSubscribeAtPositionAndAtEntity() throws ReflectiveOperationException {
        Set<Class<?>> subscribed = new HashSet<>();
        for (Method method : SoundMufflerGameEvents.class.getDeclaredMethods()) {
            if (method.getAnnotation(SubscribeEvent.class) == null) {
                continue;
            }
            Class<?>[] params = method.getParameterTypes();
            assertEquals(1, params.length, method.getName());
            subscribed.add(params[0]);
        }
        assertTrue(subscribed.contains(PlayLevelSoundEvent.AtPosition.class));
        assertTrue(subscribed.contains(PlayLevelSoundEvent.AtEntity.class));
    }

    @Test
    void audioCancelsAtVolumeZeroAndScalesOtherwise() {
        SlimefunApi api = register();
        MachineLocation mufflerLoc = MachineLocation.of("minecraft:overworld", 10, 64, 10);
        SoundMufflerLogic logic = place(api, mufflerLoc);
        logic.energy().insert(100);
        logic.setEnabled(true);

        SoundMufflerAudio.SoundAt nearby = new SoundMufflerAudio.SoundAt("minecraft:overworld", 12, 64, 12);
        SoundMufflerAudio.MuffleEffect scaled =
                SoundMufflerAudio.resolve(api, nearby, 1.0f);
        assertEquals(0.1f, scaled.volumeMultiplier().orElseThrow(), 0.001f);

        logic.setVolume(0);
        assertTrue(SoundMufflerAudio.resolve(api, nearby, 1.0f).cancelled());

        logic.setEnabled(false);
        assertFalse(SoundMufflerAudio.resolve(api, nearby, 1.0f).cancelled());
    }

    private static boolean probeEnergy(SlimefunApi api) {
        SoundMufflerLogic logic = place(api, MachineLocation.of("minecraft:overworld", 0, 70, 0));
        return logic.energy().capacity() == SoundMufflerLogic.ENERGY_CAPACITY;
    }

    private static boolean probeMenu(SlimefunApi api) {
        SoundMufflerLogic logic = place(api, MachineLocation.of("minecraft:overworld", 0, 71, 0));
        return !logic.enabled() && logic.volume() == SoundMufflerLogic.DEFAULT_VOLUME;
    }

    private static boolean probeAudio(SlimefunApi api) {
        SoundMufflerLogic logic = place(api, MachineLocation.of("minecraft:overworld", 5, 64, 5));
        logic.energy().insert(32);
        logic.setEnabled(true);
        logic.setVolume(25);
        var effect = SoundMufflerAudio.resolve(
                api, new SoundMufflerAudio.SoundAt("minecraft:overworld", 5, 64, 6), 1f);
        return effect.volumeMultiplier().orElse(0f) == 0.25f;
    }

    private static SoundMufflerLogic place(SlimefunApi api, MachineLocation location) {
        MachineDefinition definition =
                api.machineDefinitions().get(Machines.SOUND_MUFFLER).orElseThrow();
        var placed = api.worldMachines().place(definition, location);
        return (SoundMufflerLogic) placed.logic().orElseThrow();
    }

    private static SlimefunApi register() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SoundMuffler.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SoundMuffler.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SoundMuffler.MOD_ID, items, blocks);
        SoundMufflerContent.register(api, bridge);
        return api;
    }
}