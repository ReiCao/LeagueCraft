package com.reicao.leaguecraft.util;

import com.reicao.leaguecraft.item.ModItems;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.VillagerProfession;

public class ModCustomTrades {
    public static void registerCustomTrades() {
        //Armorer Trades
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.ARMORER, 1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.CLOTH_ARMOR, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.RUBY_CRYSTAL, 1),
                        2,7,0.075f));

                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.ARMORER, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.CHAIN_VEST, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.WINGED_MOONPLATE, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.GIANT_BELT, 1),
                        2,7,0.075f));

                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.ARMORER, 5,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 32),
                        new ItemStack(ModItems.DEAD_MAN_PLATE, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 32),
                        new ItemStack(ModItems.EXPERIMENTAL_HEXPLATE, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 32),
                        new ItemStack(ModItems.OVERLORD_BLOODMAIL, 1),
                        2,7,0.075f));

                });

        //Leatherworker Trades
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.LEATHERWORKER, 1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.BASIC_BOOTS, 1),
                        2,7,0.075f));
                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.LEATHERWORKER, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.BERSERKER_GREAVES, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.PLATED_STEELCAPS, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.SWIFTNESS_BOOTS, 1),
                        2,7,0.075f));

                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.LEATHERWORKER, 5,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.TRAILBLAZER, 1),
                        2,7,0.075f));
                });


        //Weaponsmith Trades
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 5),
                            new ItemStack(ModItems.LONG_SWORD, 1),
                            2,7,0.075f));
                factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 5),
                            new ItemStack(ModItems.DAGGER, 1),
                            2,7,0.075f));
                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 2,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 5),
                            new ItemStack(ModItems.BF_SWORD, 1),
                            2,7,0.075f));
        });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.HEATHBOUND_AXE, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.STEEL_SIGIL, 1),
                        2,7,0.075f));

                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 5,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.GUARDIAN_ANGEL, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.KRAKEN_SLAYER, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.SPEAR_OF_SHOJIN, 1),
                        2,7,0.075f));
                });

        //Fletcher Trades
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FLETCHER, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.RECURVE_BOW, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.RECTRIX, 1),
                        2,7,0.075f));

                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FLETCHER, 5,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                            new ItemStack(ModItems.TERMINUS, 1),
                            2,7,0.075f));
                });

        //ToolSmith Trades
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.TOOLSMITH, 1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.OLD_PICKAXE, 1),
                        2,7,0.075f));
                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.TOOLSMITH, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                        new ItemStack(ModItems.PHAGE, 1),
                        2,7,0.075f));

                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.TUNNELER, 1),
                        2,7,0.075f));

                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.TOOLSMITH, 5,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                        new ItemStack(Items.EMERALD, 13),
                            new ItemStack(ModItems.HULLBREAKER, 1),
                            2,7,0.075f));
                });
    }
}