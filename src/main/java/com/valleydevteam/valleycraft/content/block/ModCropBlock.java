package com.valleydevteam.valleycraft.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class ModCropBlock extends CropBlock {

    public static Properties defaultProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .randomTicks()
                .instabreak()
                .sound(SoundType.CROP)
                .pushReaction(PushReaction.POPPED);
    }

    protected final VoxelShape[] shapes;
    protected boolean useShape;

    public ModCropBlock(Properties properties) {
        super(properties);
        shapes = new VoxelShape[getMaxAge()+1];
    }

    /** Generate shape size
     * @param size - width and length
     * @param scale - height scale */
    public ModCropBlock genSize(float size, float scale) {
        useShape = true;
        for (int i = 0; i < shapes.length; i++) {
            shapes[i] = column(size, 0f, (i+1f)*2f*scale);
        }
        return this;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return useShape ? shapes[getAge(state)] : super.getShape(state, level, pos, context);
    }
}
