package com.reicao.leaguecraft.block;

import com.reicao.leaguecraft.LeagueCraft;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlock {
    public static final Block PETRICITE_LOG = registerBlock("petricite_log",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE).strength(2f)));

    public static final Block PETRICITE_BLOCK = registerBlock("petricite_block",
            new Block(FabricBlockSettings.copyOf(Blocks.DIAMOND_BLOCK)));



    private static Block registerBlock(String name, Block block){
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(LeagueCraft.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(LeagueCraft.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks() {
        LeagueCraft.LOGGER.info("Registering ModBlocks for " + LeagueCraft.MOD_ID);
    }
}
