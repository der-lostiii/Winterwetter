package winterwetter.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Abbaupartikel von Blaettern und Lianen nicht mehr einfaerben.
@Mixin(TerrainParticle.class)
public abstract class TerrainParticleMixin {
	@Inject(method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;)V", at = @At("TAIL"))
	private void winterwetter$weiss(ClientLevel level, double x, double y, double z,
			double xd, double yd, double zd, BlockState state, CallbackInfo ci) {
		winterwetter$faerben(state);
	}

	@Inject(method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V", at = @At("TAIL"))
	private void winterwetter$weissMitPosition(ClientLevel level, double x, double y, double z,
			double xd, double yd, double zd, BlockState state, BlockPos pos, CallbackInfo ci) {
		winterwetter$faerben(state);
	}

	private void winterwetter$faerben(BlockState state) {
		if (state.getBlock() instanceof LeavesBlock || state.getBlock() instanceof VineBlock) {
			((SingleQuadParticle) (Object) this).setColor(1.0F, 1.0F, 1.0F);
		}
	}
}
