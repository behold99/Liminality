package net.behold.liminality;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Liminality.MOD_ID);

    public static final Supplier<BlockEntityType<MultiBlockHelperBlockEntity>> MULTIBLOCK_HELPER =
            BLOCK_ENTITIES.register(
                    "multiblock_helper",
                    () -> new BlockEntityType<>(
                            MultiBlockHelperBlockEntity::new,
                            ModBlocks.MULTIBLOCK_HELPER.get()
                    )
            );
    public static final Supplier<BlockEntityType<ModelBlockEntity>> MODEL_BLOCK_ENTITY =
            BLOCK_ENTITIES.register(
                    "glass_hospital_door",
                    () -> new BlockEntityType<>(
                            ModelBlockEntity::new,
                            ModBlocks.MODEL_BLOCKS.stream()
                                    .map(block -> block.get())
                                    .toArray(Block[]::new)
                    )
            );
}
