package com.valleydevteam.valleycraft.content;

import com.valleydevteam.valleycraft.util.BlockSupplier;
import com.valleydevteam.valleycraft.util.ItemSupplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public record BlockLoot(Type type, Supplier<?>... args) {
    public static BlockLoot noLoot() {
        return new BlockLoot(Type.noLoot);
    }

    public static BlockLoot selfDrop() {
        return new BlockLoot(Type.self);
    }

    public static BlockLoot def() {
        return new BlockLoot(Type.def);
    }

    public static BlockLoot manual() {
        return new BlockLoot(Type.manual);
    }

    public static BlockLoot crop(BlockSupplier block, ItemSupplier drop) {
        return new BlockLoot(Type.crop, block, drop);
    }

    public static BlockLoot cropSeed(BlockSupplier block, ItemSupplier drop, ItemSupplier seed) {
        return new BlockLoot(Type.cropSeed, block, drop, seed);
    }

    public BlockLoot(Type type) {
        this(type, new Supplier[] {});
    }

    public Block getBlock(int i) {
        return ((BlockSupplier)args[i]).get();
    }

    public Item getItem(int i) {
        return ((ItemSupplier)args[i]).getItem();
    }

    public enum Type {
        def,
        noLoot,
        self,
        manual,
        crop,
        cropSeed
    }
}
