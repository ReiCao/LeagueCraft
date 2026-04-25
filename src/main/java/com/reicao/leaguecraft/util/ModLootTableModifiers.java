package com.reicao.leaguecraft.util;

import com.reicao.leaguecraft.item.ModItems;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.util.Identifier;

public class ModLootTableModifiers {
    private static final Identifier SIMPLE_DUNGEON = new Identifier("minecraft", "chests/simple_dungeon");
    private static final Identifier SPAWN_BONUS_CHEST = new Identifier("minecraft", "chests/spawn_bonus_chest");
    private static final Identifier IGLOO = new Identifier("minecraft", "chests/igloo_chest");
    private static final Identifier SHIPWRECK_TREASURE = new Identifier("minecraft", "chests/shipwreck_treasure");
    private static final Identifier RUINED_PORTAL = new Identifier("minecraft", "chests/ruined_portal");
    private static final Identifier MINESHAFT = new Identifier("minecraft", "chests/abandoned_mineshaft");
    private static final Identifier JUNGLE_TEMPLE = new Identifier("minecraft", "chests/jungle_temple");
    private static final Identifier DESERT_PYRAMID = new Identifier("minecraft", "chests/desert_pyramid");

    private static final Identifier TANNERY = new Identifier("minecraft", "chests/village/village_tannery");
    private static final Identifier TOOLSMITH = new Identifier("minecraft", "chests/village/village_toolsmith");
    private static final Identifier WEAPONSMITH = new Identifier("minecraft", "chests/village/village_weaponsmith");

    private static final Identifier WOODLAND_MANSION = new Identifier("minecraft", "chests/woodland_mansion");
    private static final Identifier STRONGHOLD_CORRIDOR = new Identifier("minecraft", "chests/stronghold_corridor");
    private static final Identifier STRONGHOLD_LIBRARY = new Identifier("minecraft", "chests/stronghold_library");
    private static final Identifier STRONGHOLD_CROSSING = new Identifier("minecraft", "chests/stronghold_crossing");
    private static final Identifier NETHER_BRIDGE = new Identifier("minecraft", "chests/nether_bridge");
    private static final Identifier ANCIENT_CITY = new Identifier("minecraft", "chests/ancient_city");
    private static final Identifier BASTION_BRIDGE = new Identifier("minecraft", "chests/bastion_bridge");
    private static final Identifier BASTION_HOGLIN_STABLE = new Identifier("minecraft", "chests/bastion_hoglin_stable");
    private static final Identifier BASTION_TREASURE = new Identifier("minecraft", "chests/bastion_treasure");
    private static final Identifier PILLAGER_OUTPOST = new Identifier("minecraft", "chests/pillager_outpost");

    public static void modifyLootTables(){
        LootTableEvents.MODIFY.register((resourceManager, lootManager, identifier, builder, lootTableSource) -> {

            //Basic item tier structures chests
            if(SIMPLE_DUNGEON.equals(identifier) || IGLOO.equals(identifier) || SHIPWRECK_TREASURE.equals(identifier) ||
                    MINESHAFT.equals(identifier) || JUNGLE_TEMPLE.equals(identifier) || DESERT_PYRAMID.equals(identifier) || RUINED_PORTAL.equals(identifier)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.4f)) //chance 1 == 100%, 0.5 == 50%, 0 == 0%
                        .with(ItemEntry.builder(ModItems.RUBY_CRYSTAL))
                        .with(ItemEntry.builder(ModItems.DAGGER))
                        .with(ItemEntry.builder(ModItems.CLOTH_ARMOR))
                        .with(ItemEntry.builder(ModItems.BF_SWORD))
                        .with(ItemEntry.builder(ModItems.LONG_SWORD))
                        .with(ItemEntry.builder(ModItems.OLD_PICKAXE))
                        .with(ItemEntry.builder(ModItems.BASIC_BOOTS))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 1.0f)).build());

                builder.pool(poolBuilder.build());
                }

            //Epic item tier structures chests
            if(WOODLAND_MANSION.equals(identifier) || STRONGHOLD_CORRIDOR.equals(identifier) || STRONGHOLD_CROSSING.equals(identifier) ||
                    STRONGHOLD_LIBRARY.equals(identifier) || NETHER_BRIDGE.equals(identifier) || ANCIENT_CITY.equals(identifier) ||
                    BASTION_TREASURE.equals(identifier) || BASTION_BRIDGE.equals(identifier) || BASTION_HOGLIN_STABLE.equals(identifier)
                    || PILLAGER_OUTPOST.equals(identifier)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.5f)) //chance 1 == 100%, 0.5 == 50%, 0 == 0%
                        .with(ItemEntry.builder(ModItems.CHAIN_VEST))
                        .with(ItemEntry.builder(ModItems.GIANT_BELT))
                        .with(ItemEntry.builder(ModItems.HEATHBOUND_AXE))
                        .with(ItemEntry.builder(ModItems.PHAGE))
                        .with(ItemEntry.builder(ModItems.RECTRIX))
                        .with(ItemEntry.builder(ModItems.RECURVE_BOW))
                        .with(ItemEntry.builder(ModItems.STEEL_SIGIL))
                        .with(ItemEntry.builder(ModItems.TUNNELER))
                        .with(ItemEntry.builder(ModItems.WINGED_MOONPLATE))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 1.0f)).build());

                builder.pool(poolBuilder.build());
            }

            //Custom tier structures chests
            if(SPAWN_BONUS_CHEST.equals(identifier)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(1f)) //chance 1 == 100%, 0.5 == 50%, 0 == 0%
                        .with(ItemEntry.builder(ModItems.RUBY_CRYSTAL))
                        .with(ItemEntry.builder(ModItems.DAGGER))
                        .with(ItemEntry.builder(ModItems.CLOTH_ARMOR))
                        .with(ItemEntry.builder(ModItems.BF_SWORD))
                        .with(ItemEntry.builder(ModItems.LONG_SWORD))
                        .with(ItemEntry.builder(ModItems.OLD_PICKAXE))
                        .with(ItemEntry.builder(ModItems.BASIC_BOOTS))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 1.0f)).build());

                builder.pool(poolBuilder.build());
            }
            if(TANNERY.equals(identifier)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.7f)) //chance 1 == 100%, 0.5 == 50%, 0 == 0%
                        .with(ItemEntry.builder(ModItems.CLOTH_ARMOR))
                        .with(ItemEntry.builder(ModItems.BASIC_BOOTS))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)).build());

                builder.pool(poolBuilder.build());
            }
            if(WEAPONSMITH.equals(identifier)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.7f)) //chance 1 == 100%, 0.5 == 50%, 0 == 0%
                        .with(ItemEntry.builder(ModItems.DAGGER))
                        .with(ItemEntry.builder(ModItems.LONG_SWORD))
                        .with(ItemEntry.builder(ModItems.BF_SWORD))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)).build());

                builder.pool(poolBuilder.build());
            }
            if(TOOLSMITH.equals(identifier)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.7f)) //chance 1 == 100%, 0.5 == 50%, 0 == 0%
                        .with(ItemEntry.builder(ModItems.OLD_PICKAXE))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 1.0f)).build());

                builder.pool(poolBuilder.build());
            }

        });
    }

}
