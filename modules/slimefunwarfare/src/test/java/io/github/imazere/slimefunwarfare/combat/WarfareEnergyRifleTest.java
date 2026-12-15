package io.github.imazere.slimefunwarfare.combat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitEnergy;
import io.github.imazere.slimefunwarfare.guide.WarfareGuide;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareEnergyRifleTest {
    @Test
    void energyRifleSpendsFiveJoulesPerShot() {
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
                .tryUnlock(api.guide().researches().get(WarfareGuide.RESEARCH_HEAVY_WEAPONS).orElseThrow(), 40);

        PowerSuitEnergy.setStoredJoules(player, 10L);
        ItemUseContext ctx = ItemUseContext.inAir(Guns.GUN_ENERGY_RIFLE, player, "tester", true);
        assertTrue(api.listeners().dispatchItemUse(ctx));
        assertEquals(5L, PowerSuitEnergy.storedJoules(player));

        PowerSuitEnergy.setStoredJoules(player, 3L);
        assertFalse(api.listeners().dispatchItemUse(ctx));
        assertEquals(3L, PowerSuitEnergy.storedJoules(player));
        assertTrue(WarfareProjectileLaunch.energyRifleLaunchWired(api));
    }
}