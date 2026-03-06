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
                        .icon(() -> new ItemStack(ModItems.PETRICITE)).entries((displayContext, entries) -> {
                            entries.add(ModItems.PETRICITE);
                            entries.add(ModItems.PETRICITE_CHUNK);

                            entries.add(ModItems.BASIC_BOOTS);


                            entries.add(ModBlock.PETRICITE_LOG);
                            entries.add(ModBlock.PETRICITE_BLOCK);
                        }).build());

    public static void registerItemGroups() {
        LeagueCraft.LOGGER.info("Registering Item Groups for " + LeagueCraft.MOD_ID);
    }
}
