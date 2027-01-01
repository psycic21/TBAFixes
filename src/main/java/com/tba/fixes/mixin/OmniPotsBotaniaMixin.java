package com.tba.fixes.mixin;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import velrondevs.botania.integration.omnipots.OmniPotsSoils;

@Pseudo
@Mixin(targets = "com.kirarra.omnipots.ExampleMod")
public abstract class OmniPotsBotaniaMixin {
    @Inject(method = {"isSoil", "isDirt"}, at = @At("RETURN"), cancellable = true, require = 0)
    private static void tbafixes$botaniaSoilsStatic(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && OmniPotsSoils.isBotaniaSoil(stack)) {
            cir.setReturnValue(true);
        }
    }
}
