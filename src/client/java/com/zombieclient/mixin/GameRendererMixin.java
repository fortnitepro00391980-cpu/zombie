package com.zombieclient.mixin;

import com.zombieclient.Module;
import com.zombieclient.ZombieClient;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void zoom(Camera camera, float delta, boolean useSetting, CallbackInfoReturnable<Double> cir) {
        if (useSetting && ZombieClient.zooming()) cir.setReturnValue(cir.getReturnValue() / 4.0);
    }
}
