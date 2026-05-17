package apis035.musiccontrol.mixins;

import net.minecraft.client.audio.MusicTicker;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import apis035.musiccontrol.Configuration;

@Mixin(MusicTicker.class)
public class MusicDelayMixin {

    @WrapOperation(
        method = "update",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/audio/MusicTicker$MusicType;func_148634_b()I", remap = false))
    public int getMinDelay(MusicTicker.MusicType instance, Operation<Integer> original) {
        if (!Configuration.enableCustomMusicDelay) return original.call(instance);
        return Math.max(20, Math.min(Configuration.minMusicDelay, Configuration.maxMusicDelay) * 20);
    }

    @WrapOperation(
        method = "update",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/audio/MusicTicker$MusicType;func_148633_c()I", remap = false),
        remap = false)
    public int getMaxDelay(MusicTicker.MusicType instance, Operation<Integer> original) {
        if (!Configuration.enableCustomMusicDelay) return original.call(instance);
        return Math.max(20, Configuration.maxMusicDelay * 20);
    }
}
