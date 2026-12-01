package com.valleydevteam.valleycraft.util;

import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

@FunctionalInterface
public interface BlockSupplier extends Supplier<Block> {
}
