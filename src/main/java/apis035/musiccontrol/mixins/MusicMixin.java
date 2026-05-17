package apis035.musiccontrol.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MusicTicker.MusicType;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import apis035.musiccontrol.Configuration;

@Mixin(Minecraft.class)
public class MusicMixin {

    @ModifyReturnValue(method = "func_147109_W", at = @At(value = "RETURN"), remap = false)
    private MusicType getMusicType(MusicType original) {
        if (!Configuration.enableCustomMusic)
            return original;

        switch (original) {
            case MENU: return Configuration.menuMusic.getMusicType().get();
            case GAME: return Configuration.gameMusic.getMusicType().get();
            case CREATIVE: return Configuration.creativeMusic.getMusicType().get();
            case NETHER: return Configuration.netherMusic.getMusicType().get();
            case END: return Configuration.endMusic.getMusicType().get();
            case END_BOSS: return Configuration.endBossMusic.getMusicType().get();
            case CREDITS: return Configuration.creditsMusic.getMusicType().get();
            default: return original;
        }
    }
}
