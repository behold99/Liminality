package net.behold.liminality;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import com.geckolib.renderer.GeoBlockRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = Liminality.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerBlockEffects(RegisterClientExtensionsEvent event) {
        Block[] allBlocks = BuiltInRegistries.BLOCK.stream()
                .toArray(Block[]::new);

        event.registerBlock(new SilentBlockEffects(), allBlocks);
    }

    @SubscribeEvent
    public static void hideBlockOutline(ExtractBlockOutlineRenderStateEvent event) {
        event.setCanceled(true);
    }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {

            event.registerBlockEntityRenderer(
                    ModBlockEntities.MODEL_BLOCK_ENTITY.get(),
                    context -> new GeoBlockRenderer<>(
                            context,
                            new ModelBlockGeoModel()

                    ) {
                        @Override
                        public AABB getRenderBoundingBox(ModelBlockEntity blockEntity) {
                            BlockPos pos = blockEntity.getBlockPos();
                            ModelBlock block = (ModelBlock) blockEntity.getBlockState().getBlock();

                            MultiBlockDimensions dimensions = block.getDimensions();
                            Direction facing = block.getFacing(blockEntity.getBlockState());

                            return switch (facing) {
                                case SOUTH -> new AABB(
                                        pos.getX(), pos.getY(), pos.getZ(),
                                        pos.getX() + dimensions.width(),
                                        pos.getY() +dimensions.height(),
                                        pos.getZ() +dimensions.depth()
                                );
                                case NORTH -> new AABB(
                                        pos.getX() - dimensions.width() + 1, pos.getY(), pos.getZ() -dimensions.depth() + 1,
                                        pos.getX() + 1, pos.getY() + dimensions.height(), pos.getZ() + 1
                                );
                                case EAST -> new AABB(
                                        pos.getX(),
                                        pos.getY(),
                                        pos.getZ() - dimensions.width() + 1,
                                        pos.getX() + dimensions.depth(),
                                        pos.getY() + dimensions.height(),
                                        pos.getZ() + 1
                                );
                                case WEST -> new AABB(
                                        pos.getX(),
                                        pos.getY(),
                                        pos.getZ(),
                                        pos.getX() + dimensions.depth(),
                                        pos.getY() + dimensions.height(),
                                        pos.getZ() + dimensions.width()
                                );
                                default -> AABB.INFINITE;
                            };
                        }
                    }
            );

        }
    }
