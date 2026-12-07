package com.easel.primitivemetallurgy.compat.jade;

import com.easel.primitivemetallurgy.blockentity.BloomeryBlockEntity;
import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class BloomeryComponentProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {

    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        if (blockAccessor.getBlockEntity() instanceof BloomeryBlockEntity bloomery) {
            CompoundTag data = blockAccessor.getServerData();
            if (data.contains("RemainingTicks")) {
                long remaining = data.getLong("RemainingTicks");

                if (remaining > 0) {
                    iTooltip.add(Component.literal(
                            "Remaining: " + (remaining / 20.0) + " seconds"
                    ));
                }
            }
        }
    }


    @Override
    public ResourceLocation getUid() {
        return ResourceLocation.fromNamespaceAndPath(
                primitivemetallurgy.MODID,
                "bloomery_status"
        );
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof BloomeryBlockEntity bloomery) {
            data.putLong("RemainingTicks", bloomery.GetRemainingTicks());
        }
    }
}
