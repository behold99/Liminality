package net.behold.liminality;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class MultiBlockMainBlock extends Block {

    private final MultiBlockDimensions dimensions;

    public MultiBlockMainBlock(
            BlockBehaviour.Properties properties,
            MultiBlockDimensions dimensions
    ) {
        super(properties);
        this.dimensions = dimensions;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        for (int y = 1; y < dimensions.height(); y++) {
            BlockPos helperPos = context.getClickedPos().above(y);

            if (!context.getLevel().isEmptyBlock(helperPos)) {
                return null;
            }
        }

        return super.getStateForPlacement(context);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level.getBlockState(pos.above()).is(ModBlocks.MULTIBLOCK_HELPER.get())) {
            level.setBlock(pos.above(), Blocks.AIR.defaultBlockState(), 3);
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void setPlacedBy (
            Level level,
            BlockPos pos,
            BlockState state,
            LivingEntity placer,
            ItemStack itemStack
    ) {
        super.setPlacedBy(level, pos, state, placer, itemStack);

        for (int y = 1; y < dimensions.height(); y++) {
            level.setBlock(
                    pos.above(y),
                    ModBlocks.MULTIBLOCK_HELPER.get().defaultBlockState(),
                    3
            );
            MultiBlockHelperBlockEntity helperEntity =
                    (MultiBlockHelperBlockEntity) level.getBlockEntity(pos.above(y));

            if (helperEntity != null) {
                helperEntity.setOwnerPos(pos);
            }
        }
    }
}
