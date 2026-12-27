package dinnerboneoff.mixin;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mobs and players go through this check to decide whether "Dinnerbone" or "Grumm" is
 * their name. Answering "no" for every name keeps everything the right way up.
 */
@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
    @Inject(method = "isUpsideDownName", at = @At("HEAD"), cancellable = true)
    private static void dinnerboneoff$noFlip(String name, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
