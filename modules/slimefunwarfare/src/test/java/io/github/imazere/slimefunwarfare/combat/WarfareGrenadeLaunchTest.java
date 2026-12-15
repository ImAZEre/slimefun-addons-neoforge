package io.github.imazere.slimefunwarfare.combat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.gameplay.WarfarePlayerAmmo;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareGrenadeLaunchTest {
    @Test
    void nitrogenTriiodideGrenadeBridgeSpawnsTaggedProjectile() {
        WarfareProjectileLaunch.clearLaunchesForTests();
        SlimefunApi api = SlimefunApi.createDefault();
        WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        UUID player = UUID.randomUUID();
        WarfarePlayerAmmo.grant(player, ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE, 1);
        ItemUseContext ctx =
                ItemUseContext.inAir(ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE, player, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(ctx));
        assertEquals(1, WarfareProjectileLaunch.launchCount(ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE));
        assertEquals(0, WarfarePlayerAmmo.count(player, ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE));
        assertTrue(WarfareProjectileLaunch.grenadeLaunchWired(api, ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE));
        assertTrue(WarfareThrowableFire.throwableBridgeRegistered());
    }
}