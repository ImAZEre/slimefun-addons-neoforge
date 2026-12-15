package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.infinityexpansion.mechanics.IeMechanicsCatalog;
import io.github.imazere.infinityexpansion.recipe.InfinityForgeRecipes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.AutoEnchanterLogic;
import io.github.imazere.slimefun.api.catalog.gameplay.EnhancedFurnaceLogic;
import io.github.imazere.slimefun.api.catalog.gameplay.WorldActionHooks;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;

/** Wires post-#169 residual PARTIAL ids (extensions, forge, strainers, specialty machines). */
public final class IeResidualBehaviors {
    private IeResidualBehaviors() {}

    public static void register(SlimefunApi api, MachineBehaviors pack) {
        registerExtensions(api, pack);
        registerForgeAndStrainers(api, pack);
        registerSpecialtyMachines(api, pack);
        markOscillatorsAndStrainerItems();
    }

    private static void registerExtensions(SlimefunApi api, MachineBehaviors pack) {
        long cap = 12_000L;
        registerConsumer(
                api,
                pack,
                SlimefunExtension.ADVANCED_CHARGER,
                cap,
                ctx ->
                        new IeChargerLogic(
                                requireEnergy(ctx), 120L, 90f, () -> api.menus().get(ctx.location())));
        registerConsumer(
                api,
                pack,
                SlimefunExtension.INFINITY_CHARGER,
                cap * 4,
                ctx ->
                        new IeChargerLogic(
                                requireEnergy(ctx), 240L, 240f, () -> api.menus().get(ctx.location())));

        registerConsumer(
                api,
                pack,
                SlimefunExtension.ADVANCED_SMELTERY,
                cap,
                ctx ->
                        new EnhancedFurnaceLogic(
                                "ie_advanced_smeltery",
                                8,
                                4,
                                2,
                                api.recipes(),
                                () -> api.menus().get(ctx.location())));
        registerConsumer(
                api,
                pack,
                SlimefunExtension.ADVANCED_ENCHANTER,
                cap,
                ctx ->
                        new AutoEnchanterLogic(
                                "ie_advanced_enchanter",
                                requireEnergy(ctx),
                                80L,
                                8,
                                () -> api.menus().get(ctx.location()),
                                WorldActionHooks.enchantTransfer()));
        registerConsumer(
                api,
                pack,
                SlimefunExtension.INFINITY_ENCHANTER,
                cap * 2,
                ctx ->
                        new AutoEnchanterLogic(
                                "ie_infinity_enchanter",
                                requireEnergy(ctx),
                                160L,
                                4,
                                () -> api.menus().get(ctx.location()),
                                WorldActionHooks.enchantTransfer()));
        registerConsumer(
                api,
                pack,
                SlimefunExtension.ADVANCED_DISENCHANTER,
                cap,
                ctx ->
                        new AutoEnchanterLogic(
                                "ie_advanced_disenchanter",
                                requireEnergy(ctx),
                                80L,
                                8,
                                () -> api.menus().get(ctx.location()),
                                AutoEnchanterLogic::logicalTransfer));
        registerConsumer(
                api,
                pack,
                SlimefunExtension.INFINITY_DISENCHANTER,
                cap * 2,
                ctx ->
                        new AutoEnchanterLogic(
                                "ie_infinity_disenchanter",
                                requireEnergy(ctx),
                                160L,
                                4,
                                () -> api.menus().get(ctx.location()),
                                AutoEnchanterLogic::logicalTransfer));

        registerGenerator(api, pack, SlimefunExtension.ADVANCED_NETHER_STAR_REACTOR, 80_000L, 8_000L);
        registerProducer(
                api,
                pack,
                SlimefunExtension.ADVANCED_GEO_MINER,
                cap,
                new MenuProducerLogic.Spec(
                        36L,
                        24,
                        Optional.empty(),
                        MenuProducerLogic.slime(Materials.ENDER_ESSENCE, 2)));

        registerConsumer(
                api,
                pack,
                MobData.DATA_INFUSER,
                cap,
                ctx -> new DataInfuserLogic(requireEnergy(ctx), () -> api.menus().get(ctx.location())));

        registerConsumer(
                api,
                pack,
                Storage.STORAGE_FORGE,
                cap,
                ctx ->
                        new MenuProducerLogic(
                                requireEnergy(ctx),
                                new MenuProducerLogic.Spec(
                                        40L,
                                        20,
                                        Optional.of(MenuProducerLogic.slime(Materials.MACHINE_PLATE, 8)),
                                        MenuProducerLogic.slime(Storage.BASIC_STORAGE, 1)),
                                () -> api.menus().get(ctx.location())));

        registerConsumer(
                api,
                pack,
                Blocks.ADVANCED_ANVIL,
                cap,
                ctx ->
                        new MenuProducerLogic(
                                requireEnergy(ctx),
                                new MenuProducerLogic.Spec(
                                        32L,
                                        16,
                                        Optional.of(MenuProducerLogic.slime(Materials.MACHINE_PLATE, 2)),
                                        MenuProducerLogic.slime(Materials.ADAMANTITE, 1)),
                                () -> api.menus().get(ctx.location())));
    }

