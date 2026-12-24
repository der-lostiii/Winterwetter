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
		float regen = level.getRainLevel(1.0F);
		if (regen >= 0.8F) {
			return id;
		}
		String bild = regen < 0.55F ? "snow_light" : "snow_medium";
		return Identifier.fromNamespaceAndPath("winterwetter", "textures/environment/" + bild + ".png");
	}
}
