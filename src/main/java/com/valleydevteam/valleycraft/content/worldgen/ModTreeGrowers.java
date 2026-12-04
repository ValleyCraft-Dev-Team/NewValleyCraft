package com.valleydevteam.valleycraft.content.worldgen;

import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;

public interface ModTreeGrowers {
    TreeGrower apple_tree_grower = new TreeGrower("vc_apple_tree", WeightedList.of(ModFeatures.apple_tree.get()), WeightedList.of(), WeightedList.of(), ModFeatures.apple_tree.get());

    static void init() {

    }
}
