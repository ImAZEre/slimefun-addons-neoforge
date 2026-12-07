package io.github.imazere.coloredenderchests.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.coloredenderchests.persistence.ColoredEnderNamedStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Wires ColoredEnderChests machine logics into the core ticker + MachineDefinitions so place→BE
 * spawns shared color-channel chests (not fake electric consumers).
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ColoredEnderChestLogic> chests = new LinkedHashMap<>();
    private final ColoredEnderNamedStorageWiring wiring;

    private MachineBehaviors(ColoredEnderNamedStorageWiring wiring) {
        this.wiring = Objects.requireNonNull(wiring, "wiring");
    }

    public ColoredEnderChestLogic chest(String name) {
        return chests.get(name);
    }

    public ColoredEnderNamedStorageWiring wiring() {
        return wiring;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int chestLogicCount() {
        return chests.size();
    }

    public int definitionCount(SlimefunApi api) {
        return api.machineDefinitions().size();
    }

    public static MachineBehaviors register(SlimefunApi api, ColoredEnderNamedStorageWiring wiring) {
        MachineBehaviors pack = new MachineBehaviors(wiring);

        // PORT_ONLY first-slice color chests → shared channel (no FE).
        pack.addDemoChest(api, Machines.WHITE_ENDER_CHEST, "white_ender_chest");
        pack.addDemoChest(api, Machines.RED_ENDER_CHEST, "red_ender_chest");
        pack.addDemoChest(api, Machines.BLUE_ENDER_CHEST, "blue_ender_chest");
        pack.addDemoChest(api, Machines.GREEN_ENDER_CHEST, "green_ender_chest");
        pack.addIdle(api, Machines.ENDER_CHEST_LINKER);

        // Upstream 16³ SMALL + BIG — MachineDefinition per id; sample prototypes for unit tests.
        for (int c1 = 0; c1 < UpstreamColoredChests.COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < UpstreamColoredChests.COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < UpstreamColoredChests.COLOR_COUNT; c3++) {
                    pack.addUpstreamChest(api, UpstreamColoredChests.small(c1, c2, c3));
                    pack.addUpstreamChest(api, UpstreamColoredChests.big(c1, c2, c3));
                }
            }
        }

        // Prototype tickers for representative channels (tests exercise shared sync without place).
        pack.addPrototype(api, UpstreamColoredChests.SMALL_0_0_0, 0, 64, 0);
        pack.addPrototype(api, UpstreamColoredChests.BIG_15_15_15, 1, 64, 0);
        pack.addPrototype(api, UpstreamColoredChests.small(7, 3, 12), 2, 64, 0);

        return pack;
    }

    private void addDemoChest(SlimefunApi api, SlimefunItemId id, String key) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .logic(
                                        ctx ->
                                                new ColoredEnderChestLogic(
                                                        id, wiring, () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addUpstreamChest(SlimefunApi api, SlimefunItemId id) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .logic(
                                        ctx ->
                                                new ColoredEnderChestLogic(
                                                        id, wiring, () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addIdle(SlimefunApi api, SlimefunItemId id) {
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .logic(ctx -> new IdleMarkerLogic(id.path()))
                                .build());
    }

    private void addPrototype(SlimefunApi api, SlimefunItemId id, int x, int y, int z) {
        MachineLocation loc = MachineLocation.of(ColoredEnderChestsModDim.DIM, x, y, z);
        ColoredEnderChestLogic logic =
                new ColoredEnderChestLogic(id, wiring, () -> api.menus().get(loc));
        // Ensure a live menu exists for the prototype location.
        if (api.menus().hasPreset(id)) {
            api.menus().create(loc, id);
        }
        api.ticker().register(logic);
        chests.put(id.path(), logic);
        behaviors.add(logic);
    }

    /** Avoid hard dependency on Minecraft dims in logical tests. */
    private static final class ColoredEnderChestsModDim {
        static final String DIM = "coloredenderchests";

        private ColoredEnderChestsModDim() {}
    }
}
