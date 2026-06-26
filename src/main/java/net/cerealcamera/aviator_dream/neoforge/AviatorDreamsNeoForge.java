package net.cerealcamera.aviator_dream.neoforge;

import net.cerealcamera.aviator_dream.AviatorDreams;
import net.cerealcamera.aviator_dream.Sounds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(AviatorDreams.MOD_ID)
public class AviatorDreamsNeoForge {
    public AviatorDreamsNeoForge(IEventBus modEventBus) {
        AviatorDreams.init();
        Sounds.init();
    }
}