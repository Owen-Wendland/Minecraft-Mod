package org.yorpgorp.bizzarecraft.shadereffects;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.yorpgorp.bizzarecraft.Bizzarecraft;

@EventBusSubscriber(modid = Bizzarecraft.MODID, value = Dist.CLIENT)
public class InitShaders {
    @SubscribeEvent
    public static void onClientSetup(PlayerEvent.PlayerLoggedInEvent event) {
    }
}
