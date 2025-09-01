/**
 * =================================================================================
 * NEW FILE - Sound Event Registration
 *
 * This class handles registering all custom sound events for the mod.
 *
 * File Path: src/main/java/com/divnectar/createblockchain/sound/ModSounds.java
 * =================================================================================
 */
package com.divnectar.createblockchain.sound;

import com.divnectar.createblockchain.CreateBlockchain;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, CreateBlockchain.MODID);

    public static final RegistryObject<SoundEvent> COIN_CHACHING =
            SOUND_EVENTS.register("coin_chaching",
                    () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CreateBlockchain.MODID, "coin_chaching")));

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
