package org.yorpgorp.bizzarecraft.tags;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.yorpgorp.bizzarecraft.Bizzarecraft;

@EventBusSubscriber(modid = Bizzarecraft.MODID)
public class ModTags {
    @SubscribeEvent
    public static void init(PlayerEvent.PlayerLoggedInEvent event){
        Player player = event.getEntity();
        if(player.getPersistentData().getInt("black_flash_number") != 0 && player.getPersistentData().getDouble("black_flash_mastery") != 0) return;
        player.getPersistentData().putInt("black_flash_number", 1);
        player.getPersistentData().putDouble("black_flash_mastery", 1);
        if (player instanceof ServerPlayer player2) {
            player2.getPersistentData().putInt("black_flash_number", 1);
            player2.getPersistentData().putDouble("black_flash_mastery", 1);
        }
    }
    @SubscribeEvent
    public static void init(PlayerEvent.PlayerRespawnEvent event){
        Player player = event.getEntity();
        player.getPersistentData().putInt("black_flash_number", 1);
        if (player instanceof ServerPlayer player2) {
            player2.getPersistentData().putInt("black_flash_number", 1);
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        // Only care when the clone is due to death, optional but common:
        if (!event.isWasDeath()) return;

        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();

        var oldTag = oldPlayer.getPersistentData();
        var newTag = newPlayer.getPersistentData();

        newTag.putDouble("black_flash_mastery", oldTag.getDouble("black_flash_mastery"));
    }
}
