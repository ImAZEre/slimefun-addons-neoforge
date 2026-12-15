package io.github.imazere.slimefunwarfare.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.content.WarfareContent;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WarfareBulletPressMenuTest {
    @Test
    void bulletPressMenuConsumesIronAndProducesBullet() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = WarfareContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunWarfare.MOD_ID,
                        DeferredRegister.createItems(SlimefunWarfare.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunWarfare.MOD_ID)));

        MachineLocation loc = MachineLocation.of("overworld", 1, 64, 1);
        BlockMenu menu = api.menus().create(loc, Machines.BULLET_PRESS);
        menu.set(BulletPressMachineLogic.INPUT_SLOTS[0], LogicalItemStack.ofVanilla("minecraft:iron_ingot", 1));
        behaviors.bulletPress().energy().insert(BulletPressMachineLogic.ENERGY_PER_CRAFT);

        assertTrue(BulletPressMachineLogic.craftOnce(menu, api.recipes(), behaviors.bulletPress()));
        assertEquals(1, behaviors.bulletPress().menuCrafts());
        int bullets = 0;
        for (int slot = 0; slot < 54; slot++) {
            if (menu.get(slot).slimefunId().orElse(null) != null
                    && menu.get(slot).slimefunId().get().equals(Ammo.IRON_BULLET)) {
                bullets += menu.get(slot).count();
            }
        }
        assertTrue(bullets >= 1);
    }
}