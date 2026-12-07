package com.easel.primitivemetallurgy;

import com.easel.primitivemetallurgy.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTaps {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(
                    Registries.CREATIVE_MODE_TAB,
                    primitivemetallurgy.MODID
            );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> METALLURGY =
            TABS.register("metallurgy", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.primitivemetallurgy"))
                    .icon(() -> new ItemStack(ModItems.clayBucket.get()))
                    .displayItems((parameters, output) -> {
                        ModItems.ITEMS.getEntries().forEach(item -> {
                            output.accept(item.get());
                        });
                    })
                    .build()
            );
}
