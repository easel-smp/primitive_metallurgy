package com.easel.primitivemetallurgy.item;

import com.easel.primitivemetallurgy.block.ModBlock;
import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(primitivemetallurgy.MODID);

    public static final DeferredItem<BlockItem> bloomery = ITEMS.register(
            "bloomery",
            () -> new BlockItem(
                    ModBlock.Bloomery.get(),
                    new Item.Properties()
            )
    );

    public  static final DeferredItem<Item> crudeCopper = ITEMS.register(
            "crude_copper",
            () -> new Item(
                    new Item.Properties()
            )
    );

    public  static final DeferredItem<Item> unfiredClayBucket = ITEMS.register(
            "unfired_clay_bucket",
            () -> new Item(
                    new Item.Properties().stacksTo(1)
            )
    );

    public  static final DeferredItem<Item> clayBucket = ITEMS.register(
            "clay_bucket",
            () -> new ClayBucket(
                    Fluids.EMPTY,
                    new Item.Properties().stacksTo(1)
            )
    );
    public  static final DeferredItem<Item> clayWaterBucket = ITEMS.register(
            "clay_water_bucket",
            () -> new ClayWaterBucketItem(
                    Fluids.WATER,
                    new Item.Properties().stacksTo(1)
            )
    );

    public static final DeferredItem<BlockItem> Unfired_chimney =
            ITEMS.registerSimpleBlockItem("unfired_chimney", ModBlock.Unfired_Chimney);
    public static final DeferredItem<BlockItem> Chimney =
            ITEMS.registerSimpleBlockItem("chimney", ModBlock.Chimney);

    public static final DeferredItem<BlockItem> Bellow =
            ITEMS.registerSimpleBlockItem("bellow", ModBlock.Bellow);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }


}
