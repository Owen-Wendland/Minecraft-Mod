package org.yorpgorp.bizzarecraft.abilities;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class Ability {
    private final ResourceLocation id;
    private final Component name;

    public Ability(ResourceLocation id, Component name) {
        this.id = id;
        this.name = name;
    }

    public ResourceLocation getId() {
        return id;
    }

    public Component getName() {
        return name;
    }

    // You can add icon texture, description, etc.
}