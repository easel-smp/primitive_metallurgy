package com.easel.primitivemetallurgy.client;

import com.easel.primitivemetallurgy.client.screen.BloomeryScreen;
import com.easel.primitivemetallurgy.compat.ponder.MetallurgyPonderPlugin;
import com.easel.primitivemetallurgy.menu.ModMenus;
import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(
        modid = primitivemetallurgy.MODID,
        value = Dist.CLIENT
)
public class ClientEvents {
    @SubscribeEvent
    public static void RegisterScreens(RegisterMenuScreensEvent event) {
        event.register(
                ModMenus.BLOOMERY.get(),
                BloomeryScreen::new
        );
    }


    @SubscribeEvent
    public static void ClientSetup(FMLClientSetupEvent event) {
        if (ModList.get().isLoaded("ponder")) {
            MetallurgyPonderPlugin.Register();
        }
    }
}

