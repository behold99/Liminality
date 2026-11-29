package net.behold.liminality;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import org.jspecify.annotations.Nullable;


public class MultiBlockHelperBlock extends Block implements EntityBlock {

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }
    
    @Override
    protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        MultiBlockHelperBlockEntity helperEntity =
                (MultiBlockHelperBlockEntity) level.getBlockEntity(pos);

        if (helperEntity != null && helperEntity.getOwnerPos() != null) {
            BlockState ownerState = level.getBlockState(helperEntity.getOwnerPos());
            if (ownerState.getBlock() instanceof MultiBlockMainBlock mainBlock) {
                mainBlock.destroyStructure(level, helperEntity.getOwnerPos());
                level.setBlock(helperEntity.getOwnerPos(), Blocks.AIR.defaultBlockState(), 3);

            } else if (ownerState.getBlock() instanceof ModelBlock modelBlock) {
                modelBlock.destroyStructure(level, helperEntity.getOwnerPos());
                level.setBlock(helperEntity.getOwnerPos(), Blocks.AIR.defaultBlockState(), 3);
            }

        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MultiBlockHelperBlockEntity(blockPos, blockState);
    }

    public MultiBlockHelperBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
