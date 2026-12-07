package com.easel.primitivemetallurgy.block;

import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlock {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(primitivemetallurgy.MODID);

    public static final DeferredBlock<Block> Bloomery =
            BLOCKS.register("bloomery",
                    () -> new BloomeryBlock(BlockBehaviour.Properties.ofFullCopy(
                            Blocks.BLAST_FURNACE
                    ).strength(0.6F, 2.0F).requiresCorrectToolForDrops().noOcclusion(), 1)
            );

    public  static  final DeferredBlock<Block> Unfired_Chimney =
            BLOCKS.register("unfired_chimney",
                    () -> new ChimneyBlock(BlockBehaviour.Properties.ofFullCopy(
                            Blocks.TERRACOTTA
                        ).strength(0.6F, 2F).requiresCorrectToolForDrops().noOcclusion()
                    )
            );

    public  static  final DeferredBlock<Block> Chimney =
            BLOCKS.register("chimney",
                    () -> new ChimneyBlock(BlockBehaviour.Properties.ofFullCopy(
                            Blocks.TERRACOTTA
                        ).strength(0.6F, 2F).requiresCorrectToolForDrops().noOcclusion()
                    )
            );

    public  static  final DeferredBlock<Block> Bellow =
            BLOCKS.register("bellow",
                    () -> new BellowBlock(BlockBehaviour.Properties.ofFullCopy(
                            Blocks.SPRUCE_PLANKS
                            ).strength(0.6F, 2F).requiresCorrectToolForDrops().noOcclusion()
                    )
            );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
