package com.valleydevteam.valleycraft.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RopeHorizontalBlock extends AbstractRopeBlock {

    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;
    
    protected static final VoxelShape Z_SHAPE = Block.box(6.5, 6.5, 0.0, 9.5, 9.5, 16.0);
    protected static final VoxelShape X_SHAPE = Block.box(0.0, 6.5, 6.5, 16.0, 9.5, 9.5);

    public RopeHorizontalBlock(Properties props) {
        super(props);
    }

    @Override
    public int tryCollectRope(Level level, BlockState state, BlockPos pos) {
        var axis = state.getValue(AXIS);

        var blockPosEnd = pos.mutable();
        var blockNegEnd = pos.mutable();

        for (int i = 0; i < PLACE_LENGTH; i++) {
            var positive = axis.getPositive();
            var negative = axis.getNegative();

            if (blockPosEnd != null) {
                blockPosEnd.move(positive);
                var block = level.getBlockState(blockPosEnd);
                if (!(block.getBlock() instanceof HorizontalBlock && block.getValue(AXIS) == axis)) {
                    if (block.isAir()) {
                        level.setBlock(blockPosEnd.move(negative), Blocks.AIR.defaultBlockState(), UPDATE_ALL);
                        return 0;
                    } else if (block.isFaceSturdy(level, blockPosEnd, negative)) {
                        blockPosEnd = null;
                    }
                }
            }

            if (blockNegEnd != null) {
                blockNegEnd.move(negative);
                var block = level.getBlockState(blockNegEnd);
                if (!(block.getBlock() instanceof HorizontalBlock && block.getValue(AXIS) == axis)) {
                    if (block.isAir()) {
                        level.setBlock(blockNegEnd.move(positive), Blocks.AIR.defaultBlockState(), UPDATE_ALL);
                        return 0;
                    } else if (block.isFaceSturdy(level, blockNegEnd, positive)) {
                        blockNegEnd = null;
                    }
                }
            }

            if (blockPosEnd == null && blockNegEnd == null) {
                return -1;
            }
        }

        return -1;
    }

    @Override
    protected BlockState newDefaultState() {
        return super.newDefaultState().setValue(AXIS, Direction.Axis.X);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(AXIS) == Direction.Axis.X ? X_SHAPE : Z_SHAPE;
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return switch (rotation) {
            case COUNTERCLOCKWISE_90, CLOCKWISE_90 -> switch (state.getValue(AXIS)) {
                case Z -> state.setValue(AXIS, Direction.Axis.Z);
                case X -> state.setValue(AXIS, Direction.Axis.X);
                default -> state;
            };
            default -> state;
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder.add(AXIS));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        var axis = ctx.getClickedFace().getAxis();
        if (axis.isVertical()) return null;
        return super.getStateForPlacement(ctx).setValue(AXIS, axis);
    }

    @Override
    public boolean isVertical() {
        return false;
    }
}
