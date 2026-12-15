package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.SupremePowerDefaults;
import io.github.imazere.supreme.machines.SupremeQuarryLogic;
import io.github.imazere.supreme.machines.SupremeQuarryOutputs;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Production-path checks beyond recipe matching (Bound* / cycle-only husks ≠ FULL). */
public final class SupremeStrictGameplay {
    private SupremeStrictGameplay() {}

    public static boolean satisfies(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        if (UpstreamSupreme.isPortOnly(id)) {
            return false;
        }
        if (id.equals(Machines.TITANIUM_CAPACITOR)) {
            return behaviors.capacitor(id.path()).capacity() == SupremePowerDefaults.CAPACITOR_TITANIUM;
        }
        if (id.equals(Machines.ADAMANTIUM_CAPACITOR)) {
            return behaviors.capacitor(id.path()).capacity() == SupremePowerDefaults.CAPACITOR_ADAMANTIUM;
        }
        if (id.equals(Machines.AURUM_CAPACITOR)) {
            return behaviors.capacitor(id.path()).capacity() == SupremePowerDefaults.CAPACITOR_AURUM;
        }
        if (id.equals(Machines.THORNIUM_CAPACITOR)) {
            return behaviors.capacitor(id.path()).capacity() == SupremePowerDefaults.CAPACITOR_THORNIUM;
        }
        if (id.equals(Machines.SUPREME_CAPACITOR)) {
            return behaviors.capacitor(id.path()).capacity() == SupremePowerDefaults.CAPACITOR_SUPREME;
        }
        if (SupremeQuarryOutputs.hasOutputs(id)) {
            SupremeQuarryLogic quarry = behaviors.quarry(id.path());
            return quarry != null && quarry.quarryId().equals(id) && quarry.productionTicks() > 0;
        }
        if (isElementalGenerator(id)) {
            var gen = behaviors.generator(id.path());
            return gen != null && gen.ticks() > 0;
        }
        if (SupremeSurvivalSources.simpleMobTechFromCollection().contains(id)) {
            return SupremeMobCollectionRuntime.collectionWired(api);
        }
        if (UpstreamSupremeFabricators.ELECTRIC_CORE_I.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_II.equals(id)
                || UpstreamSupremeFabricators.ELECTRIC_CORE_III.equals(id)) {
            return behaviors.fabricatorCoreRegistered() && api.machineDefinitions().isRegistered(id);
        }
        if (id.path().startsWith("core_") && isResourceCore(id)) {
            return behaviors.coreForge() != null && behaviors.coreForge().coresRefined() > 0;
        }
        return false;
    }

    private static boolean isResourceCore(SlimefunItemId id) {
        String path = id.path();
        return path.startsWith("core_") && !path.startsWith("core_of_");
    }

    private static boolean isElementalGenerator(SlimefunItemId id) {
        return id.equals(Machines.BASIC_IGNIS_GENERATOR)
                || id.equals(Machines.IGNIS_GENERATOR)
                || id.equals(Machines.BASIC_VENTUS_GENERATOR)
                || id.equals(Machines.VENTUS_GENERATOR)
                || id.equals(Machines.BASIC_AQUA_GENERATOR)
                || id.equals(Machines.AQUA_GENERATOR)
                || id.equals(Machines.BASIC_LUX_GENERATOR)
                || id.equals(Machines.LUX_GENERATOR)
                || id.equals(Machines.BASIC_LUMIUM_GENERATOR)
                || id.equals(Machines.LUMIUM_GENERATOR)
                || id.equals(Machines.THORNIUM_GENERATOR)
                || id.equals(Machines.SUPREME_GENERATOR);
    }
}