package io.github.imazere.slimefunwarfare.gameplay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.combat.WarfareThrowableFire;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareSuitDummyNukeProductionTest {
    @Test
    void productionPathsCloseStrictPartials() {
        SlimefunApi api = register();
        WarfareProductionDemonstration.demonstrateAll(api, api.guide());

        assertTrue(PowerSuitRuntime.armorEquipProductionWired());
        assertTrue(PowerSuitGeneratorRuntime.rechargeDemonstrated());
        assertTrue(PowerSuitEffects.equipModuleEffectsDemonstrated());
        assertTrue(DummyRuntime.productionEntityWired());
        assertTrue(WarfareNuclearBomb.distinctDetonationDemonstrated());
        assertTrue(WarfareNuclearBomb.wired(api));
        assertTrue(!WarfareThrowableFire.isThrowable(Explosives.NUCLEAR_BOMB));

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000101");
        assertTrue(PowerSuitEffects.hasModuleEffect(player, PowerSuitModules.HEAT_SINKS));
        assertTrue(PowerSuitEnergy.storedJoules(player) >= PowerSuitGeneratorRuntime.RECHARGE_J_PER_TICK);
    }

    @Test
    void strictGameplaySatisfiedForFormerPartials() {
        Registered reg = registerAll();
        WarfareProductionDemonstration.demonstrateAll(reg.api(), reg.api().guide());
        SlimefunApi api = reg.api();
        var behaviors = reg.behaviors();

        assertTrue(WarfareStrictGameplay.satisfies(PowerSuits.POWER_SUIT_HELMET, api, behaviors));
        assertTrue(WarfareStrictGameplay.satisfies(PowerSuits.POWER_SUIT_CHESTPLATE, api, behaviors));
        assertTrue(WarfareStrictGameplay.satisfies(PowerSuits.POWER_SUIT_GENERATOR, api, behaviors));
        assertTrue(WarfareStrictGameplay.satisfies(Explosives.NUCLEAR_BOMB, api, behaviors));
        assertTrue(WarfareStrictGameplay.satisfies(io.github.imazere.slimefunwarfare.items.Melee.DUMMY, api, behaviors));
    }

    private record Registered(SlimefunApi api, io.github.imazere.slimefunwarfare.machines.MachineBehaviors behaviors) {}

    private static Registered registerAll() {
        SlimefunApi api = SlimefunApi.createDefault();
        var behaviors =
                WarfareContent.register(
                        api,
                        new MinecraftItemBridge(
                                SlimefunWarfare.MOD_ID,
                                DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                                DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));
        return new Registered(api, behaviors);
    }

    private static SlimefunApi register() {
        return registerAll().api();
    }
}