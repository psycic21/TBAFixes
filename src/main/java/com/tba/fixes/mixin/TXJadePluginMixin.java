package com.tba.fixes.mixin;

import com.tba.fixes.compat.TXBrazierJadeCompat;
import com.thaumaturgicexploration.brazier.SoulBrazierBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import snownee.jade.api.IComponentProvider;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;

@Pseudo
@Mixin(targets = "com.thaumaturgicexploration.compat.TXJadePlugin")
public abstract class TXJadePluginMixin {
    @Inject(method = "register", at = @At("HEAD"), cancellable = true, require = 0)
    private void tbafixes$registerSplitServerProvider(IWailaCommonRegistration registration, CallbackInfo ci) {
        registration.registerBlockDataProvider(TXBrazierJadeCompat.BrazierServerProvider.INSTANCE, SoulBrazierBlockEntity.class);
        ci.cancel();
    }

    @Redirect(
        method = "registerClient",
        at = @At(
            value = "INVOKE",
            target = "Lsnownee/jade/api/IWailaClientRegistration;registerBlockComponent(Lsnownee/jade/api/IComponentProvider;Ljava/lang/Class;)V"
        ),
        require = 0
    )
    private void tbafixes$redirectClientProvider(IWailaClientRegistration registration, IComponentProvider<?> provider, Class<?> blockClass) {
        if (provider != null && provider.getClass().getName().equals("com.thaumaturgicexploration.compat.TXJadePlugin$BrazierData")) {
            registration.registerBlockComponent(TXBrazierJadeCompat.BrazierClientProvider.INSTANCE, (Class) blockClass);
        } else {
            registration.registerBlockComponent(provider, (Class) blockClass);
        }
    }
}
