package org.multicoder.mcpaintball.common.event;

import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.core.MCPaintballParticles;

@EventBusSubscriber(modid = MCPaintball.MODID)
public class MCPaintballGameEvents {


    @SubscribeEvent
    public static void RegisterCommands(RegisterCommandsEvent event){

    }

    @SubscribeEvent
    public static void AppendCreative(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == CreativeModeTabs.OP_BLOCKS){
            MCPaintballItems.ITEMS_LIST.forEach(event::accept);
        }
    }

    @EventBusSubscriber(modid = MCPaintball.MODID,value = Dist.CLIENT)
    public static class MCPaintballClientGameEvents{

        @SubscribeEvent
        public static void ParticleRegistry(RegisterParticleProvidersEvent event){
            MCPaintball.LOGGER.info("Particle Reg");
            event.registerSpriteSet(MCPaintballParticles.RED_SMOKE.get(), CampfireSmokeParticle.CosyProvider::new);
            event.registerSpriteSet(MCPaintballParticles.GREEN_SMOKE.get(), CampfireSmokeParticle.CosyProvider::new);
            event.registerSpriteSet(MCPaintballParticles.BLUE_SMOKE.get(), CampfireSmokeParticle.CosyProvider::new);
        }
    }

}
