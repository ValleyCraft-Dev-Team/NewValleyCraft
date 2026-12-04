package com.valleydevteam.valleycraft.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public class AppleLeavesBlock extends TintedParticleLeavesBlock implements BonemealableBlock {

    public static final BooleanProperty APPLE = BooleanProperty.create("apple");

    public AppleLeavesBlock(Properties properties) {
        super(0.01f, properties);
        registerDefaultState(defaultBlockState().setValue(APPLE, false));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(APPLE)) {
            if (level instanceof ServerLevel serverLevel) {
                for (int i = 0, s = 1 + serverLevel.getRandom().nextInt(3); i < s; ++i) {
                    popResourceFromFace(serverLevel, pos, hitResult.getDirection(), Items.APPLE.getDefaultInstance());
                }
                serverLevel.playSound(
                        null, pos, SoundEvents.CAVE_VINES_PICK_BERRIES, SoundSource.BLOCKS,
                        1.0F, 0.8F + serverLevel.getRandom().nextFloat() * 0.4F
                );
                var newState = state.setValue(APPLE, false);
                serverLevel.setBlock(pos, newState, UPDATE_CLIENTS);
                serverLevel.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, newState));
            }

            return InteractionResult.SUCCESS;
        } else {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(APPLE);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        return !state.getValue(APPLE);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        level.setBlock(pos, state.setValue(APPLE, true), UPDATE_CLIENTS);
    }
}
