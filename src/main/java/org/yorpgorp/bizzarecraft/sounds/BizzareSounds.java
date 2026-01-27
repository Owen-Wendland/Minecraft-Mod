package org.yorpgorp.bizzarecraft.sounds;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.yorpgorp.bizzarecraft.Bizzarecraft;

import java.util.function.Supplier;

public class BizzareSounds {
    //creating sound list for mod
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, Bizzarecraft.MODID);

    //adding sound event of flash
    public static final Supplier<SoundEvent> BLACK_FLASH = registerSoundEvents("black_flash");


    //setting the events settings
    public static Supplier<SoundEvent> registerSoundEvents(String name){
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Bizzarecraft.MODID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    //registering the list to the bus
    public static void register(IEventBus bus) {
        SOUND_EVENTS.register(bus);
    }
}
