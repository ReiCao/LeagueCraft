package com.reicao.leaguecraft.item;

import com.reicao.leaguecraft.LeagueCraft;
import com.reicao.leaguecraft.block.ModBlock;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup LEAGUECRAFT = Registry.register(Registries.ITEM_GROUP, new Identifier(LeagueCraft.MOD_ID, "leaguecraft"),
                FabricItemGroup.builder().displayName(Text.translatable("itemgroup.leaguecraft"))
                        .icon(() -> new ItemStack(ModItems.RUBY_CRYSTAL)).entries((displayContext, entries) -> {
                            //INGREDIENT ITEMS
                            //entries.add(ModItems.PETRICITE);
                            //entries.add(ModItems.PETRICITE_CHUNK);

                            //BLOCKS
                            //entries.add(ModBlock.PETRICITE_LOG);
                            //entries.add(ModBlock.PETRICITE_BLOCK);

                            //BOOTS
                            entries.add(ModItems.BASIC_BOOTS);
                            entries.add(ModItems.PLATED_STEELCAPS);
                            entries.add(ModItems.BERSERKER_GREAVES);
                            entries.add(ModItems.SWIFTNESS_BOOTS);

                            //BASIC LEAGUE ITEMS
                            entries.add(ModItems.BF_SWORD);
                            entries.add(ModItems.CLOTH_ARMOR);
                            entries.add(ModItems.DAGGER);
                            entries.add(ModItems.LONG_SWORD);
                            entries.add(ModItems.OLD_PICKAXE);
                            entries.add(ModItems.RUBY_CRYSTAL);

                            //EPIC LEAGUE ITEMS
                            entries.add(ModItems.CHAIN_VEST);
                            entries.add(ModItems.GIANT_BELT);
                            entries.add(ModItems.HEATHBOUND_AXE);
                            entries.add(ModItems.PHAGE);
                            entries.add(ModItems.RECTRIX);
                            entries.add(ModItems.RECURVE_BOW);
                            entries.add(ModItems.STEEL_SIGIL);
                            entries.add(ModItems.TUNNELER);
                            entries.add(ModItems.WINGED_MOONPLATE);

                            //LEGENDARY LEAGUE ITEMS
                            entries.add(ModItems.DEAD_MAN_PLATE);
                            entries.add(ModItems.EXPERIMENTAL_HEXPLATE);
                            entries.add(ModItems.GUARDIAN_ANGEL);
                            entries.add(ModItems.HULLBREAKER);
                            entries.add(ModItems.KRAKEN_SLAYER);
                            entries.add(ModItems.OVERLORD_BLOODMAIL);
                            entries.add(ModItems.SPEAR_OF_SHOJIN);
                            entries.add(ModItems.TERMINUS);
                            entries.add(ModItems.TRAILBLAZER);
                        }).build());

    public static void registerItemGroups() {
        LeagueCraft.LOGGER.info("Registering Item Groups for " + LeagueCraft.MOD_ID);
    }
}
