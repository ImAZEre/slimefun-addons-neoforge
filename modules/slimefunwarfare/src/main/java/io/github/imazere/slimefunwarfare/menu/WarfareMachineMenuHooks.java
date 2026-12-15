package io.github.imazere.slimefunwarfare.menu;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.machines.ElementalReactorLogic;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefunwarfare.machines.WarfareMachineCraftLogic;
import io.github.imazere.slimefunwarfare.machines.WarfareMachineEnergy;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.MachineMenuHook;
import io.github.imazere.slimefun.api.recipe.RecipeType;

public final class WarfareMachineMenuHooks {
    private WarfareMachineMenuHooks() {}

    public static void register(BlockMenuRegistry menus, MachineBehaviors behaviors) {
        menus.registerHook(
                Machines.BULLET_PRESS,
                hook(
                        Machines.BULLET_PRESS_TYPE,
                        behaviors.bulletPress().energy(),
                        WarfareMachineEnergy.BULLET_PRESS_CRAFT,
                        behaviors.bulletPress()::recordCraft,
                        () -> behaviors.bulletPress().markMenuHook()));
        menus.registerHook(
                Machines.AIR_LIQUEFIER,
                hook(
                        Machines.AIR_LIQUEFIER_TYPE,
                        behaviors.airLiquefier().energy(),
                        WarfareMachineEnergy.AIR_LIQUEFIER_CRAFT,
                        behaviors.airLiquefier()::recordMenuCraft,
                        () -> behaviors.airLiquefier().markMenuHook()));
        menus.registerHook(
                Machines.EXPLOSIVE_SYNTHESIZER,
                hook(
                        Machines.EXPLOSIVE_SYNTH_TYPE,
                        behaviors.explosiveSynthesizer().energy(),
                        WarfareMachineEnergy.EXPLOSIVE_SYNTH_CRAFT,
                        behaviors.explosiveSynthesizer()::recordMenuCraft,
                        () -> behaviors.explosiveSynthesizer().markMenuHook()));
        menus.registerHook(
                Machines.ION_EXCHANGE_SEPARATOR,
                hook(
                        Machines.ION_SEPARATOR_TYPE,
                        behaviors.ionSeparator().energy(),
                        WarfareMachineEnergy.ION_SEPARATOR_CRAFT,
                        behaviors.ionSeparator()::recordMenuCraft,
                        () -> behaviors.ionSeparator().markMenuHook()));
        menus.registerHook(
                Machines.BOOMINATOR_9000,
                hook(
                        Machines.BOOMINATOR_TYPE,
                        behaviors.boominator().energy(),
                        WarfareMachineEnergy.BOOMINATOR_CRAFT,
                        behaviors.boominator()::recordMenuCraft,
                        () -> behaviors.boominator().markMenuHook()));
        menus.registerHook(
                Machines.METEOR_ATTRACTOR,
                hook(
                        Machines.METEOR_ATTRACTOR_TYPE,
                        behaviors.meteorAttractor().energy(),
                        WarfareMachineEnergy.METEOR_ATTRACTOR_CRAFT,
                        behaviors.meteorAttractor()::recordMenuCraft,
                        () -> behaviors.meteorAttractor().markMenuHook()));
        menus.registerHook(
                Machines.ELEMENT_FORGE,
                hook(
                        Machines.ELEMENT_FORGE_TYPE,
                        behaviors.elementForge().energy(),
                        WarfareMachineEnergy.ELEMENT_FORGE_CRAFT,
                        behaviors.elementForge()::recordMenuCraft,
                        () -> behaviors.elementForge().markMenuHook()));
        menus.registerHook(
                Machines.ELEMENTAL_REACTOR,
                elementalReactorHook(behaviors.elementalReactor()));
        menus.registerHook(
                Machines.MODULE_MANIPULATOR, new ModuleManipulatorMenuHook(behaviors.moduleManipulator()));

        behaviors.bulletPress().markMenuHook();
        behaviors.airLiquefier().markMenuHook();
        behaviors.explosiveSynthesizer().markMenuHook();
        behaviors.ionSeparator().markMenuHook();
        behaviors.boominator().markMenuHook();
        behaviors.meteorAttractor().markMenuHook();
        behaviors.elementForge().markMenuHook();
        behaviors.elementalReactor().markMenuHook();
        behaviors.moduleManipulator().markMenuHook();
    }

    private static MachineMenuHook elementalReactorHook(ElementalReactorLogic logic) {
        logic.markMenuHook();
        return new MachineMenuHook() {
            @Override
            public boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
                if (slotIndex != WarfareMachineCraftLogic.OUTPUT_SLOT) {
                    return false;
                }
                return logic.tryProcessMenu(menu);
            }
        };
    }

    private static MachineMenuHook passiveHook(Runnable onReady) {
        onReady.run();
        return new MachineMenuHook() {};
    }

    private interface CraftSink {
        void accept(io.github.imazere.slimefun.api.item.SlimefunItemId id);
    }

    private static MachineMenuHook hook(
            RecipeType type,
            io.github.imazere.slimefun.api.energy.EnergyNode energy,
            long cost,
            CraftSink onCraft,
            Runnable onReady) {
        onReady.run();
        return new MachineMenuHook() {
            @Override
            public void onSlotsChanged(BlockMenu menu) {
                WarfareMachineCraftLogic.refreshPreview(menu, Slimefun.api().recipes(), type);
            }

            @Override
            public boolean onOutputActivated(BlockMenu menu, int slotIndex, boolean shiftClick) {
                if (slotIndex != WarfareMachineCraftLogic.OUTPUT_SLOT) {
                    return false;
                }
                return WarfareMachineCraftLogic.craftOnce(
                        menu, Slimefun.api().recipes(), type, energy, cost, onCraft::accept);
            }
        };
    }
}