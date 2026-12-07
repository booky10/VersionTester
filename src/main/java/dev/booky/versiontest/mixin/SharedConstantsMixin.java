package dev.booky.versiontest.mixin;

import net.minecraft.SharedConstants;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SharedConstants.class)
public abstract class SharedConstantsMixin {

    @Shadow
    @Final
    public static int RELEASE_NETWORK_PROTOCOL_VERSION;

    @Inject(method = "getProtocolVersion", at = @At("HEAD"), cancellable = true)
    private static void replaceProtocol(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(RELEASE_NETWORK_PROTOCOL_VERSION);
    }
}
