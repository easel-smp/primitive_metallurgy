package com.easel.primitivemetallurgy.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import java.util.List;

public class BloomeryRecipeSerializer implements RecipeSerializer<BloomeryRecipe> {
    @Override
    public MapCodec<BloomeryRecipe> codec() {
        return CODEC;
    }

    public static final MapCodec<BloomeryRecipe> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(

                    CountedIngredient.CODEC.listOf()
                            .fieldOf("ingredients")
                            .forGetter(BloomeryRecipe::getCountedIngredients),

                    ItemStack.CODEC
                            .fieldOf("result")
                            .forGetter(BloomeryRecipe::getResult),

                    Codec.intRange(1, Integer.MAX_VALUE)
                            .fieldOf("duration")
                            .forGetter(BloomeryRecipe::getDuration),

                    ResourceLocation.CODEC.listOf()
                            .optionalFieldOf("requirements", List.of())
                            .forGetter(BloomeryRecipe::getRequirements)

            ).apply(instance, BloomeryRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, BloomeryRecipe>
            STREAM_CODEC = StreamCodec.composite(
            CountedIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()),
            BloomeryRecipe::getCountedIngredients,

            ItemStack.STREAM_CODEC,
            BloomeryRecipe::getResult,

            ByteBufCodecs.VAR_INT,
            BloomeryRecipe::getDuration,

            ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs.list()),
            BloomeryRecipe::getRequirements,

            BloomeryRecipe::new
    );

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, BloomeryRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
