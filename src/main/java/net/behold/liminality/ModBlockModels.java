
package net.behold.liminality;

import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.data.PackOutput;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import java.util.stream.Stream;

public class ModBlockModels extends ModelProvider {

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return ModBlocks.BASIC_BLOCKS.stream();
    }

    public ModBlockModels(PackOutput output) {
        super(output, Liminality.MOD_ID);
    }

    @Override
    protected void registerModels(
            BlockModelGenerators blockModels,
            ItemModelGenerators itemModels
    ) {
     ModBlocks.BASIC_BLOCKS.forEach(block ->
     blockModels.createTrivialCube(block.get())
     );
    }
}
