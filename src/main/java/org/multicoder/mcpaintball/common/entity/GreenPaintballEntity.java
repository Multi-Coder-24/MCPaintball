package org.multicoder.mcpaintball.common.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballEntities;
import org.multicoder.mcpaintball.common.core.MCPaintballSounds;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;

import java.util.Objects;

public class GreenPaintballEntity extends AbstractArrow {
    public GreenPaintballEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public GreenPaintballEntity(LivingEntity mob, Level level) {
        super(MCPaintballEntities.GREEN_PAINTBALL, mob, level, new ItemStack(Items.ARROW), null);
    }

    @Override
    protected @NonNull ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.ARROW);
    }

    @Override
    protected void onHitEntity(@NonNull EntityHitResult hitResult) {
        if(hitResult.getEntity() instanceof ServerPlayer player){
            ServerPlayer own = Objects.requireNonNull((ServerPlayer) getOwner());
            int Team = Objects.requireNonNull(player.getAttached(MCPaintballAttachments.TEAM));
            if(Team != 2 && Team != 0){
                MCPaintballGameEvents.INSTANCE.IncrementGreen();
                own.playSound(MCPaintballSounds.HIT,1f,1f);
            }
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

    @Override
    public void playerTouch(@NonNull Player player) {}

    @Override
    protected @NonNull SoundEvent getDefaultHitGroundSoundEvent() {
        return MCPaintballSounds.SPLAT;
    }
}
