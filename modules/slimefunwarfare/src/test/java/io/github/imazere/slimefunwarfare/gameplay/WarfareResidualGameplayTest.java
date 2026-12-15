package io.github.imazere.slimefunwarfare.gameplay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.machines.ElementalReactorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.DamageContext;
import io.github.imazere.slimefun.api.combat.DamageType;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareResidualGameplayTest {
    @Test
    void moduleEffectsForHydraulicsAndNanofiber() {
        SlimefunApi api = register();
        UUID player = UUID.randomUUID();
        BlockMenu menu =
                api.menus()
                        .create(MachineLocation.of("overworld", 0, 64, 0), Machines.MODULE_MANIPULATOR);
        PowerSuitRuntime.SuitBinding binding = PowerSuitRuntime.SuitBinding.of(menu, 11);
        PowerSuitRuntime.installModuleOnBinding(
                binding, PowerSuits.POWER_SUIT_CHESTPLATE, PowerSuitModules.HYDRAULICS);
        PowerSuitRuntime.markWorn(player, PowerSuits.POWER_SUIT_CHESTPLATE, binding);
        assertEquals(PowerSuitModuleEffects.STRENGTH, PowerSuitEffects.effectKind(player, PowerSuitModules.HYDRAULICS));

        PowerSuitRuntime.installModuleOnBinding(
                binding, PowerSuits.POWER_SUIT_BOOTS, PowerSuitModules.NANOFIBER_CUSHION);
        PowerSuitRuntime.markWorn(player, PowerSuits.POWER_SUIT_BOOTS, binding);
        assertEquals(
                PowerSuitModuleEffects.FALL_PROTECTION,
                PowerSuitEffects.effectKind(player, PowerSuitModules.NANOFIBER_CUSHION));
    }

    @Test
    void dummySpawnDamageReportAndRemove() {
        SlimefunApi api = register();
        UUID player = UUID.randomUUID();
        ItemUseContext spawn = ItemUseContext.inAir(Melee.DUMMY, player, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(spawn));
        assertTrue(DummyRuntime.hasSpawned(player));
        DummyRuntime.reportDamage(player, 7);
        assertEquals(7, DummyRuntime.lastReportedDamage(player));
        ItemUseContext remove = ItemUseContext.inAir(Melee.DUMMY, player, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(remove));
        assertFalse(DummyRuntime.hasSpawned(player));
    }

    @Test
    void radioEncryptionKeyRoundTrip() {
        RadioRuntime.clearForTests();
        SlimefunApi api = register();
        UUID player = UUID.randomUUID();
        assertTrue(api.listeners().dispatchItemUse(ItemUseContext.inAir(Components.RADIO, player, "a", true)));
        assertTrue(RadioRuntime.roundTripWired(player));
        assertTrue(RadioRuntime.trySendRadioChat(player, "contact"));
        assertEquals(1, RadioRuntime.messagesForKey(RadioRuntime.encryptionKey(player)).size());
    }

    @Test
    void elementalReactorInsertsEnergyFromMenuInputs() {
        SlimefunApi api = SlimefunApi.createDefault();
        var behaviors =
                WarfareContent.register(
                        api,
                        new MinecraftItemBridge(
                                SlimefunWarfare.MOD_ID,
                                DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                                DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));
        ElementalReactorLogic reactor = behaviors.elementalReactor();
        BlockMenu menu =
                api.menus().create(MachineLocation.of("overworld", 1, 64, 0), Machines.ELEMENTAL_REACTOR);
        menu.set(10, LogicalItemStack.ofSlimefun(PowerSuits.UNPATENTABLIUM, 1));
        menu.set(11, LogicalItemStack.ofSlimefun(Components.SEGGANESSON, 1));
        long before = reactor.energy().stored();
        assertTrue(reactor.tryProcessMenu(menu));
        assertEquals(before + ElementalReactorLogic.ENERGY_PER_CYCLE, reactor.energy().stored());
    }

    @Test
    void energyBladeDrainsJoulesOnToolDamage() {
        SlimefunApi api = register();
        UUID attacker = UUID.randomUUID();
        PowerSuitEnergy.setStoredJoules(attacker, 10L);
        DamageContext ctx =
                new DamageContext(
                        attacker,
                        UUID.randomUUID(),
                        Melee.ENERGY_BLADE,
                        null,
                        DamageType.MELEE,
                        4f);
        assertTrue(api.combat().dispatchDamage(ctx));
        assertEquals(5L, PowerSuitEnergy.storedJoules(attacker));
    }

    private static SlimefunApi register() {
        SlimefunApi api = SlimefunApi.createDefault();
        WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));
        return api;
    }
}