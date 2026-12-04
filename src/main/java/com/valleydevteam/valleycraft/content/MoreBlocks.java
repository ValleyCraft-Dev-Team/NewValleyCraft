package com.valleydevteam.valleycraft.content;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;

import java.util.function.Function;
import java.util.function.Supplier;

interface MoreBlocks {
    BlockBehaviour.StateArgumentPredicate<AABB> NEAR_PLANE_INTERSECTS_OUTLINE = (state, level, blockPos, nearPlaneBox) -> {
        for (AABB outlineBox : state.getOcclusionShape().toAabbs()) {
            if (outlineBox.move(blockPos).intersects(nearPlaneBox)) {
                return true;
            }
        }

        return false;
    };

    static BlockBehaviour.Properties copy(Block block) {
        return BlockBehaviour.Properties.ofFullCopy(block);
    }

    static BlockBehaviour.Properties blockProps() {
        return BlockBehaviour.Properties.of();
    }

    static Item.Properties itemProps() {
        return new Item.Properties();
    }

    static Supplier<Item.Properties> item() {
        return Item.Properties::new;
    }

    static Function<BlockBehaviour.Properties, Block> block() {
        return Block::new;
    }

    static Function<BlockBehaviour.Properties, Block> stair(ModBlocks block) {
        return p -> new StairBlock(block.get().defaultBlockState(), p);
    }

    static BlockBehaviour.Properties stairProps(Block base) {
        return BlockBehaviour.Properties.ofFullCopy(base).isViewBlocking(NEAR_PLANE_INTERSECTS_OUTLINE);
    }

    static BlockBehaviour.Properties slab(Block base) {
        return BlockBehaviour.Properties.ofFullCopy(base).isViewBlocking(NEAR_PLANE_INTERSECTS_OUTLINE);
    }

    static BlockBehaviour.Properties leavesProps(SoundType soundType) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .strength(0.2F)
                .randomTicks()
                .sound(soundType)
                .noOcclusion()
                .isValidSpawn(Blocks::ocelotOrParrot)
                .isSuffocating(MoreBlocks::never)
                .ignitedByLava()
                .pushReaction(PushReaction.POPPED)
                .isRedstoneConductor(MoreBlocks::never);
    }

    static BlockBehaviour.Properties saplingProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .randomTicks()
                .instabreak()
                .sound(SoundType.GRASS)
                .pushReaction(PushReaction.POPPED);
    }
    static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }
}
