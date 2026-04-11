package com.reicao.leaguecraft.item;

import com.reicao.leaguecraft.LeagueCraft;
import com.reicao.leaguecraft.item.custom.boots.*;
import com.reicao.leaguecraft.item.custom.basic.*;
import com.reicao.leaguecraft.item.custom.epic.*;
import com.reicao.leaguecraft.item.custom.legendary.*;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    //BLOCKS
    public static final Item PETRICITE = registerItem("petricite", new Item(new FabricItemSettings()));

    //INGREDIENT ITEMS
    public static final Item PETRICITE_CHUNK = registerItem("petricite_chunk", new Item(new FabricItemSettings()));

    //BOOTS
    public static final Item BASIC_BOOTS = registerItem("basic_boots", new BasicBootsItem(new FabricItemSettings().maxCount(1)));
    public static final Item PLATED_STEELCAPS = registerItem("plated_steelcaps", new PlatedBootsItem(new FabricItemSettings().maxCount(1)));
    public static final Item BERSERKER_GREAVES = registerItem("berserker_greaves", new BerserkerGreavesItem(new FabricItemSettings().maxCount(1)));
    public static final Item SWIFTNESS_BOOTS = registerItem("swiftness_boots", new SwiftnessBootsItem(new FabricItemSettings().maxCount(1)));

    //BASIC LEAGUE ITEMS
    public static final Item BF_SWORD = registerItem("bf_sword", new BFSwordItem(new FabricItemSettings().maxCount(1)));
    public static final Item CLOTH_ARMOR = registerItem("cloth_armor", new ClothArmorItem(new FabricItemSettings().maxCount(1)));
    public static final Item DAGGER = registerItem("dagger", new DaggerItem(new FabricItemSettings().maxCount(1)));
    public static final Item LONG_SWORD = registerItem("long_sword", new LongSwordItem(new FabricItemSettings().maxCount(1)));
    public static final Item OLD_PICKAXE = registerItem("old_pickaxe", new OldPickaxeItem(new FabricItemSettings().maxCount(1)));
    public static final Item RUBY_CRYSTAL = registerItem("ruby_crystal", new RubyCrystalItem(new FabricItemSettings().maxCount(1)));

    //EPIC LEAGUE ITEMS
    public static final Item CHAIN_VEST = registerItem("chain_vest", new ChainVestItem(new FabricItemSettings().maxCount(1)));
    public static final Item GIANT_BELT = registerItem("giant_belt", new GiantBeltItem(new FabricItemSettings().maxCount(1)));
    public static final Item HEATHBOUND_AXE = registerItem("hearthbound_axe", new HearthboundAxeItem(new FabricItemSettings().maxCount(1)));
    public static final Item PHAGE = registerItem("phage", new PhageItem(new FabricItemSettings().maxCount(1)));
    public static final Item RECTRIX = registerItem("rectrix", new RectrixItem(new FabricItemSettings().maxCount(1)));
    public static final Item RECURVE_BOW = registerItem("recurve_bow", new RecurveBowItem(new FabricItemSettings().maxCount(1)));
    public static final Item STEEL_SIGIL = registerItem("steel_sigil", new SteelSigilItem(new FabricItemSettings().maxCount(1)));
    public static final Item TUNNELER = registerItem("tunneler", new TunnelerItem(new FabricItemSettings().maxCount(1)));
    public static final Item WINGED_MOONPLATE = registerItem("winged_moonplate", new WingedMoonplateItem(new FabricItemSettings().maxCount(1)));

    //LEGENDARY LEAGUE ITEMS
    public static final Item DEAD_MAN_PLATE = registerItem("dead_man_plate", new DeadManPlateItem(new FabricItemSettings().maxCount(1)));
    public static final Item EXPERIMENTAL_HEXPLATE = registerItem("experimental_hexplate", new ExperimetalHexplateItem(new FabricItemSettings().maxCount(1)));
    public static final Item GUARDIAN_ANGEL = registerItem("guardian_angel", new GuardianAngelItem(new FabricItemSettings().maxCount(1)));
    public static final Item HULLBREAKER = registerItem("hullbreaker", new HullbreakerItem(new FabricItemSettings().maxCount(1)));
    public static final Item KRAKEN_SLAYER = registerItem("kraken_slayer", new KrakenSlayerItem(new FabricItemSettings().maxCount(1)));
    public static final Item OVERLORD_BLOODMAIL = registerItem("overlord_bloodmail", new OverlordBloodmailItem(new FabricItemSettings().maxCount(1)));
    public static final Item SPEAR_OF_SHOJIN = registerItem("spear_of_shojin", new SpearOfShojinItem(new FabricItemSettings().maxCount(1)));
    public static final Item TERMINUS = registerItem("terminus", new TerminusItem(new FabricItemSettings().maxCount(1)));
    public static final Item TRAILBLAZER = registerItem("trailblazer", new TrialblazerItem(new FabricItemSettings().maxCount(1)));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(LeagueCraft.MOD_ID, name), item);
    }

    public static void resgisterModItems() {
        LeagueCraft.LOGGER.info("Registering items for " + LeagueCraft.MOD_ID);;
    }
}
