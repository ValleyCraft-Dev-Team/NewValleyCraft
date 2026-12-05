package com.valleydevteam.valleycraft.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DepletedConduitBlock extends BlockWithWater {

    private static final VoxelShape SHAPE = cube(6.0);

    public static Properties defaultProps() {
        return Properties.of()
                .mapColor(MapColor.COLOR_LIGHT_GRAY)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.HAT)
                .strength(3.0F)
                .noOcclusion();
    }

    public DepletedConduitBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
