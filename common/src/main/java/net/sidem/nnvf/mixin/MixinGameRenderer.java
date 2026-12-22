package net.sidem.nnvf.mixin;

import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.world.effect.MobEffects.NIGHT_VISION;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {

    @Inject(method = "getNightVisionScale", at = @At("TAIL"), cancellable = true)
    private static void injectGetNightVisionStrength(LivingEntity entity, float tickDelta, CallbackInfoReturnable<Float> cir) {
        MobEffectInstance se = entity.getEffect(NIGHT_VISION);
        if (se == null) {
            return;
        }
        float duration = se.getDuration();
        cir.setReturnValue(duration > 100 ? 1 : duration * 0.01f);
    }

}
