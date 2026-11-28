package net.behold.liminality;

import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;


public class MultiBlockHelperBlock {

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }
}
