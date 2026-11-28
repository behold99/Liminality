package net.behold.liminality;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MultiBlockHelperBlockEntity extends BlockEntity {

    private BlockPos ownerPos;

    public MultiBlockHelperBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MULTIBLOCK_HELPER.get(), pos, state);
    }

    public void setOwnerPos(BlockPos ownerPos) {
        this.ownerPos = ownerPos;
        setChanged();
    }

    public BlockPos getOwnerPos() {
        return ownerPos;
    }
}
