package com.valleydevteam.valleycraft.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import java.util.function.Supplier;

@FunctionalInterface
public interface ItemSupplier extends Supplier<ItemLike> {
    default Item getItem() {
        return get().asItem();
    }
}
