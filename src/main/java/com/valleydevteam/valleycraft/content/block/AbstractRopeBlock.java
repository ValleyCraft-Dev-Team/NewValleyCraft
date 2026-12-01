package com.valleydevteam.valleycraft.content.block;

import com.mojang.datafixers.util.Either;
import com.valleydevteam.valleycraft.content.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;

public abstract class AbstractRopeBlock extends BlockWithWater {

    public static BlockBehaviour.Properties defaultProps() {
        return BlockBehaviour.Properties.of().noCollision().pushReaction(PushReaction.POPPED).noOcclusion().sound(SoundType.WOOL);
    }

    public static final int PLACE_LENGTH = 64;

    public AbstractRopeBlock(Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!player.isShiftKeyDown()) return super.useWithoutItem(state, level, pos, player, hitResult);
        var s = tryCollectRope(level, state, pos);
        if (s >= 0) {
            if (s == 0) giveItem(player);
            return InteractionResult.SUCCESS;
        }
        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!player.isShiftKeyDown()) return super.useWithoutItem(state, level, pos, player, hitResult);
        var s = tryCollectRope(level, state, pos);
        if (s >= 0) {
            if (s == 0) giveItem(player);
            return InteractionResult.SUCCESS;
        }
        return super.useWithoutItem(state, level, pos, player, hitResult);
    }

    public void giveItem(Player player) {
        player.addItem(ModItems.rope_bundle.getStack());
    }

    /** Shift left click to collect rope
     * -1 is failure
     * 0 is success
     * 1 is success without item drop*/
    public abstract int tryCollectRope(Level level, BlockState state, BlockPos pos);

    public abstract boolean isVertical();

    public boolean isHorizontal() {
        return !isVertical();
    }
}
