package winterwetter.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Level.class)
public abstract class LevelMixin {
	// Staerke bei klarem Wetter: 0.0 = nichts, 1.0 = voller Schneefall.
	// Bestimmt auch, wie grau der Himmel wird.
	private static final float LEICHTER_SCHNEE = 0.35F;

	@Shadow
	public abstract boolean canHaveWeather();

	@Inject(method = "getRainLevel", at = @At("RETURN"), cancellable = true)
	private void winterwetter$weicherSchnee(float partialTick, CallbackInfoReturnable<Float> cir) {
		// Nur auf der Client-Seite und nur in Welten mit Wetter (nicht Nether/End).
		if ((Object) this instanceof ClientLevel && this.canHaveWeather()) {
			cir.setReturnValue(LEICHTER_SCHNEE + (1.0F - LEICHTER_SCHNEE) * cir.getReturnValueF());
		}
	}
}
