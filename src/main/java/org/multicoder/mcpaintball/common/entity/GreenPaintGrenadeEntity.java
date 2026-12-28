package org.multicoder.mcpaintball.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.core.MCPaintballEntities;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.core.MCPaintballParticles;

public class GreenPaintGrenadeEntity extends ThrowableItemProjectile
{

    public GreenPaintGrenadeEntity(LivingEntity owner, Level level, ItemStack itemStack) {
        super(MCPaintballEntities.GREEN_PAINT_GRENADE.get(), owner, level, itemStack);
    }

    public GreenPaintGrenadeEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected @NonNull Item getDefaultItem() {
        return MCPaintballItems.GREEN_PAINT_GRENADE.asItem();
    }

    @Override
    @SuppressWarnings("all")
    protected void onHitBlock(@NonNull BlockHitResult hitResult) {
        if(!level().isClientSide()){
            BlockPos hitPos = hitResult.getBlockPos();
            AABB particleBox = AABB.encapsulatingFullBlocks(hitPos.offset(-5,0,-5), hitPos.offset(5,2,5));
            BlockPos.betweenClosed(particleBox).forEach(position -> {
                ServerLevel serverLevel = (ServerLevel) level();
                serverLevel.sendParticles(MCPaintballParticles.GREEN_SMOKE.get(),position.getX(),position.getY(),position.getZ(),2,0,0,0,0.01);
            });
        }
        this.discard();
        super.onHitBlock(hitResult);
    }
}
