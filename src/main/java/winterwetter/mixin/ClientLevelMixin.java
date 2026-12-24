package winterwetter.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
	@Inject(method = "getPrecipitationAt", at = @At("HEAD"), cancellable = true)
	private void winterwetter$immerSchnee(BlockPos pos, CallbackInfoReturnable<Biome.Precipitation> cir) {
		ClientLevel level = (ClientLevel) (Object) this;
		if (level.canHaveWeather() && level.getChunkSource().hasChunk(
				SectionPos.blockToSectionCoord(pos.getX()), SectionPos.blockToSectionCoord(pos.getZ()))) {
			cir.setReturnValue(Biome.Precipitation.SNOW);
		}
	}
}
