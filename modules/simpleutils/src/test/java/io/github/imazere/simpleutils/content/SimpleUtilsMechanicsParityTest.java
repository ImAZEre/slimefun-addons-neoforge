package io.github.imazere.simpleutils.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.machines.SimpleElevatorLogic;
import io.github.imazere.simpleutils.machines.SimpleSieveLogic;
import io.github.imazere.simpleutils.machines.SimpleWorkbenchLogic;
import io.github.imazere.simpleutils.machines.SimpleWorkbenchMenuHook;
import io.github.imazere.simpleutils.tools.SimpleWrenchLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public class SimpleUtilsMechanicsParityTest {
    private static final UUID PLAYER = UUID.fromString("00000000-0000-0000-0000-000000000042");

    @Test
    void wrenchBreaksPlayerHeadToAir() {
        SimpleWrenchLogic.resetForTests();
        SlimefunApi api = register();
        assertTrue(runWrenchProbe(api));
    }

    @Test
    void sieveProducesFromGravel() {
        assertTrue(runSieveProbe());
    }

    @Test
    void elevatorTeleportsAndCamouflages() {
        assertTrue(runElevatorProbe());
    }

    @Test
    void workbenchCraftsEctAndVanilla() {
        SlimefunApi api = register();
        assertTrue(runWorkbenchProbe(api));
    }

    public static boolean runWrenchProbe(SlimefunApi api) {
        StaticWorldEnvironmentView env = new StaticWorldEnvironmentView("minecraft:overworld");
        env.setBlockId(2, 64, 0, "minecraft:player_head");
        ItemUseContext ctx =
                new ItemUseContext(
                        UpstreamUtils.SIMPLE_WRENCH,
                        PLAYER,
                        "tester",
                        true,
                        2,
                        64,
                        0,
                        "minecraft:player_head");
        assertTrue(SimpleWrenchLogic.onItemUse(api, ctx, Optional.of(env)));
        assertEquals("minecraft:air", env.blockIdAt(2, 64, 0).orElseThrow());
        assertTrue(SimpleWrenchLogic.BREAKS.get() >= 1);
        return true;
    }

    public static boolean runSieveProbe() {
        assertTrue(SimpleSieveLogic.canSift("minecraft:gravel", null));
        assertFalse(SimpleSieveLogic.canSift("minecraft:dirt", null));
        Optional<LogicalItemStack> out = SimpleSieveLogic.rollOutput(7L);
        assertTrue(out.isPresent() && !out.get().isEmpty());
        assertTrue(SimpleSieveLogic.SIFTS.get() >= 1);
        return true;
    }

    public static boolean runElevatorProbe() {
        StaticWorldEnvironmentView env = new StaticWorldEnvironmentView("minecraft:overworld");
        String elev = UpstreamUtils.SIMPLE_ELEVATOR.toString();
        env.setBlockId(0, 64, 0, elev);
        env.setBlockId(0, 80, 0, elev);
        env.setBlockId(0, 63, 0, "minecraft:stone");
        Optional<SimpleElevatorLogic.TeleportTarget> up = SimpleElevatorLogic.findUp(0, 64, 0, env, 320);
        assertTrue(up.isPresent());
        assertEquals(80, up.get().y());
        assertTrue(SimpleElevatorLogic.teleport(env, new SimpleElevatorLogic.TeleportTarget(0, 64, 0), up.get()));
        for (int i = 0; i < 16; i++) {
            SimpleElevatorLogic.tickCamouflage(env, 0, 64, 0, i, 0);
        }
        assertEquals("minecraft:stone", env.blockIdAt(0, 64, 0).orElseThrow());
        assertTrue(SimpleElevatorLogic.TELEPORTS.get() >= 1);
        assertTrue(SimpleElevatorLogic.CAMOUFLAGE_TICKS.get() >= 1);
        return true;
    }

    public static boolean runWorkbenchProbe(SlimefunApi api) {
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 4, 64, 0);
        var menu = api.menus().create(loc, UpstreamUtils.SIMPLE_WORKBENCH);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:oak_planks", 1));
        menu.set(20, LogicalItemStack.ofVanilla("minecraft:oak_planks", 1));
        SimpleWorkbenchMenuHook hook =
                (SimpleWorkbenchMenuHook)
                        api.menus().hook(UpstreamUtils.SIMPLE_WORKBENCH).orElseThrow();
        hook.onSlotsChanged(menu);
        assertTrue(hook.onOutputActivated(menu, SimpleWorkbenchLogic.OUTPUT_SLOT, false));
        assertEquals("minecraft:stick", menu.get(SimpleWorkbenchLogic.OUTPUT_SLOT).vanillaItemId().orElseThrow());
        assertTrue(SimpleWorkbenchLogic.CRAFTS.get() >= 1);

        menu.set(10, LogicalItemStack.ofSlimefun(io.github.imazere.slimefun.api.item.SlimefunItemId.parse("slimefun:aluminum_ingot"), 1));
        menu.set(12, LogicalItemStack.ofSlimefun(io.github.imazere.slimefun.api.item.SlimefunItemId.parse("slimefun:aluminum_ingot"), 1));
        menu.set(20, LogicalItemStack.ofSlimefun(io.github.imazere.slimefun.api.item.SlimefunItemId.parse("slimefun:silver_ingot"), 1));
        menu.set(29, LogicalItemStack.ofSlimefun(io.github.imazere.slimefun.api.item.SlimefunItemId.parse("slimefun:aluminum_ingot"), 1));
        var gridHit =
                SimpleWorkbenchLogic.match(api.recipes(), SimpleWorkbenchLogic.readGrid(menu));
        assertTrue(gridHit.isPresent());
        assertEquals(UpstreamUtils.SIMPLE_WRENCH, gridHit.get().result().slimefunId().orElseThrow());
        return true;
    }

    @Test
    void upstreamRecipesWinFindCrafting() {
        SlimefunApi api = register();
        for (var recipe : api.recipes().recipes()) {
            if (!recipe.result().namespace().equals(SimpleUtils.MOD_ID)) {
                continue;
            }
            if (!SimpleUtilsRecipeAudit.UPSTREAM_BAR.contains(recipe.result())) {
                continue;
            }
            assertTrue(SimpleUtilsRecipeAudit.isWinningRecipe(api.recipes(), recipe), recipe.result().toString());
        }
    }

    private static SlimefunApi register() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge =
                new MinecraftItemBridge(
                        SimpleUtils.MOD_ID,
                        DeferredRegister.createItems(SimpleUtils.MOD_ID),
                        DeferredRegister.createBlocks(SimpleUtils.MOD_ID));
        SimpleUtilsContent.register(api, bridge);
        return api;
    }
}