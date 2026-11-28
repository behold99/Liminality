package net.behold.liminality;

import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;


public class MultiBlockHelperBlock extends Block{

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    public MultiBlockHelperBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
