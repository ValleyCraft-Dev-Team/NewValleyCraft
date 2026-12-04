package com.valleydevteam.valleycraft.content.worldgen;

import com.valleydevteam.valleycraft.ValleyCraft;
import com.valleydevteam.valleycraft.util.IdProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;

public enum ModFeatures implements IdProvider {
    apple_tree;

    private final ResourceKey<Feature> feature;

    ModFeatures() {
        feature = ResourceKey.create(Registries.FEATURE, ValleyCraft.makeId(name()));
    }

    public static void init() {

    }

    public ResourceKey<Feature> get() {
        return this.feature;
    }

    @Override
    public Identifier getId() {
        return feature.identifier();
    }
}
