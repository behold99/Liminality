package net.behold.liminality;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.GeoModel;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.core.registries.BuiltInRegistries;


public class ModelBlockGeoModel extends GeoModel<ModelBlockEntity> {

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        Identifier blockId = renderState.getGeckolibData(MODEL_ID);

        return Identifier.fromNamespaceAndPath(
                Liminality.MOD_ID,
                "block/" + blockId.getPath()
        );
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        Identifier blockId = renderState.getGeckolibData(MODEL_ID);

        return Identifier.fromNamespaceAndPath(
                Liminality.MOD_ID,
                "textures/block/" + blockId.getPath() + ".png"
        );
    }

    @Override
    public Identifier getAnimationResource(ModelBlockEntity animatable) {
        Identifier blockId = BuiltInRegistries.BLOCK.getKey(
                animatable.getBlockState().getBlock()
        );

        return Identifier.fromNamespaceAndPath(
                Liminality.MOD_ID,
                "block/" + blockId.getPath()
        );
    }

    @Override
    public void addAdditionalStateData(
            ModelBlockEntity animatable,
            Object relatedObject,
            GeoRenderState renderState
    ) {
        renderState.addGeckolibData(
                MODEL_ID,
                BuiltInRegistries.BLOCK.getKey(
                        animatable.getBlockState().getBlock()
                )
        );
    }

    public static final DataTicket<Identifier> MODEL_ID =
            DataTicket.create("model_id", Identifier.class);
}
