package com.example.staticcrosshair.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Ванильный прицел рисуется пайплайном CROSSHAIR с инвертирующим блендом
 * (цвет зависит от фона). Подменяем его на обычный GUI-пайплайн с альфа-блендом:
 * тогда цвет статичный, а любой tint (в т.ч. от Crosshair Indicator PLUS)
 * применяется как есть. Мы трогаем только аргумент 0 (пайплайн), цвет не трогаем,
 * поэтому с миксинами другого мода конфликта нет.
 */
@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @ModifyArg(
        method = "renderCrosshair",
        at = @At(value = "INVOKE",
                 target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture"),
        index = 0,
        require = 1
    )
    private RenderPipeline staticcrosshair$noInvert(RenderPipeline original) {
        return original == RenderPipelines.CROSSHAIR ? RenderPipelines.GUI_TEXTURED : original;
    }
}
