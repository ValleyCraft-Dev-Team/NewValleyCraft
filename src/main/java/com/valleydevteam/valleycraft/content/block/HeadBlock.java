package com.valleydevteam.valleycraft.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HeadBlock extends HorizontalBlockWithWater {

    public static Properties defaultProps() {
        return BlockBehaviour.Properties.of().strength(1.0F).pushReaction(PushReaction.POPPED).noOcclusion();
    }

    private static final VoxelShape SHAPE = Block.column(8.0, 0.0, 8.0);

    public HeadBlock(Properties props) {
        super(props);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
