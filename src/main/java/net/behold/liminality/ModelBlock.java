package net.behold.liminality;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class ModelBlock extends BaseEntityBlock {

    private BlockPos getStructurePos(BlockPos pos, int x, int y, int z, Direction facing) {
        return switch (facing) {
            case SOUTH -> pos.offset(x, y, z);
            case NORTH -> pos.offset(-x, y, -z);
            case EAST -> pos.offset(z, y, -x);
            case WEST -> pos.offset(-z, y, x);
            default -> pos;
        };
    }

    public static final EnumProperty<Direction> FACING =
            HorizontalDirectionalBlock.FACING;

    private final MultiBlockDimensions dimensions;

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new ModelBlockEntity(blockPos, blockState);
    }

    @Override
    public float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction facing = context.getHorizontalDirection().getOpposite();

        for (int x = 0; x < dimensions.width(); x++) {
            for (int y = 0; y < dimensions.height(); y++) {
                for (int z = 0; z < dimensions.depth(); z++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }

                    BlockPos helperPos = getStructurePos(
                            context.getClickedPos(), x, y, z, facing
                    );

                    if (!context.getLevel().isEmptyBlock(helperPos)) {
                        return null;
                    }
                }
            }
        }

        return defaultBlockState().setValue(FACING, facing);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    public ModelBlock(Properties properties, MultiBlockDimensions dimensions) {
        super(properties);
        this.dimensions = dimensions;
        registerDefaultState(
                this.stateDefinition.any().setValue(FACING, Direction.SOUTH)
        );
    }
}
