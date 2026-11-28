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

    public void destroyStructure(Level level, BlockPos pos) {
        for (int y = 0; y < dimensions.height(); y++) {
            for (int x = 0; x < dimensions.width(); x++) {
                for (int z = 0; z < dimensions.depth(); z++) {

                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }

                    BlockPos helperPos = pos.offset(x, y, z);

                    MultiBlockHelperBlockEntity helperEntity =
                            (MultiBlockHelperBlockEntity) level.getBlockEntity(helperPos);

                    if (helperEntity != null && pos.equals(helperEntity.getOwnerPos())) {
                        level.setBlock(
                                helperPos,
                                Blocks.AIR.defaultBlockState(),
                                3
                        );
                    }
                }
            }
        }
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        for (int x = 0; x < dimensions.width(); x++) {
            for (int y = 0; y < dimensions.height(); y++) {
                for (int z = 0; z < dimensions.depth(); z++) {

                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }

                    BlockPos helperPos = context.getClickedPos().offset(x, y, z);

                    if (!context.getLevel().isEmptyBlock(helperPos)) {
                        return null;
                    }
                }
            }
        }
        return super.getStateForPlacement(context);
    }


    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        destroyStructure(level, pos);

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

        for (int y = 0; y < dimensions.height(); y++) {
            for (int x = 0; x< dimensions.width(); x++) {
                for (int z = 0; z < dimensions.depth(); z++) {

    if (x == 0 && y == 0 && z == 0) {
        continue;
    }

    BlockPos helperPos = pos.offset(x, y , z);

    level.setBlock(
            helperPos,
            ModBlocks.MULTIBLOCK_HELPER.get().defaultBlockState(),
            3
    );

    MultiBlockHelperBlockEntity helperEntity =
            (MultiBlockHelperBlockEntity) level.getBlockEntity(helperPos);

    if (helperEntity != null) {
        helperEntity.setOwnerPos(pos);
    }

                }
            }
        }
    }
}
