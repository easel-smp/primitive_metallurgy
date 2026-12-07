package com.easel.primitivemetallurgy.processing;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import java.util.Set;

public interface IBloomeryAttachment {
    Set<ResourceLocation> GetCapabilities();

    default void OnBatchCompleted(Level level, BlockPos pos) {}
}
