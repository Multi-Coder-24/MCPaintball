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
import org.multicoder.mcpaintball.common.entity.BluePaintballEntity;
import org.multicoder.mcpaintball.common.entity.GreenPaintballEntity;
import org.multicoder.mcpaintball.common.entity.RedPaintballEntity;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

public class BurstRifleItem extends Item {

    public BurstRifleItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if(!level.isClientSide()){
            if(MCPaintballGameEvents.INSTANCE.GameStarted && MCPaintballGameEvents.INSTANCE.MatchStarted){
                if(Objects.requireNonNull(player.getAttached(MCPaintballAttachments.TEAM)) > 0){
                    ItemStack held = player.getItemInHand(hand);
                    AtomicBoolean handleShot = new AtomicBoolean(false);
                    Thread thread = new Thread(() -> {
                        try{
                            for(int i = 0; i < 3; i++){
                                switch (Objects.requireNonNull(player.getAttached(MCPaintballAttachments.TEAM))){
                                    case 1: {
                                        RedPaintballEntity paintball = new RedPaintballEntity(player,level);
                                        paintball.shootFromRotation(player,player.getXRot(),player.getYRot(),0f,3f,0.5f);
                                        level.addFreshEntity(paintball);
                                        level.playSound(null,player.blockPosition(), MCPaintballSounds.SHOT, SoundSource.PLAYERS);
                                        handleShot.set(true);
                                        break;
                                    }
                                    case 2: {
                                        GreenPaintballEntity paintball = new GreenPaintballEntity(player,level);
                                        paintball.shootFromRotation(player,player.getXRot(),player.getYRot(),0f,3f,0.5f);
                                        level.addFreshEntity(paintball);
                                        level.playSound(null,player.blockPosition(), MCPaintballSounds.SHOT, SoundSource.PLAYERS);
                                        handleShot.set(true);
                                        break;
                                    }
                                    case 3: {
                                        BluePaintballEntity paintball = new BluePaintballEntity(player,level);
                                        paintball.shootFromRotation(player,player.getXRot(),player.getYRot(),0f,3f,0.5f);
                                        level.addFreshEntity(paintball);
                                        level.playSound(null,player.blockPosition(), MCPaintballSounds.SHOT, SoundSource.PLAYERS);
                                        handleShot.set(true);
                                        break;
                                    }
                                }
                                Thread.sleep(100);
                            }

                        } catch (Exception _) {}
                    });
                    thread.start();
                    if(handleShot.get()){
                        player.getCooldowns().addCooldown(held,40);
                        return InteractionResult.CONSUME;

                    }
                }
            }
        }
        return super.use(level, player, hand);
    }
}
