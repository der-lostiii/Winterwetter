package winterwetter.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherEffectRendererMixin {
	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void winterwetter$volleDeckung(ClientLevel level, float partialTick, Vec3 cameraPosition,
			WeatherRenderState renderState, CallbackInfo ci) {
		// Flocken immer voll sichtbar, die Menge regelt TextureManagerMixin.
		renderState.intensity = 1.0F;
	}
}
