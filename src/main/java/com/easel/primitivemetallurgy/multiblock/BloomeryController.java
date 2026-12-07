package com.easel.primitivemetallurgy.multiblock;


import it.zerono.mods.zerocore.lib.multiblock.AbstractMultiblockController;
import it.zerono.mods.zerocore.lib.multiblock.IMultiblockController;
import it.zerono.mods.zerocore.lib.multiblock.IMultiblockPart;
import it.zerono.mods.zerocore.lib.multiblock.validation.IMultiblockValidator;
import net.minecraft.world.level.Level;

public class BloomeryController extends AbstractMultiblockController<BloomeryController> {

    protected BloomeryController(Level world) {
        super(world);
    }

    @Override
    protected void onPartAdded(IMultiblockPart<BloomeryController> iMultiblockPart) {

    }

    @Override
    protected void onPartRemoved(IMultiblockPart<BloomeryController> iMultiblockPart) {

    }

    @Override
    protected void onMachineRestored() {

    }

    @Override
    protected void onMachinePaused() {

    }

    @Override
    protected void onMachineDisassembled() {

    }

    @Override
    protected int getMinimumNumberOfPartsForAssembledMachine() {
        return 0;
    }

    @Override
    protected int getMaximumXSize() {
        return 0;
    }

    @Override
    protected int getMaximumZSize() {
        return 0;
    }

    @Override
    protected int getMaximumYSize() {
        return 0;
    }

    @Override
    protected boolean isMachineWhole(IMultiblockValidator iMultiblockValidator) {
        var parts = this.getConnectedParts();
        var nParts = parts.size();

        if(nParts != 2)
            return false;

        var bounds = this.getBoundingBox();

        var x = bounds.getLengthX();
        var y = bounds.getLengthY();
        var z = bounds.getLengthZ();

        return (x == 1 && y == 2 && z == 1);
    }

    @Override
    protected void onAssimilate(IMultiblockController<BloomeryController> iMultiblockController) {

    }

    @Override
    protected void onAssimilated(IMultiblockController<BloomeryController> iMultiblockController) {

    }

    @Override
    protected boolean updateServer() {
        return false;
    }

    @Override
    protected void updateClient() {

    }

    @Override
    protected boolean isBlockGoodForFrame(Level level, int i, int i1, int i2, IMultiblockValidator iMultiblockValidator) {
        return false;
    }

    @Override
    protected boolean isBlockGoodForTop(Level level, int i, int i1, int i2, IMultiblockValidator iMultiblockValidator) {
        return false;
    }

    @Override
    protected boolean isBlockGoodForBottom(Level level, int i, int i1, int i2, IMultiblockValidator iMultiblockValidator) {
        return false;
    }

    @Override
    protected boolean isBlockGoodForSides(Level level, int i, int i1, int i2, IMultiblockValidator iMultiblockValidator) {
        return false;
    }

    @Override
    protected boolean isBlockGoodForInterior(Level level, int i, int i1, int i2, IMultiblockValidator iMultiblockValidator) {
        return false;
    }
}
