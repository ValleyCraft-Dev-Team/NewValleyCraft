package com.valleydevteam.valleycraft.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class UrnBlock extends BlockWithWater {

    public static Properties defaultProps() {
        return Properties.of().sound(SoundType.DECORATED_POT).instabreak().pushReaction(PushReaction.POPPED).noOcclusion();
    }

    private static final VoxelShape SHAPE = Block.column(10.0, 0.0, 13.0);

    public UrnBlock(Properties props) {
        super(props);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
