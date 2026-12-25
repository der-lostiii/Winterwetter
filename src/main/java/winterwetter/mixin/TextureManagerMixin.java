package winterwetter.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextureManager.class)
public abstract class TextureManagerMixin {
	// Anzahl der Bilder snow_0 bis snow_38; jedes hat eine Flocke mehr.
	private static final int STUFEN = 39;

	// Tauscht das Schneebild je nach Wetter gegen eines mit weniger Flocken.
	@ModifyVariable(method = "getTexture", at = @At("HEAD"), argsOnly = true)
	private Identifier winterwetter$schneeBild(Identifier id) {
		if (!id.getPath().equals("textures/environment/snow.png") || !id.getNamespace().equals("minecraft")) {
			return id;
		}
		ClientLevel level = Minecraft.getInstance().level;
		if (level == null) {
			return id;
		}
		// 0.0 = klares Wetter, 1.0 = voller Regen
		float anteil = (level.getRainLevel(1.0F) - 0.35F) / 0.65F;
		int stufe = Math.max(0, Math.round(anteil * STUFEN));
		if (stufe >= STUFEN) {
			return id;
		}
		return Identifier.fromNamespaceAndPath("winterwetter", "textures/environment/snow_" + stufe + ".png");
	}
}
