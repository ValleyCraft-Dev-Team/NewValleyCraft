package com.valleydevteam.valleycraft.datagen;

import com.valleydevteam.valleycraft.ValleyCraft;
import com.valleydevteam.valleycraft.content.ModBlocks;
import com.valleydevteam.valleycraft.content.ModItems;
import com.valleydevteam.valleycraft.util.Util;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.HashMap;

public class ModLangProvider extends LanguageProvider {
    public ModLangProvider(PackOutput output) {
        super(output, ValleyCraft.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        var autoLang = new AutoLang();

        for (var item : ModItems.values()) {
            autoLang.put(item.asItem(), Util.toText(item.getId()));
        }

        for (var block : ModBlocks.values()) {
            if (block.hasItem()) {
                autoLang.put(block.asItem(), Util.toText(block.getItem().getId()));
            } else {
                autoLang.put(block.get(), Util.toText(block.getId()));
            }
        }

        autoLang.put(ModBlocks.small_acacia_sapling.asItem(), "Acacia Seed");
        autoLang.put(ModBlocks.small_birch_sapling.asItem(), "Birch Seed");
        autoLang.put(ModBlocks.small_dark_oak_sapling.asItem(), "Dark Acorn Seed");
        autoLang.put(ModBlocks.small_oak_sapling.asItem(), "Acorn Seed");
        autoLang.put(ModBlocks.small_spruce_sapling.asItem(), "Pine Cone Seeds");

        autoLang.put(ModBlocks.cobblestone_rock_pile.asItem(), "Cobblestone Rock");
        autoLang.put(ModBlocks.deepslate_rock_pile.asItem(), "Deepslate Rock");
        autoLang.put(ModBlocks.dripstone_rock_pile.asItem(), "Dripstone Rock");
        autoLang.put(ModBlocks.endstone_rock_pile.asItem(), "Endstone Rock");
        autoLang.put(ModBlocks.netherrack_rock_pile.asItem(), "Netherrack Rock");

        autoLang.put(ModItems.transparent_lionfish.asItem(), "Translucent Bladefin");
        autoLang.put(ModItems.cooked_transparent_lionfish.asItem(), "Cooked Translucent Bladefin");

        autoLang.put(ModItems.cutlass.asItem(), "Ancient Ruined Cutlass");
        autoLang.put(ModItems.cutlass_restored.asItem(), "Ancient Restored Cutlass");
        autoLang.put(ModItems.cutlass_enhanced.asItem(), "Netherite Cutlass");
        autoLang.put(ModItems.dog_biscuit.asItem(), "Wolf Biscuit");
        autoLang.put(ModItems.cured_fish.asItem(), "Salt-Cured Fish");
        autoLang.put(ModItems.cured_flesh.asItem(), "Salt-Cured Meat");
        autoLang.put(ModItems.coral_knife_blue.asItem(), "Blue Coral-Scouring Knife");
        autoLang.put(ModItems.coral_knife_orange.asItem(), "Orange Coral-Scouring Knife");
        autoLang.put(ModItems.cattails.asItem(), "Reeds");
        autoLang.put(ModItems.belt.asItem(), "Pouch Belt");
        autoLang.put(ModItems.bow_leveled.asItem(), "Intricate Compound Bow");
        autoLang.put(ModItems.bow_shortbow.asItem(), "Shortbow");
        autoLang.put(ModItems.agitator.asItem(), "Fluid Agitator");
        autoLang.put(ModItems.dragonblossom_soup.asItem(), "Dragonbloom Soup");
        autoLang.put(ModItems.fairy_bottle.asItem(), "Bottle o' Fairy");
        autoLang.put(ModItems.horse_shoes.asItem(), "Horseshoes");
        autoLang.put(ModItems.disc_ancient_loop.asItem(), "Music Disc");

        autoLang.addAll();

        add("itemGroup.valleycraft", "ValleyCraft Tab");
        add("valleycraft.configuration.title", "ValleyCraft Configs");
        add("valleycraft.configuration.section.valleycraft.common.toml", "ValleyCraft Configs");
        add("valleycraft.configuration.section.valleycraft.common.toml.title", "ValleyCraft Configs");
    }

    private class AutoLang {
        final HashMap<Object, String> autoLang = new HashMap<>();

        void put(Object key, String text) {
            autoLang.put(key, text);
        }

        void addAll() {
            for (var lang : autoLang.entrySet()) {
                var object = lang.getKey();
                var text = lang.getValue();
                if (object instanceof Item item) {
                    add(item, text);
                }
                if (object instanceof Block item) {
                    add(item, text);
                }
                if (object instanceof String string) {
                    add(string, text);
                }
            }
        }
    }
}
