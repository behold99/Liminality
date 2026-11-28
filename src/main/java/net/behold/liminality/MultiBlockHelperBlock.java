package net.behold.liminality;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;


public class MultiBlockHelperBlock extends Block{

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level.getBlockState(pos.below()).getBlock() instanceof MultiBlockMainBlock) {
            level.setBlock(pos.below(), Blocks.AIR.defaultBlockState(), 3);
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    public MultiBlockHelperBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
