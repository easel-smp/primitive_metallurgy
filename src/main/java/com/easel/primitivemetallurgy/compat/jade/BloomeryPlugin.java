package com.easel.primitivemetallurgy.compat.jade;

import com.easel.primitivemetallurgy.block.BloomeryBlock;
import com.easel.primitivemetallurgy.blockentity.BloomeryBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class BloomeryPlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(
                new BloomeryComponentProvider(),
                BloomeryBlockEntity.class
        );
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(
                new BloomeryComponentProvider(),
                BloomeryBlock.class
        );
    }
}