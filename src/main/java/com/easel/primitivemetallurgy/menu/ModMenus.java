package com.easel.primitivemetallurgy.menu;

import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }

    public static final DeferredRegister<MenuType<?>> REGISTER = DeferredRegister.create(
            Registries.MENU,
            primitivemetallurgy.MODID
    );

    public static final DeferredHolder<MenuType<?>, MenuType<BloomeryMenu>>
            BLOOMERY = REGISTER.register(
            "bloomery",
            () -> new MenuType<>(
                    BloomeryMenu::new,
                    FeatureFlags.DEFAULT_FLAGS
                )
            );
}
