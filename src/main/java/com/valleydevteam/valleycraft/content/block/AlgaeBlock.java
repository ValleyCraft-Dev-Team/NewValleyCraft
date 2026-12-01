package com.valleydevteam.valleycraft.content.block;

import net.minecraft.world.level.block.LilyPadBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class AlgaeBlock extends LilyPadBlock {

    public static Properties defaultProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).instabreak().sound(SoundType.LILY_PAD).noOcclusion().noCollision().pushReaction(PushReaction.POPPED);
    }

    public AlgaeBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
