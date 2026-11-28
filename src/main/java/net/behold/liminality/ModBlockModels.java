
package net.behold.liminality;

import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Optional;

public class ModBlockModels extends ModelProvider {

    private static final ModelTemplate BASIC_CUBE_UV_TEMPLATE =
            new ModelTemplate(
                    Optional.of(Identifier.fromNamespaceAndPath(
                            Liminality.MOD_ID,
                            "block/basic_cube_uv"
                    )),
                    Optional.empty(),
                    TextureSlot.ALL
            );

    private static final TexturedModel.Provider BASIC_CUBE_UV =
            TexturedModel.createDefault(
                    TextureMapping::cube,
                    BASIC_CUBE_UV_TEMPLATE
            );

    public ModBlockModels(PackOutput output) {
        super(output, Liminality.MOD_ID);
    }

    @Override
    protected void registerModels(
            BlockModelGenerators blockModels,
            ItemModelGenerators itemModels
    ) {
        getKnownBlocks().forEach(holder -> {
            var block = holder.value();

            blockModels.createTrivialBlock(block, BASIC_CUBE_UV);

            Identifier blockId = BuiltInRegistries.BLOCK.getKey(block);
            Identifier modelId = Identifier.fromNamespaceAndPath(
                    blockId.getNamespace(),
                    "block/" + blockId.getPath()
            );

            blockModels.registerSimpleItemModel(block, modelId);
        });
    }

    public static void gather(GatherDataEvent.Client event) {
        event.createProvider(ModBlockModels::new);
    }
}
