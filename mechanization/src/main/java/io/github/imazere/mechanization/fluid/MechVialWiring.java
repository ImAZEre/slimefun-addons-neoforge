package io.github.imazere.mechanization.fluid;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.fluid.PortableFluidContents;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Logical Fluid.ITEM caps for Mechanization molten / utility vials.
 *
 * <p>Each filled vial is a typed {@link PortableFluidContents} with a datapack-scaled capacity.
 * Empty {@link Materials#VIAL} is the reusable shell. Bridge code maps these onto {@code
 * Capabilities.Fluid.ITEM} the same way core {@code PortableFluidGameEvents} does for portable
 * tanks.
 */
public final class MechVialWiring {
    /** Datapack vial quantum — one "bucket unit" of molten fluid (1000 mB). */
    public static final long VIAL_CAPACITY_MB = 1_000L;

    private final Map<SlimefunItemId, PortableFluidContents> vials = new LinkedHashMap<>();

    private MechVialWiring() {}

    public static MechVialWiring create() {
        MechVialWiring wiring = new MechVialWiring();
        wiring.register(Materials.VIAL_OF_WATER, "minecraft:water");
        wiring.register(Materials.VIAL_OF_LAVA, "minecraft:lava");
        wiring.register(Materials.VIAL_OF_STEAM, "mechanization:steam");
        wiring.register(Materials.VIAL_OF_MOLTEN_IRON, "mechanization:molten_iron");
        wiring.register(Materials.VIAL_OF_MOLTEN_GOLD, "mechanization:molten_gold");
        wiring.register(Materials.VIAL_OF_MOLTEN_COPPER, "mechanization:molten_copper");
        wiring.register(Materials.VIAL_OF_MOLTEN_TIN, "mechanization:molten_tin");
        wiring.register(Materials.VIAL_OF_MOLTEN_TITANIUM, "mechanization:molten_titanium");
        wiring.register(Materials.VIAL_OF_MOLTEN_STEEL, "mechanization:molten_steel");
        wiring.register(Materials.VIAL_OF_MOLTEN_URANIUM, "mechanization:molten_uranium");
        wiring.register(Materials.VIAL_OF_MOLTEN_PLUTONIUM, "mechanization:molten_plutonium");
        wiring.register(Materials.VIAL_OF_MOLTEN_COAL, "mechanization:molten_coal");
        wiring.register(Materials.VIAL_OF_MOLTEN_DIAMOND, "mechanization:molten_diamond");
        wiring.register(Materials.VIAL_OF_MOLTEN_EMERALD, "mechanization:molten_emerald");
        wiring.register(Materials.VIAL_OF_MOLTEN_NETHERITE, "mechanization:molten_netherite");
        wiring.register(Materials.VIAL_OF_MOLTEN_REDSTONE, "mechanization:molten_redstone");
        wiring.register(Materials.VIAL_OF_MOLTEN_LAPIS_LAZULI, "mechanization:molten_lapis");
        wiring.register(Materials.VIAL_OF_MOLTEN_QUARTZ, "mechanization:molten_quartz");
        wiring.register(Materials.VIAL_OF_MOLTEN_AMETHYST, "mechanization:molten_amethyst");
        wiring.register(Materials.VIAL_OF_MOLTEN_GLOWSTONE, "mechanization:molten_glowstone");
        wiring.register(Materials.VIAL_OF_MOLTEN_CONDUCTIVE_ALLOY, "mechanization:molten_conductive_alloy");
        wiring.register(Materials.VIAL_OF_MOLTEN_STRUCTURAL_ALLOY, "mechanization:molten_structural_alloy");
        wiring.register(
                Materials.VIAL_OF_MOLTEN_REINFORCED_STRUCTURAL_ALLOY,
                "mechanization:molten_reinforced_structural_alloy");
        wiring.register(
                Materials.VIAL_OF_MOLTEN_SUPER_CONDUCTIVE_ALLOY,
                "mechanization:molten_super_conductive_alloy");
        wiring.register(Materials.VIAL_OF_MOLTEN_TITANIUM_STEEL, "mechanization:molten_titanium_steel");
        wiring.register(Materials.VIAL_OF_MOLTEN_NETHER_ALLOY, "mechanization:molten_nether_alloy");
        wiring.register(Materials.VIAL_OF_MOLTEN_ENDER_ALLOY, "mechanization:molten_ender_alloy");
        wiring.register(
                Materials.VIAL_OF_MOLTEN_CRYSTAL_COMPOSITE, "mechanization:molten_crystal_composite");
        return wiring;
    }

    private void register(SlimefunItemId vialId, String fluidId) {
        PortableFluidContents contents = PortableFluidContents.create(VIAL_CAPACITY_MB, fluidId);
        contents.insert(FluidStack.of(fluidId, VIAL_CAPACITY_MB));
        vials.put(vialId, contents);
    }

    public int vialCount() {
        return vials.size();
    }

    public Map<SlimefunItemId, PortableFluidContents> vials() {
        return Collections.unmodifiableMap(vials);
    }

    public Optional<PortableFluidContents> get(SlimefunItemId vialId) {
        return Optional.ofNullable(vials.get(Objects.requireNonNull(vialId, "vialId")));
    }

    /** Empty shell capacity for {@link Materials#VIAL}. */
    public static PortableFluidContents emptyVial() {
        return PortableFluidContents.create(VIAL_CAPACITY_MB);
    }

    /** Drains a filled vial into a world tank (Fluid.ITEM → Fluid.BLOCK). */
    public long drainInto(SlimefunItemId vialId, FluidTank tank, long amountMb) {
        PortableFluidContents vial =
                get(vialId).orElseThrow(() -> new IllegalArgumentException("Unknown vial: " + vialId));
        return vial.drainInto(tank, amountMb);
    }

    /** Fills an empty shell from a world tank into a typed vial buffer. */
    public long fillFrom(PortableFluidContents empty, FluidTank tank, long amountMb) {
        Objects.requireNonNull(empty, "empty");
        return empty.fillFrom(tank, amountMb);
    }
}
