package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;

import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code Module} effect tags (logical; applied while a suit piece is worn). */
public enum PowerSuitModuleEffects {
    FALL_PROTECTION(PowerSuitModules.NANOFIBER_CUSHION),
    FLIGHT(PowerSuitModules.MINI_JETS),
    REGENERATION(PowerSuitModules.LIFE_SUPPORT),
    HEAT_SINK(PowerSuitModules.HEAT_SINKS),
    STRENGTH(PowerSuitModules.HYDRAULICS),
    SPRINT(PowerSuitModules.REACTION_WHEELS),
    RESISTANCE(PowerSuitModules.ENERGY_SHIELD),
    CONDUIT(PowerSuitModules.AQUAMASK),
    ENERGY_BOOST(PowerSuitModules.AUXILIARY_GENERATOR),
    JUMP(PowerSuitModules.ELECTRONIC_SPRINGS),
    HASTE(PowerSuitModules.MINI_PISTONS);

    private static final Map<SlimefunItemId, PowerSuitModuleEffects> BY_MODULE =
            Map.ofEntries(
                    Map.entry(PowerSuitModules.NANOFIBER_CUSHION, FALL_PROTECTION),
                    Map.entry(PowerSuitModules.MINI_JETS, FLIGHT),
                    Map.entry(PowerSuitModules.LIFE_SUPPORT, REGENERATION),
                    Map.entry(PowerSuitModules.HEAT_SINKS, HEAT_SINK),
                    Map.entry(PowerSuitModules.HYDRAULICS, STRENGTH),
                    Map.entry(PowerSuitModules.REACTION_WHEELS, SPRINT),
                    Map.entry(PowerSuitModules.ENERGY_SHIELD, RESISTANCE),
                    Map.entry(PowerSuitModules.AQUAMASK, CONDUIT),
                    Map.entry(PowerSuitModules.AUXILIARY_GENERATOR, ENERGY_BOOST),
                    Map.entry(PowerSuitModules.ELECTRONIC_SPRINGS, JUMP),
                    Map.entry(PowerSuitModules.MINI_PISTONS, HASTE));

    private final SlimefunItemId moduleId;

    PowerSuitModuleEffects(SlimefunItemId moduleId) {
        this.moduleId = moduleId;
    }

    public SlimefunItemId moduleId() {
        return moduleId;
    }

    public static PowerSuitModuleEffects forModule(SlimefunItemId module) {
        return BY_MODULE.get(module);
    }

    public static boolean allModulesMapped() {
        return BY_MODULE.size() == 11;
    }
}