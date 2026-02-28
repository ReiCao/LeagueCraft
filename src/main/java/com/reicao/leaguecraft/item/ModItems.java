package com.reicao.leaguecraft.item;

import com.reicao.leaguecraft.LeagueCraft;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.render.entity.PaintingEntityRenderer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item PETRICITE = registerItem("petricite", new Item(new FabricItemSettings()));
    public static final Item PETRICITE_CHUNK = registerItem("petricite_chunk", new Item(new FabricItemSettings()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(LeagueCraft.MOD_ID, name), item);
    }

    public static void resgisterModItems() {
        LeagueCraft.LOGGER.info("Registering items for " + LeagueCraft.MOD_ID);;
    }
}
