package com.easel.primitivemetallurgy.item;

import com.easel.primitivemetallurgy.tags.ModTags;
import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.foundation.recipe.RecipeApplier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.fml.ModList;

public class ClayWaterBucketItem extends BucketItem {

    public ClayWaterBucketItem(Fluid content, Properties properties) {
        super(content, properties);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 40;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level, Player player, InteractionHand hand) {

        ItemStack bucket = player.getItemInHand(hand);

        InteractionHand otherHand = hand == InteractionHand.MAIN_HAND
                ? InteractionHand.OFF_HAND
                : InteractionHand.MAIN_HAND;

        ItemStack target = player.getItemInHand(otherHand);

        if (ModList.get().isLoaded("create")
                && target.is(ModTags.QUENCHABLE)) {

            player.startUsingItem(hand);
            return InteractionResultHolder.consume(bucket);
        }

        var result = super.use(level, player, hand);

        if (result.getObject().is(Items.BUCKET)) {
            return new InteractionResultHolder<>(
                    result.getResult(),
                    new ItemStack(ModItems.clayBucket.get())
            );
        }

        return result;
    }

    @Override
    public ItemStack finishUsingItem(
            ItemStack stack, Level level, LivingEntity entity) {

        if (level.isClientSide || !(entity instanceof Player player)) {
            return stack;
        }

        BlockHitResult hit = getPlayerPOVHitResult(
                level, player, ClipContext.Fluid.SOURCE_ONLY
        );

        InteractionHand hand = player.getUsedItemHand();
        InteractionHand otherHand = hand == InteractionHand.MAIN_HAND
                ? InteractionHand.OFF_HAND
                : InteractionHand.MAIN_HAND;
        ItemStack mold = player.getItemInHand(otherHand);

        var recipe = AllRecipeTypes.SPLASHING.find(
                new SingleRecipeInput(mold),
                level
        );

        if (recipe.isEmpty()) {
            return stack;
        }

        var results = RecipeApplier.applyRecipeOn(
                level,
                mold.copyWithCount(1),
                recipe.get().value(),
                true
        );

        mold.shrink(1);

        for (ItemStack result : results) {
            if (!player.getInventory().add(result)) {
                player.drop(result, false);
            }
        }

        return stack;
    }
}
