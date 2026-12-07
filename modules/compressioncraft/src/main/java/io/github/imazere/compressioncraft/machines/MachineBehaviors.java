package io.github.imazere.compressioncraft.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.compressioncraft.items.UpstreamCompressionCraft;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;

/**
 * Wires CompressionCraft machine logics into the core ticker + energy network,
 * and registers {@link MachineDefinition}s so place→BE can spawn per-world instances.
 */
public final class MachineBehaviors {
    private final List<Object> behaviors = new ArrayList<>();
    private final Map<String, ItemCompressorLogic> compressors = new LinkedHashMap<>();
    private final Map<String, ItemDecompressorLogic> decompressors = new LinkedHashMap<>();
    private final Map<String, GeneratorLogic> generators = new LinkedHashMap<>();
    private CompactorLogic compactor;
    private MachineLocation compactorLocation;
    private final Map<String, MachineLocation> prototypeLocations = new LinkedHashMap<>();
    private int nextPrototypeX;

    public ItemCompressorLogic compressor(String name) {
        return compressors.get(name);
    }

    public ItemDecompressorLogic decompressor(String name) {
        return decompressors.get(name);
    }

    public MachineLocation prototypeLocation(String key) {
        if ("compactor".equals(key)) {
            return compactorLocation;
        }
        return prototypeLocations.get(key);
    }

    public GeneratorLogic generator(String name) {
        return generators.get(name);
    }

    public CompactorLogic compactor() {
        return compactor;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public int compressorCount() {
        return compressors.size();
    }

    public int decompressorCount() {
        return decompressors.size();
    }

    public int generatorCount() {
        return generators.size();
    }

    /** Legacy alias used by older tests — compressors + decompressors. */
    public int consumerCount() {
        return compressors.size() + decompressors.size();
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();
        // Port-only demo: dense-matter CompactorLogic + real 8× compress/decompress.
        pack.addCompactor(api, Machines.COMPACTOR, "compactor", 8000L, 48L, 15);
        pack.addDecompressor(api, Machines.DECOMPRESSOR, "decompressor", 10000L, 64L, 20);
        pack.addCompressor(api, Machines.AUTO_COMPRESSOR, "auto_compressor", 12000L, 80L, 25);

        // Upstream JC_COMPRESSOR/DECOMPRESSOR_1..6 — exact lore buffers + energy consumption.
        long[] caps = {250L, 500L, 750L, 1000L, 1250L, 1500L};
        long[] rates = {25L, 50L, 75L, 100L, 125L, 150L};
        int[] cycleTicks = {8, 16, 24, 32, 40, 48};
        int tier = 0;
        for (SlimefunItemId id : UpstreamCompressionCraft.machineIds()) {
            int idx = tier % 6;
            String path = id.path();
            if (path.startsWith("jc_decompressor_")) {
                pack.addDecompressor(api, id, path, caps[idx], rates[idx], cycleTicks[idx]);
            } else {
                pack.addCompressor(api, id, path, caps[idx], rates[idx], cycleTicks[idx]);
            }
            tier++;
        }

        return pack;
    }

    private void addCompactor(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        CompactorLogic logic =
                new CompactorLogic(node, perTick, ticksPerCycle, () -> api.menus().get(demo));
        api.ticker().register(logic);
        compactor = logic;
        compactorLocation = demo;
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new CompactorLogic(
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addCompressor(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        ItemCompressorLogic logic =
                new ItemCompressorLogic(
                        key, node, perTick, ticksPerCycle, () -> api.menus().get(demo));
        api.ticker().register(logic);
        compressors.put(key, logic);
        prototypeLocations.put(key, demo);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new ItemCompressorLogic(
                                                        key,
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private void addDecompressor(
            SlimefunApi api,
            SlimefunItemId id,
            String key,
            long capacity,
            long perTick,
            int ticksPerCycle) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        MachineLocation demo = nextPrototype();
        ItemDecompressorLogic logic =
                new ItemDecompressorLogic(
                        key, node, perTick, ticksPerCycle, () -> api.menus().get(demo));
        api.ticker().register(logic);
        decompressors.put(key, logic);
        prototypeLocations.put(key, demo);
        behaviors.add(logic);

        final long ept = perTick;
        final int tpc = ticksPerCycle;
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new ItemDecompressorLogic(
                                                        key,
                                                        requireEnergy(ctx),
                                                        ept,
                                                        tpc,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
    }

    private MachineLocation nextPrototype() {
        MachineLocation loc = MachineLocation.of("compressioncraft", nextPrototypeX, 64, 0);
        nextPrototypeX += 2;
        return loc;
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}