    private static void registerForgeAndStrainers(SlimefunApi api, MachineBehaviors pack) {
        long cap = 20_000L;
        EnergyNode forgeEnergy = EnergyNode.create(EnergyNodeType.CONSUMER, cap);
        api.energy().addNode(forgeEnergy);
        InfinityForgeLogic forgeDemo =
                new InfinityForgeLogic(
                        forgeEnergy, InfinityForgeRecipes.matcher(), () -> Optional.empty());
        api.ticker().register(forgeDemo);
        pack.trackBehavior(forgeDemo);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Blocks.INFINITY_FORGE)
                                .energy(EnergyNodeType.CONSUMER, cap)
                                .logic(
                                        ctx ->
                                                new InfinityForgeLogic(
                                                        requireEnergy(ctx),
                                                        InfinityForgeRecipes.matcher(),
                                                        () -> api.menus().get(ctx.location())))
                                .build());
        IeMechanicsCatalog.markFull(Blocks.INFINITY_FORGE);

        registerConsumer(
                api,
                pack,
                Blocks.STRAINER_BASE,
                8_000L,
                ctx ->
                        new StrainerBaseLogic(
                                requireEnergy(ctx),
                                ctx.requireEnvironment(),
                                ctx.location(),
                                () -> api.menus().get(ctx.location())));
        IeMechanicsCatalog.markFull(Blocks.STRAINER_BASE);
    }

    private static void registerSpecialtyMachines(SlimefunApi api, MachineBehaviors pack) {
        long cap = 15_000L;
        registerConsumer(
                api,
                pack,
                Machines.INFINITY_CONSTRUCTOR,
                cap * 2,
                ctx ->
                        new MenuProducerLogic(
                                requireEnergy(ctx),
                                new MenuProducerLogic.Spec(
                                        200L,
                                        32,
                                        Optional.of(
                                                MenuProducerLogic.slime(Materials.INFINITY_SINGULARITY, 1)),
                                        MenuProducerLogic.slime(Materials.INFINITY_INGOT, 4)),
                                () -> api.menus().get(ctx.location())));
        registerConsumer(
                api,
                pack,
                Machines.GEAR_TRANSFORMER,
                cap,
                ctx ->
                        new MenuProducerLogic(
                                requireEnergy(ctx),
                                new MenuProducerLogic.Spec(
                                        48L,
                                        24,
                                        Optional.of(MenuProducerLogic.slime(Gear.INFINITY_BLADE, 1)),
                                        MenuProducerLogic.slime(Gear.INFINITY_MATRIX, 1)),
                                () -> api.menus().get(ctx.location())));
        registerConsumer(
                api,
                pack,
                Machines.POWERED_BEDROCK,
                cap,
                ctx ->
                        new PoweredBedrockLogic(
                                requireEnergy(ctx),
                                ctx.requireEnvironment(),
                                ctx.location(),
                                () -> api.menus().get(ctx.location())));

        MenuProducerLogic.Spec treeBasic =
                new MenuProducerLogic.Spec(
                        12L,
                        30,
                        Optional.of(MenuProducerLogic.vanilla("minecraft:oak_sapling", 1)),
                        MenuProducerLogic.vanilla("minecraft:oak_log", 8));
        registerProducer(api, pack, Machines.BASIC_TREE_GROWER, 6_000L, treeBasic);
        MenuProducerLogic.Spec treeAdv =
                new MenuProducerLogic.Spec(
                        12L,
                        20,
                        Optional.of(MenuProducerLogic.vanilla("minecraft:oak_sapling", 1)),
                        MenuProducerLogic.vanilla("minecraft:oak_log", 16));
        registerProducer(api, pack, Machines.ADVANCED_TREE_GROWER, 10_000L, treeAdv);
        MenuProducerLogic.Spec treeInf =
                new MenuProducerLogic.Spec(
                        24L,
                        10,
                        Optional.empty(),
                        MenuProducerLogic.vanilla("minecraft:oak_log", 64));
        registerProducer(api, pack, Machines.INFINITY_TREE_GROWER, 16_000L, treeInf);

        IeMechanicsCatalog.markFull(
                Machines.INFINITY_CONSTRUCTOR,
                Machines.GEAR_TRANSFORMER,
                Machines.POWERED_BEDROCK,
                Machines.BASIC_TREE_GROWER,
                Machines.ADVANCED_TREE_GROWER,
                Machines.INFINITY_TREE_GROWER);
    }

    private static void markOscillatorsAndStrainerItems() {
        IeMechanicsCatalog.markFull(
                Quarries.DIAMOND_OSCILLATOR,
                Quarries.EMERALD_OSCILLATOR,
                Quarries.REDSTONE_OSCILLATOR,
                Quarries.LAPIS_OSCILLATOR,
                Quarries.QUARTZ_OSCILLATOR,
                Materials.BASIC_STRAINER,
                Materials.ADVANCED_STRAINER,
                Materials.REINFORCED_STRAINER);
    }

    private static void registerConsumer(
            SlimefunApi api,
            MachineBehaviors pack,
            SlimefunItemId id,
            long capacity,
            MachineDefinition.LogicFactory factory) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        api.energy().addNode(node);
        TickingMachine demo = factory.create(demoCtx(api, node));
        api.ticker().register(demo);
        pack.trackBehavior(demo);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(factory)
                                .build());
        IeMechanicsCatalog.markFull(id);
    }

    private static void registerProducer(
            SlimefunApi api,
            MachineBehaviors pack,
            SlimefunItemId id,
            long capacity,
            MenuProducerLogic.Spec spec) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, capacity);
        MenuProducerLogic demo = new MenuProducerLogic(node, spec, Optional::empty);
        api.ticker().register(demo);
        pack.trackBehavior(demo);
        api.energy().addNode(node);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.CONSUMER, capacity)
                                .logic(
                                        ctx ->
                                                new MenuProducerLogic(
                                                        requireEnergy(ctx),
                                                        spec,
                                                        () -> api.menus().get(ctx.location())))
                                .build());
        IeMechanicsCatalog.markFull(id);
    }

    private static void registerGenerator(
            SlimefunApi api, MachineBehaviors pack, SlimefunItemId id, long capacity, long rate) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, capacity);
        api.energy().addNode(node);
        EnergyGeneratorLogic logic = new EnergyGeneratorLogic(node, rate);
        api.ticker().register(logic);
        pack.trackBehavior(logic);
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(id)
                                .energy(EnergyNodeType.GENERATOR, capacity)
                                .logic(ctx -> new EnergyGeneratorLogic(requireEnergy(ctx), rate))
                                .build());
        IeMechanicsCatalog.markFull(id);
    }

    private static PlacedMachineContext demoCtx(SlimefunApi api, EnergyNode node) {
        return new PlacedMachineContext(
                SlimefunExtension.ADVANCED_CHARGER,
                MachineLocation.of("infinityexpansion", 0, 64, 0),
                node,
                new StaticWorldEnvironmentView("minecraft:overworld"));
    }

    private static EnergyNode requireEnergy(PlacedMachineContext ctx) {
        return ctx.energy()
                .orElseThrow(() -> new IllegalStateException("Machine placement missing energy node"));
    }
}