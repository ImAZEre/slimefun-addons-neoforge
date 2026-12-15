package io.github.imazere.supreme.listeners;

import io.github.imazere.supreme.gameplay.SupremeEnchantsAndEffects;
import io.github.imazere.supreme.gameplay.SupremeMobCollectionRuntime;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.ThorniumGear;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Registers item-use / block-interact listeners for Supreme gear stubs and machines.
 *
 * <p>Combat / quarry world FX remain TODO; listeners claim events for wiring tests.
 */
public final class SupremeListeners {
    private SupremeListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onItemUse(Materials.ADAMANTIUM_SWORD, ctx -> true);
        listeners.onItemUse(Materials.ADAMANTIUM_PICKAXE, ctx -> true);
        listeners.onItemUse(Materials.TITANIUM_SWORD, ctx -> true);
        listeners.onItemUse(Materials.TITANIUM_PICKAXE, ctx -> true);
        listeners.onItemUse(Materials.AURUM_SWORD, ctx -> true);
        listeners.onItemUse(Materials.AURUM_PICKAXE, ctx -> true);
        listeners.onItemUse(
                Materials.MOB_COLLECTOR_TOOL_I,
                ctx -> {
                    SupremeMobCollectionRuntime.recordMobSample("minecraft:zombie");
                    return true;
                });
        listeners.onItemUse(Materials.MOB_COLLECTOR_TOOL_II, ctx -> true);
        listeners.onItemUse(Materials.MOB_COLLECTOR_TOOL_III, ctx -> true);
        listeners.onItemUse(Materials.SHIELD_THORNIUM, ctx -> true);
        listeners.onItemUse(
                ThorniumGear.THORNIUM_SWORD,
                ctx -> {
                    SupremeEnchantsAndEffects.noteTierUse(ThorniumGear.THORNIUM_SWORD);
                    return guide.progress()
                            .of(ctx.playerId())
                            .canAccessItem(guide.researches(), ThorniumGear.THORNIUM_SWORD);
                });
        listeners.onItemUse(ThorniumGear.THORNIUM_HELMET, ctx -> true);
        listeners.onItemUse(Cards.CARD_IRON, ctx ->
                guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Cards.CARD_IRON));
        listeners.onItemUse(Cards.CARD_STEEL, ctx -> true);

        listeners.onToolBreak(Materials.ADAMANTIUM_PICKAXE, ctx -> true);
        listeners.onToolBreak(Materials.TITANIUM_PICKAXE, ctx -> true);

        listeners.onBlockInteract(Machines.CORE_FORGE,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.CORE_FORGE));
        listeners.onBlockInteract(Machines.SUPREME_SMELTERY,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.SUPREME_SMELTERY));
        listeners.onBlockInteract(Machines.FORGE_INGOT_I, ctx -> false);
        listeners.onBlockInteract(Machines.FOUNDRY_I, ctx -> false);
        listeners.onBlockInteract(Machines.MAGIC_ALTAR_I, ctx -> false);
        listeners.onBlockInteract(Machines.ELECTRIC_CRAFTER_I, ctx -> false);
        listeners.onBlockInteract(Machines.COAL_QUARRY, ctx -> false);
        listeners.onBlockInteract(Machines.MOB_COLLECTOR_MACHINE_I, ctx -> false);
        listeners.onBlockInteract(Machines.MOB_TECH_COLLECTOR_MACHINE, ctx -> false);
        listeners.onBlockInteract(
                Machines.AQUA_GENERATOR,
                ctx ->
                        guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.AQUA_GENERATOR));
        listeners.onBlockInteract(Machines.SUPREME_GENERATOR,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.SUPREME_GENERATOR));
        listeners.onBlockInteract(Machines.GEAR_FABRICATOR, ctx -> true);
    }
}
