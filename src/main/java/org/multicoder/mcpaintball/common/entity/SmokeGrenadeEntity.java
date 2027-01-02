package org.multicoder.mcpaintball.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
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

import java.util.Objects;

public class SmokeGrenadeEntity extends ThrowableItemProjectile{

    public SmokeGrenadeEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public SmokeGrenadeEntity(LivingEntity owner, Level level, ItemStack stack) {
        super(MCPaintballEntities.SMOKE_GRENADE, owner, level, stack);
    }

    @Override
    protected @NonNull Item getDefaultItem() {
        return MCPaintballItems.SMOKE_GRENADE.asItem();
    }

    @Override
    protected void onHitBlock(@NonNull BlockHitResult hitResult) {
        if(!Objects.requireNonNull(level()).isClientSide()){
            BlockPos hitPos = hitResult.getBlockPos();
            RandomSource rng = this.random;
            AABB particleBox = AABB.encapsulatingFullBlocks(hitPos.offset(-5,0,-5), hitPos.offset(5,2,5));
            BlockPos.betweenClosed(particleBox).forEach(position -> {
                ServerLevel serverLevel = (ServerLevel) Objects.requireNonNull(level());
                serverLevel.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,position.getX(),position.getY(),position.getZ(),8,rng.nextFloat(),rng.nextFloat(),rng.nextFloat(),0.02);
            });
            this.discard();
        }

        super.onHitBlock(hitResult);
    }
}
