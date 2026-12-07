package com.easel.primitivemetallurgy.tags;

import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static final TagKey<Item> QUENCHABLE = TagKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(
                    primitivemetallurgy.MODID, "quenchable")
    );
}
