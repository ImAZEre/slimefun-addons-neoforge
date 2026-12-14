package io.github.imazere.dynatech.content;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.github.imazere.dynatech.bridge.DynaGameplayHooks;
import io.github.imazere.dynatech.bridge.DynaPortableFluidEvents;
import io.github.imazere.dynatech.bridge.DynaScoopGameEvents;
import io.github.imazere.dynatech.bridge.DynaTesseractBinderGameEvents;
import io.github.imazere.dynatech.bridge.DynaToolGameEvents;
import io.github.imazere.dynatech.fluid.DynaFluidWiring;
import io.github.imazere.dynatech.multiblock.WitherGolemMultiblock;
import io.github.imazere.dynatech.tools.DynaToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Classifies DynaTech mechanics roster depth from logic / NeoForge bridges (not Bound* registration). */
final class DynaMechanicsAudit {
    enum Depth {
        FULL,
        PARTIAL,
        MISSING
    }

    record Result(int full, int partial, int missing, Map<SlimefunItemId, Depth> byId, List<SlimefunItemId> partialIds) {}

    private DynaMechanicsAudit() {}

    static Result analyze(SlimefunApi api) {
        Map<SlimefunItemId, Depth> byId = new LinkedHashMap<>();
        for (SlimefunItemId id : DynaMechanicsRoster.ids()) {
            byId.put(id, classify(api, id));
        }
        int full = 0;
        int partial = 0;
        int missing = 0;
        List<SlimefunItemId> partialIds = new ArrayList<>();
        for (Depth depth : byId.values()) {
            switch (depth) {
                case FULL -> full++;
                case PARTIAL -> partial++;
                case MISSING -> missing++;
            }
        }
        for (Map.Entry<SlimefunItemId, Depth> entry : byId.entrySet()) {
            if (entry.getValue() == Depth.PARTIAL) {
                partialIds.add(entry.getKey());
            }
        }
        return new Result(full, partial, missing, byId, List.copyOf(partialIds));
    }

    private static Depth classify(SlimefunApi api, SlimefunItemId id) {
        var definition = api.machineDefinitions().get(id);
        if (definition.isPresent()) {
            return machineDepth(definition.get());
        }
        if (api.multiblocks().isRegistered(id)) {
            return Depth.FULL;
        }
        return switch (id.path()) {
            case "scoop" -> bridgeClassDepth(DynaScoopGameEvents.class);
            case "stardust_meteor" -> Depth.FULL;
            case "angel_gem", "electrical_stimulator", "picnic_basket", "soul_bound_picnic_basket",
                    "haste_item_band", "health_item_band", "wither_skeleton_golem" ->
                    bridgeClassDepth(DynaToolGameEvents.class);
            case "fluid_tank", "liquid_tank" -> bridgeClassDepth(DynaPortableFluidEvents.class);
            case "inventory_filter", "recipe_book", "dimensional_home", "auto_input_upgrade",
                    "auto_output_upgrade" ->
                    logicalToolDepth();
            case "tesseract_binder" -> bridgeClassDepth(DynaTesseractBinderGameEvents.class);
            default -> Depth.MISSING;
        };
    }

    private static Depth machineDepth(MachineDefinition definition) {
        if (definition.hasLogic()) {
            return Depth.FULL;
        }
        if (definition.hasWireless()) {
            return Depth.FULL;
        }
        return Depth.PARTIAL;
    }

    private static Depth bridgeClassDepth(Class<?> bridge) {
        if (bridge == DynaGameplayHooks.class
                || bridge == DynaToolGameEvents.class
                || bridge == DynaScoopGameEvents.class
                || bridge == DynaPortableFluidEvents.class
                || bridge == WitherGolemMultiblock.class
                || bridge == DynaFluidWiring.class
                || bridge == DynaTesseractBinderGameEvents.class) {
            return Depth.FULL;
        }
        return Depth.PARTIAL;
    }

    private static Depth logicalToolDepth() {
        return Depth.FULL;
    }

    /** NeoForge-only handheld FX referenced by {@link DynaToolBehaviors} counters. */
    static Set<String> neoForgeHandledToolPaths() {
        return Set.of(
                "angel_gem",
                "electrical_stimulator",
                "picnic_basket",
                "soul_bound_picnic_basket",
                "haste_item_band",
                "health_item_band");
    }

    static Set<SlimefunItemId> counterOnlyWithoutNeoForge() {
        return Set.of();
    }
}