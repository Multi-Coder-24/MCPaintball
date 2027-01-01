package org.multicoder.mcpaintball.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.core.*;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;

import java.util.Objects;

public class GreenPaintGrenadeEntity extends ThrowableItemProjectile{

    public GreenPaintGrenadeEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public GreenPaintGrenadeEntity(LivingEntity owner, Level level,ItemStack stack) {
        super(MCPaintballEntities.GREEN_PAINT_GRENADE, owner, level, stack);
    }

    @Override
    protected @NonNull Item getDefaultItem() {
        return MCPaintballItems.GREEN_PAINT_GRENADE.asItem();
    }

    @Override
    protected void onHitBlock(@NonNull BlockHitResult hitResult) {
        if(!Objects.requireNonNull(level()).isClientSide()){
            BlockPos hitPos = hitResult.getBlockPos();
            AABB particleBox = AABB.encapsulatingFullBlocks(hitPos.offset(-5,0,-5), hitPos.offset(5,2,5));
            BlockPos.betweenClosed(particleBox).forEach(position -> {
                ServerLevel serverLevel = (ServerLevel) level();
                serverLevel.sendParticles(MCPaintballParticles.GREEN_SMOKE,position.getX(),position.getY(),position.getZ(),2,0,0,0,0.01);
            });
            ServerLevel serverLevel = (ServerLevel) level();
            serverLevel.getEntities(null,particleBox).forEach(entity -> {
                if(entity instanceof ServerPlayer player){
                    int Team = Objects.requireNonNull(player.getAttached(MCPaintballAttachments.TEAM));
                    if(Team != 2 && Team != 0){
                        MCPaintballGameEvents.INSTANCE.IncrementGreen();
                        ServerPlayer owner = (ServerPlayer) getOwner();
                        owner.playSound(MCPaintballSounds.HIT,1f,1f);
                    }
                }
            });
            this.discard();
        }
        super.onHitBlock(hitResult);
    }
}
