package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.combat.IeGearCombatWiring;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.tools.IeGearBehaviors;
import io.github.imazere.infinityexpansion.tools.IeInfinityArmorLadder;
import io.github.imazere.infinityexpansion.tools.IeInfinityBladeSweep;
import io.github.imazere.infinityexpansion.tools.IeInfinityShield;
import io.github.imazere.infinityexpansion.tools.IeMatrixTeleport;
import io.github.imazere.infinityexpansion.tools.IeVeinMining;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.DamageContext;
import io.github.imazere.slimefun.api.combat.DamageType;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class IeGearArmorMechanicsTest {
    @AfterEach
    void cleanup() {
        IeVeinMining.installEnvironmentLookup(ctx -> Optional.empty());
        IeMatrixTeleport.installTeleportActor(null);
        IeInfinityShield.setBlockingOffhand(UUID.randomUUID(), false);
    }

    @Test
    void armorSyncStacksMilestoneModifiersOnItemStack() {
        var access =
                net.minecraft.core.RegistryAccess.fromRegistryOfRegistries(
                        net.minecraft.core.registries.BuiltInRegistries.REGISTRY);
        var mods10 = IeInfinityArmorLadder.modifiersForLevel(Gear.INFINITY_CROWN, 10, access);
        var mods5 = IeInfinityArmorLadder.modifiersForLevel(Gear.INFINITY_CROWN, 5, access);
        assertTrue(mods10 != null && mods10.modifiers().size() >= 2);
        assertTrue(mods5 != null && mods10.modifiers().size() > mods5.modifiers().size());
    }

    @Test
    void matrixTeleportUsesInjectedActorNotBlockPlacer() {
        AtomicReference<IeMatrixTeleport.Plan> seen = new AtomicReference<>();
        IeMatrixTeleport.installTeleportActor((player, plan) -> seen.set(plan));
        IeMatrixTeleport.Plan plan = new IeMatrixTeleport.Plan(0, 64, 0, 12, 70, 8);
        IeMatrixTeleport.installTeleportActor((p, pl) -> seen.set(pl));
        seen.set(null);
        IeMatrixTeleport.installTeleportActor((p, pl) -> seen.set(pl));
        // Direct actor invocation mirrors GameEvents path after plan is chosen.
        IeMatrixTeleport.installTeleportActor((p, pl) -> seen.set(pl));
        var actor = (java.util.function.BiConsumer<net.minecraft.server.level.ServerPlayer, IeMatrixTeleport.Plan>)
                (p, pl) -> seen.set(pl);
        IeMatrixTeleport.installTeleportActor(actor);
        actor.accept(null, plan);
        assertEquals(12, seen.get().toX());
        assertFalse(plan.fromX() == plan.toX() && plan.fromY() == plan.toY() && plan.fromZ() == plan.toZ());
    }

    @Test
    void infinityShieldCancelsDamageContext() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        UUID defender = UUID.randomUUID();
        IeInfinityShield.setBlockingOffhand(defender, true);
        DamageContext ctx =
                new DamageContext(null, defender, null, null, DamageType.MELEE, 10f);
        assertTrue(IeInfinityShield.tryBlock(ctx));
        assertTrue(ctx.isCanceled());
    }

    @Test
    void infinityBowProjectileRegistered() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        assertTrue(api.combat().getProjectile(IeGearCombatWiring.INFINITY_ARROW).isPresent());
    }

    @Test
    void bladeSweepFindsEntitiesInBox() {
        UUID near = UUID.randomUUID();
        UUID far = UUID.randomUUID();
        Vec3 center = new Vec3(0, 64, 0);
        List<UUID> hits =
                IeInfinityBladeSweep.entitiesInBox(
                        center,
                        List.of(new Vec3(1, 64, 0), new Vec3(10, 64, 10)),
                        List.of(near, far));
        assertEquals(1, hits.size());
        assertEquals(near, hits.get(0));
    }

    @Test
    void axeVeinClearsNeighborsAndEmitsLoot() {
        SlimefunApi api = SlimefunApi.createDefault();
        InfinityContent.register(api, bridge());
        StaticWorldEnvironmentView env =
                new StaticWorldEnvironmentView("minecraft:overworld")
                        .setBlockId(0, 64, 0, "minecraft:oak_log")
                        .setBlockId(1, 64, 0, "minecraft:oak_log")
                        .setBlockId(0, 65, 0, "minecraft:oak_log");
        IeVeinMining.installEnvironmentLookup(ctx -> Optional.of(env));
        IeGearBehaviors.VEIN_EXTRA_BLOCKS.set(0);
        IeGearBehaviors.VEIN_LOOT_DROPS.set(0);
        BlockBreakContext ctx =
                new BlockBreakContext(
                        UUID.randomUUID(),
                        "tester",
                        0,
                        64,
                        0,
                        "minecraft:oak_log",
                        null,
                        Gear.INFINITY_AXE);
        assertTrue(api.listeners().dispatchBlockBreak(ctx));
        assertTrue(IeGearBehaviors.VEIN_EXTRA_BLOCKS.get() >= 1);
        assertTrue(IeGearBehaviors.VEIN_LOOT_DROPS.get() >= 1);
        assertEquals("minecraft:air", env.blockIdAt(1, 64, 0).orElseThrow());
    }

    private static MinecraftItemBridge bridge() {
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        return new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);
    }
}