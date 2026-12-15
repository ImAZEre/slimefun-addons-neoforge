package io.github.imazere.supreme.gameplay;

import java.util.Optional;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.ElectricCoreFabricatorLogic;
import io.github.imazere.supreme.machines.ElementalGeneratorLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.SupremeGenerationType;
import io.github.imazere.supreme.machines.SupremeMachineMenus;
import io.github.imazere.supreme.machines.SupremeMobTechCollectorLogic;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.SupremeQuarryOutputs;
import io.github.imazere.supreme.machines.SupremePowerDefaults;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;

/** Runs short production ticks on the same runtime machine classes used in-game (no bulk demo hooks). */
public final class SupremeProductionProbe {
    private SupremeProductionProbe() {}

    public static boolean demonstratesProduction(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        if (SupremeQuarryOutputs.hasOutputs(id)) {
            return quarryProduces(id, api);
        }
        if (isElementalGenerator(id)) {
            return generatorProduces(id);
        }
        if (UpstreamSupremeFabricators.ELECTRIC_CORE_I.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_II.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_III.equals(id)) {
            return fabricatorProduces(api);
        }
        if (isResourceCore(id)) {
            return coreForgeProduces(id, api);
        }
        if (SupremeSurvivalSources.simpleMobTechFromCollection().contains(id)) {
            return mobCollectorProduces(id, api);
        }
        return false;
    }

