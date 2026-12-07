package net.behold.liminality;


import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Liminality.MOD_ID);

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Liminality.MOD_ID);

    public static final List<DeferredItem<BlockItem>> BLOCK_ITEMS =
            new ArrayList<>();

    public static final List<DeferredBlock<Block>> BASIC_BLOCKS =
            new ArrayList<>();

    public static final List<DeferredBlock<ModelBlock>> MODEL_BLOCKS =
            new ArrayList<>();










    // Add new blocks here.
    public static final DeferredBlock<Block> TEST_BLOCK =
            registerBlock("test_block");

    public static final DeferredBlock<Block> DARK_WALNUT_WAINSCOTING =
            registerBlock("dark_walnut_wainscoting");

    public static final DeferredBlock<Block> RED_WALLPAPER =
            registerBlock("red_wallpaper");

    public static final DeferredBlock<Block> RED_WALLPAPER_TOP =
            registerBlock("red_wallpaper_top");

    public static final DeferredBlock<Block> DARK_WALNUT =
            registerBlock("dark_walnut");

    public static final DeferredBlock<Block> RED_CARPET =
            registerBlock("red_carpet");













    public static final DeferredBlock<MultiBlockMainBlock> MULTIBLOCK_TEST =
            BLOCKS.registerBlock(
                    "multiblock_test",
                   properties -> new MultiBlockMainBlock(
                           properties,
                           new MultiBlockDimensions(2, 1, 1)
                   ),
                    () -> BlockBehaviour.Properties.of()
            );











    public static final DeferredBlock<MultiBlockHelperBlock> MULTIBLOCK_HELPER =
            BLOCKS.registerBlock(
                    "multiblock_helper",
                    MultiBlockHelperBlock::new,
                    () -> BlockBehaviour.Properties.of().noOcclusion()
            );

    public static final DeferredBlock<ModelBlock> HOSPITAL_DOUBLE_DOOR =
            registerModelBlock(
                    "hospital_double_door",
                    new MultiBlockDimensions(3,3,1)
            );

    public static final DeferredBlock<ModelBlock> DARK_WALNUT_DOOR =
            registerModelBlock(
                    "dark_walnut_door",
                    new MultiBlockDimensions(2,3,1)
            );









        private static DeferredBlock<Block> registerBlock(String name) {
        DeferredBlock<Block> block = BLOCKS.registerSimpleBlock(name);

        DeferredItem<BlockItem> item =
                ITEMS.registerSimpleBlockItem(name, block);

        BLOCK_ITEMS.add(item);
        BASIC_BLOCKS.add(block);
        return block;


    }

    private static DeferredBlock<ModelBlock> registerModelBlock(
            String name,
            MultiBlockDimensions dimensions
    ) {
        DeferredBlock<ModelBlock> block = BLOCKS.registerBlock(
                name,
                properties -> new ModelBlock(properties, dimensions),
                () -> BlockBehaviour.Properties.of().noOcclusion()
        );

        DeferredItem<BlockItem> item =
                ITEMS.registerSimpleBlockItem(name, block);

        BLOCK_ITEMS.add(item);
        MODEL_BLOCKS.add(block);

        return block;
    }
}
