package com.reicao.leaguecraft.item;

import com.reicao.leaguecraft.LeagueCraft;
import com.reicao.leaguecraft.item.custom.BasicBootsItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item PETRICITE = registerItem("petricite", new Item(new FabricItemSettings()));
    public static final Item PETRICITE_CHUNK = registerItem("petricite_chunk", new Item(new FabricItemSettings()));

    public static final Item BASIC_BOOTS = registerItem("basic_boots", new BasicBootsItem(new FabricItemSettings().maxCount(1)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(LeagueCraft.MOD_ID, name), item);
    }

    public static void resgisterModItems() {
        LeagueCraft.LOGGER.info("Registering items for " + LeagueCraft.MOD_ID);;
    }
}
