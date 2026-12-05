package io.github.imazere.dynatech.guide;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for DynaTech. */
public final class DynaGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_GENERATORS = id("guide_generators");
    public static final SlimefunItemId GROUP_GROWTH = id("guide_growth");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_TOOLS = id("guide_tools");

    public static final SlimefunItemId RESEARCH_HYDRO = id("research_hydro");
    public static final SlimefunItemId RESEARCH_GROWTH = id("research_growth");
    public static final SlimefunItemId RESEARCH_TESSERACT = id("research_tesseract");

    private DynaGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("DynaTech")
                                .tier(0)
                                .item(Materials.WOOD_MACHINE_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.WOOD_MACHINE_CORE,
                                        Materials.ANCIENT_MACHINE_CORE,
                                        Materials.STAR_DUST)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GENERATORS)
                                .displayName("Generators")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.WATER_MILL,
                                        Machines.WIND_MILL,
                                        Machines.HYDRO_TURBINE,
                                        Machines.CULINARY_GENERATOR,
                                        Machines.STARDUST_REACTOR,
                                        Machines.CHIPPING_GENERATOR)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GROWTH)
                                .displayName("Growth Chambers")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.GROWTH_CHAMBER,
                                        Machines.GROWTH_CHAMBER_MK2,
                                        Machines.GROWTH_CHAMBER_OCEAN,
                                        Machines.GROWTH_CHAMBER_MK2_END)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.MATERIAL_HIVE,
                                        Machines.ORECHID,
                                        Machines.AUTO_KITCHEN,
                                        Machines.WIRELESS_CHARGER,
                                        Machines.TESSERACT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_TOOLS)
                                .displayName("Tools")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Tools.ANGEL_GEM,
                                        Tools.PICNIC_BASKET,
                                        Tools.TESSERACT_BINDER,
                                        Tools.ELECTRICAL_STIMULATOR,
                                        Tools.INVENTORY_FILTER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_HYDRO)
                                .displayName("Hydro Power")
                                .cost(15)
                                .unlock(Machines.WATER_MILL, Machines.HYDRO_TURBINE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GROWTH)
                                .displayName("Accelerated Growth")
                                .cost(25)
                                .unlock(Machines.GROWTH_CHAMBER, Machines.GROWTH_CHAMBER_MK2)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_TESSERACT)
                                .displayName("Tesseract Networking")
                                .cost(40)
                                .unlock(Machines.TESSERACT, Tools.TESSERACT_BINDER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }
}
