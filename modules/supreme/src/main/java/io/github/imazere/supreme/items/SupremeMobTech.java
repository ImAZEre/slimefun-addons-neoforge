package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Generated mobtech roster (165) mirroring upstream Bee/Golem/Zombie tech tiers. */
public final class SupremeMobTech {
    public static final int ITEM_COUNT = 165;

    public static final SlimefunItemId MT_SimpleBee0 = id("simple_bee_0");
    public static final SlimefunItemId MT_BerserkBeeI = id("berserk_bee_i");
    public static final SlimefunItemId MT_BerserkBeeIi = id("berserk_bee_ii");
    public static final SlimefunItemId MT_BerserkBeeIii = id("berserk_bee_iii");
    public static final SlimefunItemId MT_BerserkBeeIv = id("berserk_bee_iv");
    public static final SlimefunItemId MT_BerserkBeeV = id("berserk_bee_v");
    public static final SlimefunItemId MT_BerserkBeeVi = id("berserk_bee_vi");
    public static final SlimefunItemId MT_BerserkBeeVii = id("berserk_bee_vii");
    public static final SlimefunItemId MT_BerserkBeeViii = id("berserk_bee_viii");
    public static final SlimefunItemId MT_BerserkBeeIx = id("berserk_bee_ix");
    public static final SlimefunItemId MT_AccelerationBeeI = id("acceleration_bee_i");
    public static final SlimefunItemId MT_AccelerationBeeIi = id("acceleration_bee_ii");
    public static final SlimefunItemId MT_AccelerationBeeIii = id("acceleration_bee_iii");
    public static final SlimefunItemId MT_AccelerationBeeIv = id("acceleration_bee_iv");
    public static final SlimefunItemId MT_AccelerationBeeV = id("acceleration_bee_v");
    public static final SlimefunItemId MT_AccelerationBeeVi = id("acceleration_bee_vi");
    public static final SlimefunItemId MT_AccelerationBeeVii = id("acceleration_bee_vii");
    public static final SlimefunItemId MT_AccelerationBeeViii = id("acceleration_bee_viii");
    public static final SlimefunItemId MT_AccelerationBeeIx = id("acceleration_bee_ix");
    public static final SlimefunItemId MT_IntelligenceBeeI = id("intelligence_bee_i");
    public static final SlimefunItemId MT_IntelligenceBeeIi = id("intelligence_bee_ii");
    public static final SlimefunItemId MT_IntelligenceBeeIii = id("intelligence_bee_iii");
    public static final SlimefunItemId MT_IntelligenceBeeIv = id("intelligence_bee_iv");
    public static final SlimefunItemId MT_IntelligenceBeeV = id("intelligence_bee_v");
    public static final SlimefunItemId MT_IntelligenceBeeVi = id("intelligence_bee_vi");
    public static final SlimefunItemId MT_IntelligenceBeeVii = id("intelligence_bee_vii");
    public static final SlimefunItemId MT_IntelligenceBeeViii = id("intelligence_bee_viii");
    public static final SlimefunItemId MT_IntelligenceBeeIx = id("intelligence_bee_ix");
    public static final SlimefunItemId MT_EfficiencyBeeI = id("efficiency_bee_i");
    public static final SlimefunItemId MT_EfficiencyBeeIi = id("efficiency_bee_ii");
    public static final SlimefunItemId MT_EfficiencyBeeIii = id("efficiency_bee_iii");
    public static final SlimefunItemId MT_EfficiencyBeeIv = id("efficiency_bee_iv");
    public static final SlimefunItemId MT_EfficiencyBeeV = id("efficiency_bee_v");
    public static final SlimefunItemId MT_EfficiencyBeeVi = id("efficiency_bee_vi");
    public static final SlimefunItemId MT_EfficiencyBeeVii = id("efficiency_bee_vii");
    public static final SlimefunItemId MT_EfficiencyBeeViii = id("efficiency_bee_viii");
    public static final SlimefunItemId MT_EfficiencyBeeIx = id("efficiency_bee_ix");
    public static final SlimefunItemId MT_LuckBeeI = id("luck_bee_i");
    public static final SlimefunItemId MT_LuckBeeIi = id("luck_bee_ii");
    public static final SlimefunItemId MT_LuckBeeIii = id("luck_bee_iii");
    public static final SlimefunItemId MT_LuckBeeIv = id("luck_bee_iv");
    public static final SlimefunItemId MT_LuckBeeV = id("luck_bee_v");
    public static final SlimefunItemId MT_LuckBeeVi = id("luck_bee_vi");
    public static final SlimefunItemId MT_LuckBeeVii = id("luck_bee_vii");
    public static final SlimefunItemId MT_LuckBeeViii = id("luck_bee_viii");
    public static final SlimefunItemId MT_LuckBeeIx = id("luck_bee_ix");
    public static final SlimefunItemId MT_CloningBeeI = id("cloning_bee_i");
    public static final SlimefunItemId MT_CloningBeeIi = id("cloning_bee_ii");
    public static final SlimefunItemId MT_CloningBeeIii = id("cloning_bee_iii");
    public static final SlimefunItemId MT_CloningBeeIv = id("cloning_bee_iv");
    public static final SlimefunItemId MT_CloningBeeV = id("cloning_bee_v");
    public static final SlimefunItemId MT_CloningBeeVi = id("cloning_bee_vi");
    public static final SlimefunItemId MT_CloningBeeVii = id("cloning_bee_vii");
    public static final SlimefunItemId MT_CloningBeeViii = id("cloning_bee_viii");
    public static final SlimefunItemId MT_CloningBeeIx = id("cloning_bee_ix");
    public static final SlimefunItemId MT_SimpleGolem0 = id("simple_golem_0");
    public static final SlimefunItemId MT_BerserkGolemI = id("berserk_golem_i");
    public static final SlimefunItemId MT_BerserkGolemIi = id("berserk_golem_ii");
    public static final SlimefunItemId MT_BerserkGolemIii = id("berserk_golem_iii");
    public static final SlimefunItemId MT_BerserkGolemIv = id("berserk_golem_iv");
    public static final SlimefunItemId MT_BerserkGolemV = id("berserk_golem_v");
    public static final SlimefunItemId MT_BerserkGolemVi = id("berserk_golem_vi");
    public static final SlimefunItemId MT_BerserkGolemVii = id("berserk_golem_vii");
    public static final SlimefunItemId MT_BerserkGolemViii = id("berserk_golem_viii");
    public static final SlimefunItemId MT_BerserkGolemIx = id("berserk_golem_ix");
    public static final SlimefunItemId MT_AccelerationGolemI = id("acceleration_golem_i");
    public static final SlimefunItemId MT_AccelerationGolemIi = id("acceleration_golem_ii");
    public static final SlimefunItemId MT_AccelerationGolemIii = id("acceleration_golem_iii");
    public static final SlimefunItemId MT_AccelerationGolemIv = id("acceleration_golem_iv");
    public static final SlimefunItemId MT_AccelerationGolemV = id("acceleration_golem_v");
    public static final SlimefunItemId MT_AccelerationGolemVi = id("acceleration_golem_vi");
    public static final SlimefunItemId MT_AccelerationGolemVii = id("acceleration_golem_vii");
    public static final SlimefunItemId MT_AccelerationGolemViii = id("acceleration_golem_viii");
    public static final SlimefunItemId MT_AccelerationGolemIx = id("acceleration_golem_ix");
    public static final SlimefunItemId MT_IntelligenceGolemI = id("intelligence_golem_i");
    public static final SlimefunItemId MT_IntelligenceGolemIi = id("intelligence_golem_ii");
    public static final SlimefunItemId MT_IntelligenceGolemIii = id("intelligence_golem_iii");
    public static final SlimefunItemId MT_IntelligenceGolemIv = id("intelligence_golem_iv");
    public static final SlimefunItemId MT_IntelligenceGolemV = id("intelligence_golem_v");
    public static final SlimefunItemId MT_IntelligenceGolemVi = id("intelligence_golem_vi");
    public static final SlimefunItemId MT_IntelligenceGolemVii = id("intelligence_golem_vii");
    public static final SlimefunItemId MT_IntelligenceGolemViii = id("intelligence_golem_viii");
    public static final SlimefunItemId MT_IntelligenceGolemIx = id("intelligence_golem_ix");
    public static final SlimefunItemId MT_EfficiencyGolemI = id("efficiency_golem_i");
    public static final SlimefunItemId MT_EfficiencyGolemIi = id("efficiency_golem_ii");
    public static final SlimefunItemId MT_EfficiencyGolemIii = id("efficiency_golem_iii");
    public static final SlimefunItemId MT_EfficiencyGolemIv = id("efficiency_golem_iv");
    public static final SlimefunItemId MT_EfficiencyGolemV = id("efficiency_golem_v");
    public static final SlimefunItemId MT_EfficiencyGolemVi = id("efficiency_golem_vi");
    public static final SlimefunItemId MT_EfficiencyGolemVii = id("efficiency_golem_vii");
    public static final SlimefunItemId MT_EfficiencyGolemViii = id("efficiency_golem_viii");
    public static final SlimefunItemId MT_EfficiencyGolemIx = id("efficiency_golem_ix");
    public static final SlimefunItemId MT_LockGolemI = id("lock_golem_i");
    public static final SlimefunItemId MT_LockGolemIi = id("lock_golem_ii");
    public static final SlimefunItemId MT_LockGolemIii = id("lock_golem_iii");
    public static final SlimefunItemId MT_LockGolemIv = id("lock_golem_iv");
    public static final SlimefunItemId MT_LockGolemV = id("lock_golem_v");
    public static final SlimefunItemId MT_LockGolemVi = id("lock_golem_vi");
    public static final SlimefunItemId MT_LockGolemVii = id("lock_golem_vii");
    public static final SlimefunItemId MT_LockGolemViii = id("lock_golem_viii");
    public static final SlimefunItemId MT_LockGolemIx = id("lock_golem_ix");
    public static final SlimefunItemId MT_CloningGolemI = id("cloning_golem_i");
    public static final SlimefunItemId MT_CloningGolemIi = id("cloning_golem_ii");
    public static final SlimefunItemId MT_CloningGolemIii = id("cloning_golem_iii");
    public static final SlimefunItemId MT_CloningGolemIv = id("cloning_golem_iv");
    public static final SlimefunItemId MT_CloningGolemV = id("cloning_golem_v");
    public static final SlimefunItemId MT_CloningGolemVi = id("cloning_golem_vi");
    public static final SlimefunItemId MT_CloningGolemVii = id("cloning_golem_vii");
    public static final SlimefunItemId MT_CloningGolemViii = id("cloning_golem_viii");
    public static final SlimefunItemId MT_CloningGolemIx = id("cloning_golem_ix");
    public static final SlimefunItemId MT_SimpleZombie0 = id("simple_zombie_0");
    public static final SlimefunItemId MT_BerserkZombieI = id("berserk_zombie_i");
    public static final SlimefunItemId MT_BerserkZombieIi = id("berserk_zombie_ii");
    public static final SlimefunItemId MT_BerserkZombieIii = id("berserk_zombie_iii");
    public static final SlimefunItemId MT_BerserkZombieIv = id("berserk_zombie_iv");
    public static final SlimefunItemId MT_BerserkZombieV = id("berserk_zombie_v");
    public static final SlimefunItemId MT_BerserkZombieVi = id("berserk_zombie_vi");
    public static final SlimefunItemId MT_BerserkZombieVii = id("berserk_zombie_vii");
    public static final SlimefunItemId MT_BerserkZombieViii = id("berserk_zombie_viii");
    public static final SlimefunItemId MT_BerserkZombieIx = id("berserk_zombie_ix");
    public static final SlimefunItemId MT_AccelerationZombieI = id("acceleration_zombie_i");
    public static final SlimefunItemId MT_AccelerationZombieIi = id("acceleration_zombie_ii");
    public static final SlimefunItemId MT_AccelerationZombieIii = id("acceleration_zombie_iii");
    public static final SlimefunItemId MT_AccelerationZombieIv = id("acceleration_zombie_iv");
    public static final SlimefunItemId MT_AccelerationZombieV = id("acceleration_zombie_v");
    public static final SlimefunItemId MT_AccelerationZombieVi = id("acceleration_zombie_vi");
    public static final SlimefunItemId MT_AccelerationZombieVii = id("acceleration_zombie_vii");
    public static final SlimefunItemId MT_AccelerationZombieViii = id("acceleration_zombie_viii");
    public static final SlimefunItemId MT_AccelerationZombieIx = id("acceleration_zombie_ix");
    public static final SlimefunItemId MT_IntelligenceZombieI = id("intelligence_zombie_i");
    public static final SlimefunItemId MT_IntelligenceZombieIi = id("intelligence_zombie_ii");
    public static final SlimefunItemId MT_IntelligenceZombieIii = id("intelligence_zombie_iii");
    public static final SlimefunItemId MT_IntelligenceZombieIv = id("intelligence_zombie_iv");
    public static final SlimefunItemId MT_IntelligenceZombieV = id("intelligence_zombie_v");
    public static final SlimefunItemId MT_IntelligenceZombieVi = id("intelligence_zombie_vi");
    public static final SlimefunItemId MT_IntelligenceZombieVii = id("intelligence_zombie_vii");
    public static final SlimefunItemId MT_IntelligenceZombieViii = id("intelligence_zombie_viii");
    public static final SlimefunItemId MT_IntelligenceZombieIx = id("intelligence_zombie_ix");
    public static final SlimefunItemId MT_EfficiencyZombieI = id("efficiency_zombie_i");
    public static final SlimefunItemId MT_EfficiencyZombieIi = id("efficiency_zombie_ii");
    public static final SlimefunItemId MT_EfficiencyZombieIii = id("efficiency_zombie_iii");
    public static final SlimefunItemId MT_EfficiencyZombieIv = id("efficiency_zombie_iv");
    public static final SlimefunItemId MT_EfficiencyZombieV = id("efficiency_zombie_v");
    public static final SlimefunItemId MT_EfficiencyZombieVi = id("efficiency_zombie_vi");
    public static final SlimefunItemId MT_EfficiencyZombieVii = id("efficiency_zombie_vii");
    public static final SlimefunItemId MT_EfficiencyZombieViii = id("efficiency_zombie_viii");
    public static final SlimefunItemId MT_EfficiencyZombieIx = id("efficiency_zombie_ix");
    public static final SlimefunItemId MT_LuckZombieI = id("luck_zombie_i");
    public static final SlimefunItemId MT_LuckZombieIi = id("luck_zombie_ii");
    public static final SlimefunItemId MT_LuckZombieIii = id("luck_zombie_iii");
    public static final SlimefunItemId MT_LuckZombieIv = id("luck_zombie_iv");
    public static final SlimefunItemId MT_LuckZombieV = id("luck_zombie_v");
    public static final SlimefunItemId MT_LuckZombieVi = id("luck_zombie_vi");
    public static final SlimefunItemId MT_LuckZombieVii = id("luck_zombie_vii");
    public static final SlimefunItemId MT_LuckZombieViii = id("luck_zombie_viii");
    public static final SlimefunItemId MT_LuckZombieIx = id("luck_zombie_ix");
    public static final SlimefunItemId MT_CloningZombieI = id("cloning_zombie_i");
    public static final SlimefunItemId MT_CloningZombieIi = id("cloning_zombie_ii");
    public static final SlimefunItemId MT_CloningZombieIii = id("cloning_zombie_iii");
    public static final SlimefunItemId MT_CloningZombieIv = id("cloning_zombie_iv");
    public static final SlimefunItemId MT_CloningZombieV = id("cloning_zombie_v");
    public static final SlimefunItemId MT_CloningZombieVi = id("cloning_zombie_vi");
    public static final SlimefunItemId MT_CloningZombieVii = id("cloning_zombie_vii");
    public static final SlimefunItemId MT_CloningZombieViii = id("cloning_zombie_viii");
    public static final SlimefunItemId MT_CloningZombieIx = id("cloning_zombie_ix");

