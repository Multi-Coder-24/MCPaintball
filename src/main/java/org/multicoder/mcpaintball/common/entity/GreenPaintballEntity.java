package org.multicoder.mcpaintball.common.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.core.MCPaintballEntities;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;

public class GreenPaintballEntity extends AbstractArrow {
    public GreenPaintballEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public GreenPaintballEntity(LivingEntity mob, Level level) {
        super(MCPaintballEntities.GREEN_PAINTBALL.get(), mob, level, MCPaintballItems.PAINTBALL.toStack(), null);
    }

    @Override
    protected @NonNull ItemStack getDefaultPickupItem() {
        return MCPaintballItems.PAINTBALL.toStack();
    }

    @Override
    @SuppressWarnings("all")
    protected void onHitEntity(@NonNull EntityHitResult hitResult) {
        if(hitResult.getEntity() instanceof ServerPlayer player){
            // TODO Add Hit Logic
        }
        this.discard();
    }
    @Override
    public void tick() {
        super.tick();
        if(this.inGroundTime >= 60){
            this.discard();
        }
    }
}
