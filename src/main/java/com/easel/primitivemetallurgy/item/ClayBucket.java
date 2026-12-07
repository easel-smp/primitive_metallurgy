package com.easel.primitivemetallurgy.item;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class ClayBucket extends BucketItem {
    public ClayBucket(Fluid content, Properties properties) {
        super(content, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        BlockHitResult hit = getPlayerPOVHitResult(
                level, player, ClipContext.Fluid.SOURCE_ONLY);

        if (hit.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hit.getBlockPos();
            if (!level.mayInteract(player, pos) ||
                    !player.mayUseItemAt(pos, hit.getDirection(), stack)) {
                return InteractionResultHolder.fail(stack);
            }
            BlockState state = level.getBlockState(pos);
            FluidState fluid = level.getFluidState(pos);

            if (fluid.is(FluidTags.WATER) && fluid.isSource()) {
                if (state.getBlock() instanceof BucketPickup pickup) {
                    ItemStack collected = pickup.pickupBlock(
                            player, level, pos, state
                    );

                    if (!collected.isEmpty()) {
                        level.playSound(
                                player, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1F, 1F
                        );
                        return InteractionResultHolder.sidedSuccess(
                                new ItemStack(ModItems.clayWaterBucket.get()),
                                level.isClientSide
                        );
                    }
                }
            }
        }
        return InteractionResultHolder.pass(stack);
    }
}