    private SupremeMobTech() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(MT_SimpleBee0, "Simple Bee 0"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeI, "Berserk Bee I"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeIi, "Berserk Bee Ii"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeIii, "Berserk Bee Iii"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeIv, "Berserk Bee Iv"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeV, "Berserk Bee V"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeVi, "Berserk Bee Vi"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeVii, "Berserk Bee Vii"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeViii, "Berserk Bee Viii"));
        bridge.registerBoundItem(items, item(MT_BerserkBeeIx, "Berserk Bee Ix"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeI, "Acceleration Bee I"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeIi, "Acceleration Bee Ii"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeIii, "Acceleration Bee Iii"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeIv, "Acceleration Bee Iv"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeV, "Acceleration Bee V"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeVi, "Acceleration Bee Vi"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeVii, "Acceleration Bee Vii"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeViii, "Acceleration Bee Viii"));
        bridge.registerBoundItem(items, item(MT_AccelerationBeeIx, "Acceleration Bee Ix"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeI, "Intelligence Bee I"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeIi, "Intelligence Bee Ii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeIii, "Intelligence Bee Iii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeIv, "Intelligence Bee Iv"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeV, "Intelligence Bee V"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeVi, "Intelligence Bee Vi"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeVii, "Intelligence Bee Vii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeViii, "Intelligence Bee Viii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceBeeIx, "Intelligence Bee Ix"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeI, "Efficiency Bee I"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeIi, "Efficiency Bee Ii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeIii, "Efficiency Bee Iii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeIv, "Efficiency Bee Iv"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeV, "Efficiency Bee V"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeVi, "Efficiency Bee Vi"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeVii, "Efficiency Bee Vii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeViii, "Efficiency Bee Viii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyBeeIx, "Efficiency Bee Ix"));
        bridge.registerBoundItem(items, item(MT_LuckBeeI, "Luck Bee I"));
        bridge.registerBoundItem(items, item(MT_LuckBeeIi, "Luck Bee Ii"));
        bridge.registerBoundItem(items, item(MT_LuckBeeIii, "Luck Bee Iii"));
        bridge.registerBoundItem(items, item(MT_LuckBeeIv, "Luck Bee Iv"));
        bridge.registerBoundItem(items, item(MT_LuckBeeV, "Luck Bee V"));
        bridge.registerBoundItem(items, item(MT_LuckBeeVi, "Luck Bee Vi"));
        bridge.registerBoundItem(items, item(MT_LuckBeeVii, "Luck Bee Vii"));
        bridge.registerBoundItem(items, item(MT_LuckBeeViii, "Luck Bee Viii"));
        bridge.registerBoundItem(items, item(MT_LuckBeeIx, "Luck Bee Ix"));
        bridge.registerBoundItem(items, item(MT_CloningBeeI, "Cloning Bee I"));
        bridge.registerBoundItem(items, item(MT_CloningBeeIi, "Cloning Bee Ii"));
        bridge.registerBoundItem(items, item(MT_CloningBeeIii, "Cloning Bee Iii"));
        bridge.registerBoundItem(items, item(MT_CloningBeeIv, "Cloning Bee Iv"));
        bridge.registerBoundItem(items, item(MT_CloningBeeV, "Cloning Bee V"));
        bridge.registerBoundItem(items, item(MT_CloningBeeVi, "Cloning Bee Vi"));
        bridge.registerBoundItem(items, item(MT_CloningBeeVii, "Cloning Bee Vii"));
        bridge.registerBoundItem(items, item(MT_CloningBeeViii, "Cloning Bee Viii"));
        bridge.registerBoundItem(items, item(MT_CloningBeeIx, "Cloning Bee Ix"));
        bridge.registerBoundItem(items, item(MT_SimpleGolem0, "Simple Golem 0"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemI, "Berserk Golem I"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemIi, "Berserk Golem Ii"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemIii, "Berserk Golem Iii"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemIv, "Berserk Golem Iv"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemV, "Berserk Golem V"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemVi, "Berserk Golem Vi"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemVii, "Berserk Golem Vii"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemViii, "Berserk Golem Viii"));
        bridge.registerBoundItem(items, item(MT_BerserkGolemIx, "Berserk Golem Ix"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemI, "Acceleration Golem I"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemIi, "Acceleration Golem Ii"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemIii, "Acceleration Golem Iii"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemIv, "Acceleration Golem Iv"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemV, "Acceleration Golem V"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemVi, "Acceleration Golem Vi"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemVii, "Acceleration Golem Vii"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemViii, "Acceleration Golem Viii"));
        bridge.registerBoundItem(items, item(MT_AccelerationGolemIx, "Acceleration Golem Ix"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemI, "Intelligence Golem I"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemIi, "Intelligence Golem Ii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemIii, "Intelligence Golem Iii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemIv, "Intelligence Golem Iv"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemV, "Intelligence Golem V"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemVi, "Intelligence Golem Vi"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemVii, "Intelligence Golem Vii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemViii, "Intelligence Golem Viii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceGolemIx, "Intelligence Golem Ix"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemI, "Efficiency Golem I"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemIi, "Efficiency Golem Ii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemIii, "Efficiency Golem Iii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemIv, "Efficiency Golem Iv"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemV, "Efficiency Golem V"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemVi, "Efficiency Golem Vi"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemVii, "Efficiency Golem Vii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemViii, "Efficiency Golem Viii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyGolemIx, "Efficiency Golem Ix"));
        bridge.registerBoundItem(items, item(MT_LockGolemI, "Lock Golem I"));
        bridge.registerBoundItem(items, item(MT_LockGolemIi, "Lock Golem Ii"));
        bridge.registerBoundItem(items, item(MT_LockGolemIii, "Lock Golem Iii"));
        bridge.registerBoundItem(items, item(MT_LockGolemIv, "Lock Golem Iv"));
        bridge.registerBoundItem(items, item(MT_LockGolemV, "Lock Golem V"));
        bridge.registerBoundItem(items, item(MT_LockGolemVi, "Lock Golem Vi"));
        bridge.registerBoundItem(items, item(MT_LockGolemVii, "Lock Golem Vii"));
        bridge.registerBoundItem(items, item(MT_LockGolemViii, "Lock Golem Viii"));
        bridge.registerBoundItem(items, item(MT_LockGolemIx, "Lock Golem Ix"));
        bridge.registerBoundItem(items, item(MT_CloningGolemI, "Cloning Golem I"));
        bridge.registerBoundItem(items, item(MT_CloningGolemIi, "Cloning Golem Ii"));
        bridge.registerBoundItem(items, item(MT_CloningGolemIii, "Cloning Golem Iii"));
        bridge.registerBoundItem(items, item(MT_CloningGolemIv, "Cloning Golem Iv"));
        bridge.registerBoundItem(items, item(MT_CloningGolemV, "Cloning Golem V"));
        bridge.registerBoundItem(items, item(MT_CloningGolemVi, "Cloning Golem Vi"));
        bridge.registerBoundItem(items, item(MT_CloningGolemVii, "Cloning Golem Vii"));
        bridge.registerBoundItem(items, item(MT_CloningGolemViii, "Cloning Golem Viii"));
        bridge.registerBoundItem(items, item(MT_CloningGolemIx, "Cloning Golem Ix"));
        bridge.registerBoundItem(items, item(MT_SimpleZombie0, "Simple Zombie 0"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieI, "Berserk Zombie I"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieIi, "Berserk Zombie Ii"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieIii, "Berserk Zombie Iii"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieIv, "Berserk Zombie Iv"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieV, "Berserk Zombie V"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieVi, "Berserk Zombie Vi"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieVii, "Berserk Zombie Vii"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieViii, "Berserk Zombie Viii"));
        bridge.registerBoundItem(items, item(MT_BerserkZombieIx, "Berserk Zombie Ix"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieI, "Acceleration Zombie I"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieIi, "Acceleration Zombie Ii"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieIii, "Acceleration Zombie Iii"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieIv, "Acceleration Zombie Iv"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieV, "Acceleration Zombie V"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieVi, "Acceleration Zombie Vi"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieVii, "Acceleration Zombie Vii"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieViii, "Acceleration Zombie Viii"));
        bridge.registerBoundItem(items, item(MT_AccelerationZombieIx, "Acceleration Zombie Ix"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieI, "Intelligence Zombie I"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieIi, "Intelligence Zombie Ii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieIii, "Intelligence Zombie Iii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieIv, "Intelligence Zombie Iv"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieV, "Intelligence Zombie V"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieVi, "Intelligence Zombie Vi"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieVii, "Intelligence Zombie Vii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieViii, "Intelligence Zombie Viii"));
        bridge.registerBoundItem(items, item(MT_IntelligenceZombieIx, "Intelligence Zombie Ix"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieI, "Efficiency Zombie I"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieIi, "Efficiency Zombie Ii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieIii, "Efficiency Zombie Iii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieIv, "Efficiency Zombie Iv"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieV, "Efficiency Zombie V"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieVi, "Efficiency Zombie Vi"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieVii, "Efficiency Zombie Vii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieViii, "Efficiency Zombie Viii"));
        bridge.registerBoundItem(items, item(MT_EfficiencyZombieIx, "Efficiency Zombie Ix"));
        bridge.registerBoundItem(items, item(MT_LuckZombieI, "Luck Zombie I"));
        bridge.registerBoundItem(items, item(MT_LuckZombieIi, "Luck Zombie Ii"));
        bridge.registerBoundItem(items, item(MT_LuckZombieIii, "Luck Zombie Iii"));
        bridge.registerBoundItem(items, item(MT_LuckZombieIv, "Luck Zombie Iv"));
        bridge.registerBoundItem(items, item(MT_LuckZombieV, "Luck Zombie V"));
        bridge.registerBoundItem(items, item(MT_LuckZombieVi, "Luck Zombie Vi"));
        bridge.registerBoundItem(items, item(MT_LuckZombieVii, "Luck Zombie Vii"));
        bridge.registerBoundItem(items, item(MT_LuckZombieViii, "Luck Zombie Viii"));
        bridge.registerBoundItem(items, item(MT_LuckZombieIx, "Luck Zombie Ix"));
        bridge.registerBoundItem(items, item(MT_CloningZombieI, "Cloning Zombie I"));
        bridge.registerBoundItem(items, item(MT_CloningZombieIi, "Cloning Zombie Ii"));
        bridge.registerBoundItem(items, item(MT_CloningZombieIii, "Cloning Zombie Iii"));
        bridge.registerBoundItem(items, item(MT_CloningZombieIv, "Cloning Zombie Iv"));
        bridge.registerBoundItem(items, item(MT_CloningZombieV, "Cloning Zombie V"));
        bridge.registerBoundItem(items, item(MT_CloningZombieVi, "Cloning Zombie Vi"));
        bridge.registerBoundItem(items, item(MT_CloningZombieVii, "Cloning Zombie Vii"));
        bridge.registerBoundItem(items, item(MT_CloningZombieViii, "Cloning Zombie Viii"));
        bridge.registerBoundItem(items, item(MT_CloningZombieIx, "Cloning Zombie Ix"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(MT_SimpleBee0, RecipeType.NULL, List.of(Materials.MOB_COLLECTOR_TOOL_I)));
        registerMutationTierI(recipes, MT_BerserkBeeI, MT_SimpleBee0, UpstreamSupremeResidual.GENE_BERSERK, 0);
        recipes.register(new SlimefunRecipe(MT_BerserkBeeIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkBeeIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_AccelerationBeeI, MT_SimpleBee0, 0);
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationBeeIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        registerMutationTierI(recipes, MT_IntelligenceBeeI, MT_SimpleBee0, UpstreamSupremeResidual.GENE_INTELLIGENCE, 1);
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceBeeIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_EfficiencyBeeI, MT_SimpleBee0, 1);
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyBeeIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        registerMutationTierI(recipes, MT_LuckBeeI, MT_SimpleBee0, UpstreamSupremeResidual.GENE_LUCK, 2);
        recipes.register(new SlimefunRecipe(MT_LuckBeeIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckBeeIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_CloningBeeI, MT_SimpleBee0, 2);
        recipes.register(new SlimefunRecipe(MT_CloningBeeIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningBeeIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_SimpleGolem0, RecipeType.NULL, List.of(Materials.MOB_COLLECTOR_TOOL_I)));
        registerMutationTierI(recipes, MT_BerserkGolemI, MT_SimpleGolem0, UpstreamSupremeResidual.GENE_BERSERK, 0);
        recipes.register(new SlimefunRecipe(MT_BerserkGolemIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkGolemIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_AccelerationGolemI, MT_SimpleGolem0, 0);
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationGolemIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        registerMutationTierI(recipes, MT_IntelligenceGolemI, MT_SimpleGolem0, UpstreamSupremeResidual.GENE_INTELLIGENCE, 1);
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceGolemIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_EfficiencyGolemI, MT_SimpleGolem0, 1);
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyGolemIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        registerRoboticTierI(recipes, MT_LockGolemI, MT_SimpleGolem0, 3);
        recipes.register(new SlimefunRecipe(MT_LockGolemIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LockGolemIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_CloningGolemI, MT_SimpleGolem0, 2);
        recipes.register(new SlimefunRecipe(MT_CloningGolemIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningGolemIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_SimpleZombie0, RecipeType.NULL, List.of(Materials.MOB_COLLECTOR_TOOL_I)));
        registerMutationTierI(recipes, MT_BerserkZombieI, MT_SimpleZombie0, UpstreamSupremeResidual.GENE_BERSERK, 0);
        recipes.register(new SlimefunRecipe(MT_BerserkZombieIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_BerserkZombieIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_AccelerationZombieI, MT_SimpleZombie0, 0);
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_AccelerationZombieIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        registerMutationTierI(recipes, MT_IntelligenceZombieI, MT_SimpleZombie0, UpstreamSupremeResidual.GENE_INTELLIGENCE, 1);
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_IntelligenceZombieIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_EfficiencyZombieI, MT_SimpleZombie0, 1);
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_EfficiencyZombieIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        registerMutationTierI(recipes, MT_LuckZombieI, MT_SimpleZombie0, UpstreamSupremeResidual.GENE_LUCK, 2);
        recipes.register(new SlimefunRecipe(MT_LuckZombieIi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieIii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieIv, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieV, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieVi, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieVii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieViii, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        recipes.register(new SlimefunRecipe(MT_LuckZombieIx, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
        registerRoboticTierI(recipes, MT_CloningZombieI, MT_SimpleZombie0, 2);
        recipes.register(new SlimefunRecipe(MT_CloningZombieIi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieIii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieIv, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieV, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieVi, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieVii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieViii, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
        recipes.register(new SlimefunRecipe(MT_CloningZombieIx, RecipeType.NULL, List.of(Machines.TECH_ROBOTIC)));
    }

    /** Tier I shaped craft — unique 9-slot grid per family (species simple_0 + machine/gene). */
    private static void registerRoboticTierI(
            RecipeRegistry recipes, SlimefunItemId result, SlimefunItemId simpleZero, int pattern) {
        RecipeIngredient robotic = RecipeIngredient.ofSlimefun(Machines.TECH_ROBOTIC);
        RecipeIngredient simple = RecipeIngredient.ofSlimefun(simpleZero);
        RecipeIngredient emptyMob = RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.EMPTY_MOBTECH);
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        roboticGrid(pattern, robotic, simple, emptyMob)));
    }

    private static void registerMutationTierI(
            RecipeRegistry recipes,
            SlimefunItemId result,
            SlimefunItemId simpleZero,
            SlimefunItemId gene,
            int pattern) {
        RecipeIngredient geneIng = RecipeIngredient.ofSlimefun(gene);
        RecipeIngredient simple = RecipeIngredient.ofSlimefun(simpleZero);
        RecipeIngredient emptyMob = RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.EMPTY_MOBTECH);
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        mutationGrid(pattern, geneIng, simple, emptyMob)));
    }

    private static RecipeIngredient[] roboticGrid(
            int pattern, RecipeIngredient robotic, RecipeIngredient simple, RecipeIngredient emptyMob) {
        RecipeIngredient e = RecipeIngredient.EMPTY_SLOT;
        return switch (pattern) {
            case 1 ->
                    new RecipeIngredient[] {
                        robotic, e, e, e, emptyMob, simple, e, robotic, e
                    };
            case 2 ->
                    new RecipeIngredient[] {
                        e, e, robotic, simple, emptyMob, e, robotic, e, e
                    };
            case 3 ->
                    new RecipeIngredient[] {
                        e, robotic, robotic, e, emptyMob, simple, e, e, e
                    };
            default ->
                    new RecipeIngredient[] {
                        e, robotic, e, simple, emptyMob, e, e, robotic, e
                    };
        };
    }

    private static RecipeIngredient[] mutationGrid(
            int pattern, RecipeIngredient gene, RecipeIngredient simple, RecipeIngredient emptyMob) {
        RecipeIngredient e = RecipeIngredient.EMPTY_SLOT;
        return switch (pattern) {
            case 1 ->
                    new RecipeIngredient[] {
                        gene, e, e, e, emptyMob, simple, e, e, gene
                    };
            case 2 ->
                    new RecipeIngredient[] {
                        e, e, gene, simple, emptyMob, gene, e, e, e
                    };
            default ->
                    new RecipeIngredient[] {
                        e, gene, e, simple, emptyMob, e, e, gene, e
                    };
        };
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
