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
	// Anteil der Schneeflocken bei klarem Wetter: 0.25 = ein Viertel.
	private static final float ANTEIL_KLAR = 0.25F;
	// Muss zu LEICHTER_SCHNEE in LevelMixin passen.
	private static final float REGENSTAERKE_KLAR = 0.35F;

	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void winterwetter$wenigerFlocken(ClientLevel level, float partialTick, Vec3 cameraPosition,
			WeatherRenderState renderState, CallbackInfo ci) {
		float regen = level.getRainLevel(partialTick);
		float wetter = Math.clamp((regen - REGENSTAERKE_KLAR) / (1.0F - REGENSTAERKE_KLAR), 0.0F, 1.0F);
		float anteil = ANTEIL_KLAR + (1.0F - ANTEIL_KLAR) * wetter;

		// Flocken immer voll sichtbar, nur die Menge aendert sich.
		renderState.intensity = 1.0F;
		renderState.snowColumns.removeIf(column -> {
			long h = (column.x() * 341873128712L) ^ (column.z() * 132897987541L);
			h *= 0x9E3779B97F4A7C15L;
			return (h >>> 54) / 1024.0F >= anteil;
		});
	}
}
