package org.yorpgorp.bizzarecraft.shadereffects;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

public class BlackFlashTicking {
    private static boolean active = false;     // 0..1
    public static int tickNum = 0;

    //Starts the effect timer
    public static void start() {
        if (active) return; // <-- prevents double-start
        enableBlackflash();
        tickNum = 0;
    }
    //runs every second
    public static void tick() {
        if (!active) return;
        if(tickNum>= 5)disableBlackflash();
        else tickNum++;

    }
    //turns on the filter
    public static void enableBlackflash() {
        Minecraft mc = Minecraft.getInstance();

        //takes the filter from post and applies it to the screen post frame update
        RenderSystem.recordRenderCall(() -> {
            mc.gameRenderer.loadEffect(
                    ResourceLocation.fromNamespaceAndPath(
                            "bizzarecraft",
                            "shaders/post/blackflash.json"
                    )
            );
        });
        active = true;
    }
    //turns off the filter
    public static void disableBlackflash() {
        Minecraft mc = Minecraft.getInstance();

        //disables ALL filters
        RenderSystem.recordRenderCall(() -> {
            mc.gameRenderer.shutdownEffect();
        });
        active = false;
    }

    public static boolean isActive() {
        return active;
    }

}
