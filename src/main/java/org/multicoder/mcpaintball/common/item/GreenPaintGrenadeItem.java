package org.multicoder.mcpaintball.common.item;

import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballSounds;
import org.multicoder.mcpaintball.common.entity.GreenPaintGrenadeEntity;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;

import java.util.Objects;

public class GreenPaintGrenadeItem extends Item {

    public GreenPaintGrenadeItem(Properties properties) {
        super(properties.stacksTo(16));
    }

    @Override
    public @NonNull InteractionResult use(Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if(!level.isClientSide()){
            if(Objects.requireNonNull(player.getAttached(MCPaintballAttachments.TEAM)) == 2) {
                if (MCPaintballGameEvents.INSTANCE.GameStarted && MCPaintballGameEvents.INSTANCE.MatchStarted) {
                    ItemStack heldStack = player.getItemInHand(hand);
                    GreenPaintGrenadeEntity grenade = new GreenPaintGrenadeEntity(player,level,heldStack);
                    grenade.shootFromRotation(player,player.getXRot(),player.getYRot(),0f,3f,0.2f);
                    level.addFreshEntity(grenade);
                    heldStack.shrink(1);
                    player.getCooldowns().addCooldown(heldStack,40);
                    level.playSound(null,player.blockPosition(), MCPaintballSounds.GRENADE, SoundSource.PLAYERS);
                    return InteractionResult.SUCCESS;
                }
            }

        }
        return super.use(level, player, hand);
    }

}
