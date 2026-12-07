package com.easel.primitivemetallurgy.blockentity;

import com.easel.primitivemetallurgy.block.ModBlock;
import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY =
        DeferredRegister.create(
            Registries.BLOCK_ENTITY_TYPE,
            primitivemetallurgy.MODID
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY.register(eventBus);
    }

    public static final DeferredHolder<
            BlockEntityType<?>,
            BlockEntityType<BloomeryBlockEntity>>
            BLOOMERY = BLOCK_ENTITY.register(
            "primitive_bloomery",
            () -> BlockEntityType.Builder.of(
                    BloomeryBlockEntity::new,
                    ModBlock.Bloomery.get()
            ).build(null)
    );
}
