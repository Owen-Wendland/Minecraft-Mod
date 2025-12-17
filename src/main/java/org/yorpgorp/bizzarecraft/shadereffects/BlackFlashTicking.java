package org.yorpgorp.bizzarecraft.shadereffects;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

public class BlackFlashTicking {
    private static boolean active = false;     // 0..1
    public static int tickNum = 0;

    // Call this to start the effect
    public static void start() {
        if (active) return; // <-- prevents double-start
        enableBlackflash();
        tickNum = 0;
    }

    public static void tick() {
        if (!active) return;
        if(tickNum>= 5)disableBlackflash();
        else tickNum++;

    }

    public static void enableBlackflash() {
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.recordRenderCall(() -> {
            mc.gameRenderer.loadEffect(
                    // path inside assets/<modid>/...
                    ResourceLocation.fromNamespaceAndPath(
                            "bizzarecraft",
                            "shaders/post/blackflash.json"
                    )
            );
        });
        active = true;
    }
    public static void disableBlackflash() {
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.recordRenderCall(() -> {
            mc.gameRenderer.shutdownEffect();
        });
        active = false;
    }

    public static boolean isActive() {
        return active;
    }

}
