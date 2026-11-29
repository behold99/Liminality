package net.behold.liminality;

import com.geckolib.GeckoLib;
import com.geckolib.animatable.GeoBlockEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class    ModelBlockEntity extends BlockEntity implements GeoBlockEntity {

    public ModelBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MODEL_BLOCK_ENTITY.get(), pos, state);
    }




    private final AnimatableInstanceCache cache =
            GeckoLibUtil.createInstanceCache(this);

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
