package com.easel.primitivemetallurgy.event;

import com.easel.primitivemetallurgy.block.ModBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class BloomeryFormation {

    @SubscribeEvent
    public static void onFormation(PlayerInteractEvent.RightClickBlock event){
        var player = event.getEntity();
        var level = event.getLevel();
        var pos = event.getPos();

        if (level.isClientSide())
            return;

        // Check if the player is crouching
        if (!player.isShiftKeyDown())
            return;

        if (!event.getItemStack().is(ItemTags.SHOVELS))
            return;

        if (level.getBlockState(pos).is(Blocks.CLAY) && level.getBlockState(pos.above()).is(Blocks.CLAY)){

            event.getItemStack().hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
            FormBloomery(level, player, pos);
        }
        else if(level.getBlockState(pos).is(Blocks.CLAY) && level.getBlockState(pos.below()).is(ModBlock.Bloomery)){
            event.getItemStack().hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
            FormChimney(level, player, pos);
        }

    }

    private static void FormBloomery(Level level, Player player, BlockPos pos){
        level.setBlockAndUpdate(pos.above(), Blocks.AIR.defaultBlockState());


        level.setBlockAndUpdate(
                pos,
                ModBlock.Bloomery.get().defaultBlockState()
                        .setValue(
                                BlockStateProperties.FACING,
                                player.getDirection().getOpposite()
                        )
        );
    }

    private static void FormChimney(Level level, Player player, BlockPos pos){
        level.setBlockAndUpdate(pos.above(), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(pos, ModBlock.Unfired_Chimney.get().defaultBlockState());

    }

}
