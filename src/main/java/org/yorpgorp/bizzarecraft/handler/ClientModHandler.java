package org.yorpgorp.bizzarecraft.handler;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.yorpgorp.bizzarecraft.Bizzarecraft;
import org.yorpgorp.bizzarecraft.keybinds.Keybinds;

@EventBusSubscriber(modid = Bizzarecraft.MODID, value = Dist.CLIENT)
public class ClientModHandler {
    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(Keybinds.INSTANCE.menuKey);
    }
}