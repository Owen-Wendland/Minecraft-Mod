package org.yorpgorp.bizzarecraft.keybinds;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;
import org.yorpgorp.bizzarecraft.Bizzarecraft;

public class Keybinds {

    public static final Keybinds INSTANCE = new Keybinds();

    private Keybinds() {}

    private static final String CATEGORY = "key.categories" + Bizzarecraft.MODID;

    public final KeyMapping menuKey = new KeyMapping(
            "key." + Bizzarecraft.MODID + ".menuKey",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_M,
            CATEGORY
    );

}