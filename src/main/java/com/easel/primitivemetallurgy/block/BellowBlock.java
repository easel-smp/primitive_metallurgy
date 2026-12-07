package com.easel.primitivemetallurgy.block;

import com.easel.primitivemetallurgy.processing.IBloomeryAttachment;
import com.easel.primitivemetallurgy.processing.BloomeryCapabilities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class BellowBlock extends Block implements IBloomeryAttachment {

    public BellowBlock(Properties properties) {
        super(properties);
    }

    public Direction FindBloomery(BlockPlaceContext context){
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos neighborPos = context.getClickedPos().relative(direction);
            BlockState neighborState = context.getLevel().getBlockState(neighborPos);
            Block neighborBlock = neighborState.getBlock();

            if (neighborBlock instanceof BloomeryBlock bloomery) {
                return direction;
            }
        }

        return context.getHorizontalDirection().getOpposite();
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(BlockStateProperties.HORIZONTAL_FACING, this.FindBloomery(context));
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    private static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;


    @Override
    public Set<ResourceLocation> GetCapabilities() {
        return Set.of(BloomeryCapabilities.FORCED_AIR);
    }


}
