package dev.booky.versiontest.mixin;

import net.minecraft.SharedConstants;
import net.minecraft.WorldVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldVersion.Simple.class)
public abstract class WorldVersionSimpleMixin {

    @Inject(method = "protocolVersion", at = @At("HEAD"), cancellable = true)
    private void replaceProtocol(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(SharedConstants.getProtocolVersion());
    }
}
