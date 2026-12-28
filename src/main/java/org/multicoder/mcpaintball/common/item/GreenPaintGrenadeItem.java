package org.multicoder.mcpaintball.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.entity.GreenPaintGrenadeEntity;

public class GreenPaintGrenadeItem extends Item {

    public GreenPaintGrenadeItem(Properties properties) {
        super(properties.stacksTo(16));
    }

    @Override
    public @NonNull InteractionResult use(Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if(!level.isClientSide()){
            ItemStack heldStack = player.getItemInHand(hand);
            GreenPaintGrenadeEntity grenade = new GreenPaintGrenadeEntity(player,level,heldStack);
            grenade.shootFromRotation(player,player.getXRot(),player.getYRot(),0f,3f,0.2f);
            level.addFreshEntity(grenade);
            heldStack.shrink(1);
            player.getCooldowns().addCooldown(heldStack,40);
            return InteractionResult.SUCCESS;
        }
        return super.use(level, player, hand);
    }

}
