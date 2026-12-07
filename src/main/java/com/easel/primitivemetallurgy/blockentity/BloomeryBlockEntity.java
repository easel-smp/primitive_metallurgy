package com.easel.primitivemetallurgy.blockentity;

import com.easel.primitivemetallurgy.processing.BloomeryCapabilities;
import com.easel.primitivemetallurgy.processing.IBloomeryAttachment;
import com.easel.primitivemetallurgy.block.BloomeryBlock;
import com.easel.primitivemetallurgy.menu.BloomeryMenu;
import com.easel.primitivemetallurgy.processing.BloomeryProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.items.wrapper.InvWrapper;

import java.util.HashSet;
import java.util.Set;

public class BloomeryBlockEntity extends BaseContainerBlockEntity {

    public static final int SIZE = 4;
    private NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
    private BloomeryProcessor.Batch activeBatch;
    private long completionTime;
    private int power;//how many attachments bloomery has
    private Set<ResourceLocation> capabilities = new HashSet<>();

    public Set<ResourceLocation> GetCapabilities() {
        return capabilities;
    }

    public BloomeryBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.BLOOMERY.get(), pos, blockState);
    }

    public int GetMaxBatchSize() {
        if(getBlockState().getBlock() instanceof BloomeryBlock block){
            return block.GetBatchSize();
        }
        return 0;
    }

    public boolean TryStartBatch() {
        return TryStartBatch(false);
    }

    public boolean TryStartBatch(boolean skipNeighborCheck) {
        if (level == null || level.isClientSide || activeBatch != null) {
            return false;
        }

        if(!skipNeighborCheck){
            UpdateAttachments();
        }
        BloomeryProcessor.Batch batch = BloomeryProcessor.TryCraft(
                this,
                level,
                GetMaxBatchSize(),
                this.capabilities
        );
        if (batch == null){
            return false;
        }

        this.activeBatch = batch;
        completionTime = level.getGameTime() + activeBatch.duration();

        level.scheduleTick(
                worldPosition,
                getBlockState().getBlock(),
                activeBatch.duration()
        );

        level.setBlockAndUpdate(
                worldPosition,
                getBlockState().setValue(BlockStateProperties.LIT, true)
        );

        setChanged();

        return true;
    }

    private void NotifyAttachments() {
        for (Direction direction : Direction.values()) {
            BlockPos pos = worldPosition.relative(direction);
            BlockState state = level.getBlockState(pos);

            if (state.getBlock() instanceof IBloomeryAttachment attachment) {
                attachment.OnBatchCompleted(level, pos);
            }
        }
    }

    public void CompleteBatch() {
        if (level == null || level.isClientSide || activeBatch == null) {
            return;
        }
        if(level != null || !level.isClientSide || activeBatch != null){
                ItemStack remaining = ItemHandlerHelper.insertItemStacked(
                        new InvWrapper(this),
                        activeBatch.output(),
                        false
                );
                if (remaining.isEmpty()) {
                    activeBatch = null;
                } else {
                    activeBatch = new BloomeryProcessor.Batch(
                            remaining,
                            activeBatch.duration(),
                            activeBatch.size()
                    );
                    level.scheduleTick(
                            worldPosition,
                            getBlockState().getBlock(),
                            20
                    );
                }
                    level.setBlockAndUpdate(
                            worldPosition,
                            getBlockState()
                                .setValue(BlockStateProperties.LIT, false)
                                .setValue(BloomeryBlock.FIRED, true)
                    );
                this.NotifyAttachments();
                this.completionTime = 0;

                setChanged();
                this.TryStartBatch(true);

        }
    }

    public long GetRemainingTicks() {
        if (level == null || activeBatch == null) {
            return 0;
        }
        return Math.max(0, completionTime - level.getGameTime());
    }

    public void UpdateAttachments(){
        this.capabilities.clear();

        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = worldPosition.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);
            Block neighborBlock = neighborState.getBlock();

            if (neighborBlock instanceof IBloomeryAttachment attachment) {
                AddAttachment(attachment);
            }
        }
    }


    public void AddAttachment(IBloomeryAttachment attachment){
        this.capabilities.addAll(attachment.GetCapabilities());
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable(
                "container.primitivemetallurgy.bloomery");
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> nonNullList) {
        this.items = nonNullList;
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
        return new BloomeryMenu(containerId, inventory, this);
    }

    public int GetBatchSize() {
        return 0;
    }

    @Override
    public int getContainerSize() {
        return SIZE;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, this.items, registries);
        if (activeBatch != null) {
            CompoundTag batch = new CompoundTag();

            batch.put("Output", activeBatch.output().save(registries));
            batch.putInt("Duration", activeBatch.duration());
            batch.putInt("Size", activeBatch.size());
            batch.putLong("CompletionTime", completionTime);

            tag.put("ActiveBatch", batch);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, this.items, registries);
        activeBatch = null;
        completionTime = 0;

        if (tag.contains("ActiveBatch")) {
            CompoundTag batch = tag.getCompound("ActiveBatch");

            ItemStack output = ItemStack.parseOptional(
                    registries, batch.getCompound("Output")
            );

            int duration = batch.getInt("Duration");
            int size = batch.getInt("Size");

            activeBatch = new BloomeryProcessor.Batch(
                    output, duration, size
            );

            completionTime = batch.getLong("CompletionTime");
        }
    }
}
