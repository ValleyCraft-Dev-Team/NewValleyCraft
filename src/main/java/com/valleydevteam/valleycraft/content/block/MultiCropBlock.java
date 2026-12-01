package com.valleydevteam.valleycraft.content.block;

import net.minecraft.world.level.ItemLike;

import java.util.function.Supplier;

public class MultiCropBlock extends ModCropBlock {

    private final Supplier<ItemLike> seedItem;

    public MultiCropBlock(Properties properties, Supplier<ItemLike> seedItem) {
        super(properties);
        this.seedItem = seedItem;
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return seedItem.get();
    }
}
