package com.tba.fixes.mixin;

import com.tba.fixes.compat.DhTintGuard;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "com.leclowndu93150.thaumaturge.client.color.PlantBlockColors$ManaPodTint")
public abstract class ManaPodTintMixin {
    @Redirect(
        method = "colorInWorld",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/block/BlockAndTintGetter;getBlockEntity(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;"
        ),
        require = 0
    )
    private BlockEntity tbafixes$guardDhTintGetter(BlockAndTintGetter getter, BlockPos pos) {
        if (DhTintGuard.isDhTintOverrider(getter)) {
            return null;
        }
        return getter.getBlockEntity(pos);
    }
}