    private static boolean quarryProduces(SlimefunItemId quarryId, SlimefunApi api) {
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), quarryId);
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, SupremePowerDefaults.QUARRY_CAPACITY);
        SupremeQuarryLogic logic =
                new SupremeQuarryLogic(
                        quarryId,
                        energy,
                        SupremePowerDefaults.QUARRY_CONSUMPTION,
                        5,
                        () -> Optional.of(menu));
        energy.insert(SupremePowerDefaults.QUARRY_CAPACITY);
        for (int i = 0; i < 80; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean generatorProduces(SlimefunItemId id) {
        SupremeGenerationType type = generationTypeFor(id);
        StaticWorldEnvironmentView env = environmentFor(type);
        EnergyNode energy = EnergyNode.create(EnergyNodeType.GENERATOR, 5000);
        long perTick = perTickFor(id);
        ElementalGeneratorLogic logic = new ElementalGeneratorLogic(energy, perTick, type, env, 0, 64, 0);
        for (int i = 0; i < 20; i++) {
            logic.tick();
            if (logic.generated() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean fabricatorProduces(SlimefunApi api) {
        SlimefunItemId machine = UpstreamSupremeFabricators.ELECTRIC_CORE_I;
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), machine);
        menu.insert(LogicalItemStack.ofVanilla("cobblestone", 64 * 9));
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, SupremePowerDefaults.FABRICATOR_I_CAPACITY);
        ElectricCoreFabricatorLogic logic =
                new ElectricCoreFabricatorLogic(
                        energy,
                        SupremePowerDefaults.FABRICATOR_I_CONSUMPTION,
                        SupremePowerDefaults.FABRICATOR_I_SPEED,
                        api.recipes(),
                        () -> Optional.of(menu));
        energy.insert(SupremePowerDefaults.FABRICATOR_I_CAPACITY);
        for (int i = 0; i < 200; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean coreForgeProduces(SlimefunItemId coreId, SlimefunApi api) {
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), Machines.CORE_FORGE);
        String block = ResourceCores.CORE_STONE.equals(coreId) ? "minecraft:cobblestone" : "minecraft:granite";
        for (int slot : new int[] {0, 1, 2, 9, 10, 11, 18, 19, 20}) {
            menu.set(slot, LogicalItemStack.ofVanilla(block, 64));
        }
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, MachineBehaviors.CORE_FORGE_CAPACITY);
        CoreForgeLogic logic = new CoreForgeLogic(energy, api.recipes(), () -> Optional.of(menu));
        energy.insert(MachineBehaviors.CORE_FORGE_CAPACITY);
        for (int i = 0; i < 200; i++) {
            logic.tick();
            if (menuHas(menu, coreId)) {
                return true;
            }
        }
        return false;
    }

    private static boolean menuHas(BlockMenu menu, SlimefunItemId id) {
        for (int slot = 0; slot < menu.size(); slot++) {
            if (menu.get(slot).slimefunId().filter(id::equals).isPresent()) {
                return true;
            }
        }
        return false;
    }

    private static boolean mobCollectorProduces(SlimefunItemId mobTech, SlimefunApi api) {
        SupremeMobCollectionRuntime.recordMobSample(mobTech);
        BlockMenu menu = SupremeMachineMenus.ephemeral(api.menus(), Machines.MOB_TECH_COLLECTOR_MACHINE);
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 5000);
        SupremeMobTechCollectorLogic logic =
                new SupremeMobTechCollectorLogic(energy, 10, () -> Optional.of(menu), SupremeMobCollectionRuntime::pollPendingMobTech);
        energy.insert(5000);
        for (int i = 0; i < 20; i++) {
            logic.tick();
            if (logic.produced() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean isResourceCore(SlimefunItemId id) {
        String path = id.path();
        return path.startsWith("core_") && !path.startsWith("core_of_");
    }

    private static boolean isElementalGenerator(SlimefunItemId id) {
        return generationTypeFor(id) != null;
    }

    private static SupremeGenerationType generationTypeFor(SlimefunItemId id) {
        if (id.equals(Machines.BASIC_IGNIS_GENERATOR) || id.equals(Machines.IGNIS_GENERATOR)) {
            return SupremeGenerationType.FIRE;
        }
        if (id.equals(Machines.BASIC_VENTUS_GENERATOR) || id.equals(Machines.VENTUS_GENERATOR)) {
            return SupremeGenerationType.WIND;
        }
        if (id.equals(Machines.BASIC_AQUA_GENERATOR) || id.equals(Machines.AQUA_GENERATOR)) {
            return SupremeGenerationType.WATER;
        }
        if (id.equals(Machines.BASIC_LUX_GENERATOR) || id.equals(Machines.LUX_GENERATOR)) {
            return SupremeGenerationType.SKY;
        }
        if (id.equals(Machines.BASIC_LUMIUM_GENERATOR) || id.equals(Machines.LUMIUM_GENERATOR)) {
            return SupremeGenerationType.DARK;
        }
        if (id.equals(Machines.THORNIUM_GENERATOR) || id.equals(Machines.SUPREME_GENERATOR)) {
            return SupremeGenerationType.EVERY;
        }
        return null;
    }

    private static long perTickFor(SlimefunItemId id) {
        if (id.equals(Machines.BASIC_IGNIS_GENERATOR)) {
            return SupremePowerDefaults.GEN_BASIC_IGNIS_ENERGY;
        }
        if (id.equals(Machines.IGNIS_GENERATOR)) {
            return SupremePowerDefaults.GEN_IGNIS_ENERGY;
        }
        if (id.equals(Machines.BASIC_VENTUS_GENERATOR)) {
            return SupremePowerDefaults.GEN_BASIC_VENTUS_ENERGY;
        }
        if (id.equals(Machines.VENTUS_GENERATOR)) {
            return SupremePowerDefaults.GEN_VENTUS_ENERGY;
        }
        if (id.equals(Machines.BASIC_AQUA_GENERATOR)) {
            return SupremePowerDefaults.GEN_BASIC_AQUA_ENERGY;
        }
        if (id.equals(Machines.AQUA_GENERATOR)) {
            return SupremePowerDefaults.GEN_AQUA_ENERGY;
        }
        if (id.equals(Machines.BASIC_LUX_GENERATOR)) {
            return SupremePowerDefaults.GEN_BASIC_LUX_ENERGY;
        }
        if (id.equals(Machines.LUX_GENERATOR)) {
            return SupremePowerDefaults.GEN_LUX_ENERGY;
        }
        if (id.equals(Machines.BASIC_LUMIUM_GENERATOR)) {
            return SupremePowerDefaults.GEN_BASIC_LUMIUM_ENERGY;
        }
        if (id.equals(Machines.LUMIUM_GENERATOR)) {
            return SupremePowerDefaults.GEN_LUMIUM_ENERGY;
        }
        if (id.equals(Machines.THORNIUM_GENERATOR)) {
            return SupremePowerDefaults.GEN_THORNIUM_ENERGY;
        }
        if (id.equals(Machines.SUPREME_GENERATOR)) {
            return SupremePowerDefaults.GEN_SUPREME_ENERGY;
        }
        return 1;
    }

    private static StaticWorldEnvironmentView environmentFor(SupremeGenerationType type) {
        StaticWorldEnvironmentView env = new StaticWorldEnvironmentView("minecraft:overworld");
        return switch (type) {
            case FIRE -> env.setCell(1, 64, 0, StaticWorldEnvironmentView.Cell.lava());
            case WATER -> env.setCell(0, 64, 1, StaticWorldEnvironmentView.Cell.water());
            case WIND -> env.setHeight(0, 0, 120);
            case SKY -> env.setCell(0, 100, 0, StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));
            case DARK -> env.setCell(0, 64, 0, StaticWorldEnvironmentView.Cell.EMPTY.withLight(0));
            case EVERY -> env;
        };
    }
}