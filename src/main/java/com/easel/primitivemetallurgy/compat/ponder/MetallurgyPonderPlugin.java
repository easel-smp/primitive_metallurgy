package com.easel.primitivemetallurgy.compat.ponder;

import com.easel.primitivemetallurgy.block.ModBlock;
import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.resources.ResourceLocation;

import com.easel.primitivemetallurgy.primitivemetallurgy;

public class MetallurgyPonderPlugin implements PonderPlugin {

    public static void Register() {
        PonderIndex.addPlugin(new MetallurgyPonderPlugin());
    }

    @Override
    public String getModId() {
        return primitivemetallurgy.MODID;
    }

    @Override
    public void registerScenes(
            PonderSceneRegistrationHelper<ResourceLocation> helper) {

        helper.forComponents(ModBlock.Bloomery.getId())
                .addStoryBoard(
                        "bloomery/formation",
                        BloomeryScenes::Formation
                );

        helper.forComponents(ModBlock.Unfired_Chimney.getId())
                .addStoryBoard(
                        "bloomery/formation",
                        BloomeryScenes::ChimneyFormation
                );
    }
}