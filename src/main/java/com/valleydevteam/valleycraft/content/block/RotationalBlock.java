package com.valleydevteam.valleycraft.content.block;

import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.RotationSegment;

/**
 * Commonly used for blocks with facing. Overriding the method such as
 * createBlockStateDefinition and getPlacementState without calling the subclass method
 * 'super.createBlockStateDefinition()' is prone to break block's rotation.
 * <p>
 * DON'T COPY THIS CLASS! Just extend it.
 */
public class RotationalBlock extends Block {

    public static final int MAX = RotationSegment.getMaxSegmentIndex();
    public static final int ROTATIONS = MAX + 1;
    public static final IntegerProperty ROTATION = BlockStateProperties.ROTATION_16;

    public RotationalBlock(Properties props) {
        super(props);
        registerDefaultState();
    }

    /** A common method to set its default state. */
    protected final void registerDefaultState() {
        registerDefaultState(newDefaultState(0));
    }

    /** A common method to get a new default state. */
    protected BlockState newDefaultState(int rotation) {
        return stateDefinition.any().setValue(ROTATION, rotation);
    }

    /** Please call this subclass method to append facing property: <code>super.appendProperties(builder)</code> */
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ROTATION);
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(ROTATION, rotation.rotate(state.getValue(ROTATION), ROTATIONS));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(ROTATION, mirror.mirror(state.getValue(ROTATION), ROTATIONS));
    }

    /**
     * Override {@link getRotation(BlockPlaceContext)} if you only modify
     * face direction placement.
     */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx).setValue(ROTATION, getRotation(ctx));
    }

    /** Override this method for custom rotation. */
    protected int getRotation(BlockPlaceContext ctx) {
        return RotationSegment.convertToSegment(ctx.getRotation());
    }
}