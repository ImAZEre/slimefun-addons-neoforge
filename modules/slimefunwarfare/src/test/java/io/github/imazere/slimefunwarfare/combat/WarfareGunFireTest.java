package io.github.imazere.slimefunwarfare.combat;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.gameplay.WarfareGunState;
import io.github.imazere.slimefunwarfare.guide.WarfareGuide;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareGunFireTest {
    @Test
    void pistolRespectsCooldownAndCombatProjectileRegistered() {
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
        assertTrue(WarfareGunState.tryFire(player, Guns.GUN_PISTOL));
        assertFalse(WarfareGunState.tryFire(player, Guns.GUN_PISTOL));
        assertTrue(api.combat().getProjectile(Guns.GUN_MACHINE_GUN).isPresent());

        UUID cooled = UUID.randomUUID();
        api.guide()
                .progress()
                .of(cooled)
                .tryUnlock(api.guide().researches().get(WarfareGuide.RESEARCH_FIREARMS).orElseThrow(), 25);
        ItemUseContext ctx = ItemUseContext.inAir(Guns.GUN_PISTOL, cooled, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(ctx));
    }
}