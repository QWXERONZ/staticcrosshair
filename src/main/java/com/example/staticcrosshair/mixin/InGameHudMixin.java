package com.example.staticcrosshair.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @ModifyExpressionValue(
        method = "renderCrosshair",
        at = @At(value = "FIELD",
                 target = "Lnet/minecraft/client/gl/RenderPipelines;CROSSHAIR:Lcom/mojang/blaze3d/pipeline/RenderPipeline;"),
        require = 1
    )
    private RenderPipeline staticcrosshair$noInvert(RenderPipeline original) {
        return RenderPipelines.GUI_TEXTURED;
    }
}
