package com.easel.primitivemetallurgy.block;

import com.easel.primitivemetallurgy.processing.IBloomeryAttachment;
import com.easel.primitivemetallurgy.processing.BloomeryCapabilities;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import java.util.Set;

public class ChimneyBlock extends Block implements IBloomeryAttachment {
    public ChimneyBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void OnBatchCompleted(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if(state.is(ModBlock.Unfired_Chimney)){
            level.setBlockAndUpdate(
                    pos,
                    ModBlock.Chimney.get().defaultBlockState()
            );
        }

        System.out.print("chimney");
    }


    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {
    }

    @Override
    public Set<ResourceLocation> GetCapabilities() {
        return Set.of(BloomeryCapabilities.MELTING);
    }
}
