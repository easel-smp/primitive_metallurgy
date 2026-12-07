package com.easel.primitivemetallurgy.block;

import com.easel.primitivemetallurgy.blockentity.BloomeryBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;

public class BloomeryBlock extends Block implements EntityBlock {

    public BloomeryBlock(Properties properties, int maxBatchSize) {
        super(properties);
        this.maxBatchSize = maxBatchSize;

        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(BlockStateProperties.LIT, false)
                        .setValue(BlockStateProperties.FACING, Direction.NORTH)
                        .setValue(FIRED, false)
        );
    }

    private final int maxBatchSize;

    public int GetBatchSize(){
        return maxBatchSize;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {

        builder.add(LIT);
        builder.add(FACING);
        builder.add(FIRED);
    }

    public  static  final BooleanProperty LIT = BlockStateProperties.LIT;
    public  static  final DirectionProperty FACING = BlockStateProperties.FACING;

    public static final BooleanProperty FIRED =
            BooleanProperty.create("fired");

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if(level.getBlockEntity(pos) instanceof BloomeryBlockEntity bloomery){
            bloomery.CompleteBatch();
        }
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new BloomeryBlockEntity(blockPos, blockState);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide) {
            if (level.getBlockEntity(pos) instanceof BloomeryBlockEntity bloomery) {
                player.openMenu(bloomery);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if(stack.is(Tags.Items.TOOLS_IGNITER)){
            if (!level.isClientSide){
                if(level.getBlockEntity(pos) instanceof BloomeryBlockEntity bloomery){
                    if(bloomery.TryStartBatch()){
                        System.out.print(bloomery.GetCapabilities());
                        stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                        return ItemInteractionResult.sidedSuccess(level.isClientSide);
                    }
                }
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(FIRED, true)
                .setValue(BlockStateProperties.LIT, false)
                .setValue(BlockStateProperties.FACING,
                        context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos,
                            BlockState newState, boolean movedByPiston) {
        if(!level.isClientSide && state.getBlock() != newState.getBlock() && level.getBlockEntity(pos) instanceof BloomeryBlockEntity bloomery){
            Containers.dropContents(level, pos, bloomery);
            super.onRemove(state, level, pos, newState, movedByPiston);
        }
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        super.neighborChanged(state, level, pos,
                neighborBlock, neighborPos, movedByPiston);

        if (!level.isClientSide &&
                level.getBlockEntity(pos) instanceof BloomeryBlockEntity bloomery) {
            bloomery.UpdateAttachments();
        }
    }
}
