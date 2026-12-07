package com.easel.primitivemetallurgy.compat.ponder;

import com.easel.primitivemetallurgy.block.ModBlock;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

public class BloomeryScenes {

    public static void Formation(
            SceneBuilder scene,
            SceneBuildingUtil util) {

        scene.title("bloomery_formation", "Forming a Bloomery");
        scene.configureBasePlate(0, 0, 5);
        scene.showBasePlate();

        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos top = bottom.above();

        scene.idle(20);

        // Show the lower clay block
        scene.world().showSection(
                util.select().position(bottom),
                Direction.DOWN
        );

        scene.idle(15);

        // Show the upper clay block
        scene.world().showSection(
                util.select().position(top),
                Direction.DOWN
        );

        scene.overlay().showText(70)
                .text("Place two clay blocks on top of each other.")
                .pointAt(util.vector().centerOf(top))
                .attachKeyFrame()
                .placeNearTarget();

        scene.idle(80);

        // Demonstrate the shovel interaction
        scene.overlay().showControls(
                        util.vector().blockSurface(
                                bottom, Direction.WEST
                        ),
                        Pointing.DOWN,
                        70
                )
                .withItem(new ItemStack(Items.WOODEN_SHOVEL))
                .rightClick()
                .whileSneaking();

        scene.overlay().showText(70)
                .text("Sneak and right-click the lower block with a shovel.")
                .pointAt(util.vector().centerOf(bottom))
                .attachKeyFrame()
                .placeNearTarget();

        scene.idle(80);

        // Form the bloomery
        scene.world().setBlock(
                top,
                Blocks.AIR.defaultBlockState(),
                true
        );

        scene.world().setBlock(
                bottom,
                ModBlock.Bloomery.get().defaultBlockState(),
                true
        );

        scene.idle(15);

        scene.overlay().showText(70)
                .text("The bloomery is now ready to use.")
                .pointAt(util.vector().centerOf(bottom))
                .attachKeyFrame()
                .placeNearTarget();

        scene.idle(80);

        scene.markAsFinished();
    }

    public static void ChimneyFormation(
            SceneBuilder scene,
            SceneBuildingUtil util) {

        scene.title("chimney_formation", "Forming a Chimney");
        scene.configureBasePlate(0, 0, 5);
        scene.showBasePlate();

        BlockPos bottom = new BlockPos(2, 1, 2);
        BlockPos chimney = bottom.above();

        scene.world().setBlock(
                bottom,
                ModBlock.Bloomery.get().defaultBlockState(),
                false
        );

        scene.idle(20);

        scene.world().showSection(
                util.select().position(bottom),
                Direction.DOWN
        );

        scene.idle(20);

        scene.world().showSection(
                util.select().position(chimney),
                Direction.DOWN
        );

        scene.overlay().showText(70)
                .text("Place a clay block on top of the bloomery.")
                .pointAt(util.vector().centerOf(chimney))
                .attachKeyFrame()
                .placeNearTarget();

        scene.idle(80);

        scene.overlay().showControls(
                        util.vector().blockSurface(chimney, Direction.WEST),
                        Pointing.DOWN,
                        70
                )
                .withItem(new ItemStack(Items.WOODEN_SHOVEL))
                .rightClick()
                .whileSneaking();

        scene.overlay().showText(70)
                .text("Sneak and right-click the clay with a shovel.")
                .pointAt(util.vector().centerOf(chimney))
                .attachKeyFrame()
                .placeNearTarget();

        scene.idle(80);

        scene.world().setBlock(
                chimney,
                ModBlock.Unfired_Chimney.get().defaultBlockState(),
                true
        );

        scene.idle(20);

        scene.overlay().showText(70)
                .text("The chimney allows the bloomery to reach higher temperatures.")
                .pointAt(util.vector().centerOf(chimney))
                .attachKeyFrame()
                .placeNearTarget();

        scene.idle(80);
        scene.markAsFinished();
    }
}