package net.behold.liminality;

import net.minecraft.world.phys.AABB;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import com.geckolib.renderer.GeoBlockRenderer;

@EventBusSubscriber(modid = Liminality.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {

            event.registerBlockEntityRenderer(
                    ModBlockEntities.MODEL_BLOCK_ENTITY.get(),
                    context -> new GeoBlockRenderer<>(
                            context,
                            ModBlockEntities.MODEL_BLOCK_ENTITY.get()

                    ) {
                        @Override
                        public AABB getRenderBoundingBox(ModelBlockEntity blockEntity) {
                            return AABB.INFINITE;
                        }
                    }
            );

        }
    }
