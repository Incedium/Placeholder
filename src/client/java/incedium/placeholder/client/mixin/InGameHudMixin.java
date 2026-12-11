package incedium.placeholder.client.mixin;

import incedium.placeholder.client.ModHeldItemRenderer;
import incedium.placeholder.client.PlaceholderClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(
            method = "renderCrosshair",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hideCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (PlaceholderClient.INSTANCE.isMagnifying() && System.currentTimeMillis() - ModHeldItemRenderer.INSTANCE.getInspectionStart() > 250) {
            ci.cancel();
        }
    }
}
