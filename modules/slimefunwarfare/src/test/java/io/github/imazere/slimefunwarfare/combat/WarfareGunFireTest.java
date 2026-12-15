package io.github.imazere.slimefunwarfare.combat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.gameplay.WarfareGunState;
import io.github.imazere.slimefunwarfare.gameplay.WarfarePlayerAmmo;
import io.github.imazere.slimefunwarfare.guide.WarfareGuide;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareGunFireTest {
    @Test
    void pistolConsumesAmmoRespectsCooldownAndRecordsProjectile() {
        SlimefunApi api = SlimefunApi.createDefault();
        WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        UUID player = UUID.randomUUID();
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(WarfareGuide.RESEARCH_FIREARMS).orElseThrow(), 25);
        WarfarePlayerAmmo.grant(player, Ammo.IRON_BULLET, 2);

        ItemUseContext ctx = ItemUseContext.inAir(Guns.GUN_PISTOL, player, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(ctx));
        assertEquals(1, WarfarePlayerAmmo.count(player, Ammo.IRON_BULLET));
        assertEquals(1, WarfareProjectileLaunch.launchCount(Ammo.IRON_BULLET));

        assertFalse(api.listeners().dispatchItemUse(ctx));
        assertEquals(1, WarfarePlayerAmmo.count(player, Ammo.IRON_BULLET));
        assertFalse(WarfareGunState.canFire(player, Guns.GUN_PISTOL));
    }
}