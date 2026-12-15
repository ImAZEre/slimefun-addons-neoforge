package io.github.imazere.slimefunwarfare.content;

import io.github.imazere.slimefunwarfare.combat.WarfareCombatWiring;
import io.github.imazere.slimefunwarfare.gameplay.DummyRuntime;
import io.github.imazere.slimefunwarfare.gameplay.PowerSuitRuntime;
import io.github.imazere.slimefunwarfare.gameplay.RadioRuntime;
import io.github.imazere.slimefunwarfare.gameplay.WarfareStoneDrop;
import io.github.imazere.slimefunwarfare.guide.WarfareGuide;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Materials;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.items.RareEarths;
import io.github.imazere.slimefunwarfare.items.SpaceResources;
import io.github.imazere.slimefunwarfare.listeners.WarfareListeners;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefunwarfare.menu.WarfareMachineMenuHooks;
import io.github.imazere.slimefunwarfare.menu.WarfareMenus;
import io.github.imazere.slimefunwarfare.recipe.WarfareUpstreamRecipes;
import io.github.imazere.slimefunwarfare.world.WarfareGeoResources;
import io.github.imazere.slimefunwarfare.worldgen.WarfareWorldgenWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class WarfareContent {
    /** Port catalog including first-slice PORT_ONLY aliases — not the CLEAN fillable bar ({@link WarfareFillableBar#FILLABLE_COUNT}). */
  /** Bound warfare ids: 79 upstream + 11 modules + 6 grenades + 11 PORT_ONLY aliases = 107. */
    public static final int CATALOG_ITEM_COUNT = 107;

    private WarfareContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Components.register(api.items(), bridge);
        Explosives.register(api.items(), bridge);
        Ammo.register(api.items(), bridge);
        Guns.register(api.items(), bridge);
        Melee.register(api.items(), bridge);
        RareEarths.register(api.items(), bridge);
        SpaceResources.register(api.items(), bridge);
        PowerSuits.register(api.items(), bridge);
        PowerSuitModules.register(api.items(), bridge);
        ChemicalGrenades.register(api.items(), bridge);
        Machines.register(api.items(), bridge);

        Materials.registerPortOnlyRecipes(api.recipes());
        WarfareUpstreamRecipes.register(api.recipes(), api.catalog());
        WarfareGeoResources.register(api.geo());

        WarfareMenus.register(api.menus());
        MachineBehaviors behaviors = MachineBehaviors.register(api);
        WarfareMachineMenuHooks.register(api.menus(), behaviors);

        WarfareGuide.register(api.guide());
        WarfareListeners.register(api.listeners(), api.guide(), api);
        WarfareStoneDrop.register(api.listeners());
        RadioRuntime.register(api.listeners());
        DummyRuntime.register(api.listeners());
        PowerSuitRuntime.register(api.listeners());
        WarfareCombatWiring.register(api);
        WarfareWorldgenWiring.register(api);

        return behaviors;
    }
}