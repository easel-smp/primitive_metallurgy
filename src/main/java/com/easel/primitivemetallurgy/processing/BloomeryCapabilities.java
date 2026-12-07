package com.easel.primitivemetallurgy.processing;

import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.resources.ResourceLocation;

public final class BloomeryCapabilities {

    public static final ResourceLocation FORCED_AIR =
            ResourceLocation.fromNamespaceAndPath(
                    primitivemetallurgy.MODID, "forced_air");

    public static final ResourceLocation MELTING =
            ResourceLocation.fromNamespaceAndPath(
                    primitivemetallurgy.MODID, "melting");

    private BloomeryCapabilities() {}
}
