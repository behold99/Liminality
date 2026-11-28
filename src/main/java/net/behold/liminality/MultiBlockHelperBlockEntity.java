package net.behold.liminality;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class MultiBlockHelperBlockEntity extends BlockEntity {

    private BlockPos ownerPos;

    public MultiBlockHelperBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MULTIBLOCK_HELPER.get(), pos, state);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (ownerPos != null) {
            output.putLong("OwnerPos", ownerPos.asLong());
        }
    }

    public void setOwnerPos(BlockPos ownerPos) {
        this.ownerPos = ownerPos;
        setChanged();
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ownerPos = input.getLong("OwnerPos")
                .map(BlockPos::of)
                .orElse(null);
    }

    public BlockPos getOwnerPos() {
        return ownerPos;
    }
}
