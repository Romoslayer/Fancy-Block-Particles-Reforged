package hantonik.fbp.mixin;

import hantonik.fbp.platform.Services;
import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Missing sampler with Iris workaround
@Mixin(targets = "com.mojang.renderpearl.frontend.FrontendGpuDevice")
public abstract class MixinFrontendGpuDevice {
    @Final
    @Mutable
    @Shadow
    public boolean strictValidation;

    // 26.4 turned the static STRICT_VALIDATION into a per-device field, set from GpuDebugOptions in the constructor
    @Inject(method = "<init>", at = @At("TAIL"))
    private void init(CallbackInfo callback) {
        try {
            Services.class.getClassLoader().loadClass("net.irisshaders.iris.api.v0.IrisApi");

            this.strictValidation = false;
        } catch (ClassNotFoundException ignored) {
        }

        LogManager.getLogger("FrontendGpuDevice").info("Setting RenderPearl's FrontendGpuDevice.strictValidation to [{}]", this.strictValidation);
    }
}
