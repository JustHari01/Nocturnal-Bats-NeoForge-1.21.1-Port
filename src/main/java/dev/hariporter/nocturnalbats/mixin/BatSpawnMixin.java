package dev.hariporter.nocturnalbats.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** NeoForge 1.21.1 mapping of Estecka's Nocturnal Bats, MIT. */
@Mixin(Bat.class)
public abstract class BatSpawnMixin {
    @Redirect(method="checkBatSpawnRules", at=@At(value="INVOKE", target="Lnet/minecraft/core/BlockPos;getY()I"), require=1, allow=1)
    private static int nocturnalbats$ignoreOnlyBatSpawnAltitude(BlockPos pos) {
        return Integer.MIN_VALUE;
    }

    @Redirect(method="checkBatSpawnRules", at=@At(value="INVOKE", target="Lnet/minecraft/world/level/LevelAccessor;getMaxLocalRawBrightness(Lnet/minecraft/core/BlockPos;)I"), require=1, allow=1)
    private static int nocturnalbats$scaleOnlyAmbientSkylight(LevelAccessor level, BlockPos pos) {
        return level.getMaxLocalRawBrightness(pos, level.getSkyDarken() * 2);
    }
}
