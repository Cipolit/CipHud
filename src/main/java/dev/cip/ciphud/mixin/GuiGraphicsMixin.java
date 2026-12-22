package dev.cip.ciphud.mixin;

import dev.cip.ciphud.CipHud;
import dev.cip.ciphud.Config;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public abstract class GuiGraphicsMixin {
	@Shadow
	public abstract void fill(int x0, int y0, int x1, int y1, int color);

	// Every flat HUD background (chat, tab, scoreboard, subtitles, actionbar) goes through fill.
	@Inject(method = "fill(IIIII)V", at = @At("HEAD"), cancellable = true)
	private void ciphud$roundFill(int x0, int y0, int x1, int y1, int color, CallbackInfo ci) {
		if (!CipHud.rounding || x1 - x0 < 6 || y1 - y0 < 6) return;
		ciphud$rounded(x0, y0, x1, y1, color);
		ci.cancel();
	}

	// Potion effect boxes are textures, so swap them for a rounded fill.
	@Inject(method = "blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
			at = @At("HEAD"), cancellable = true)
	private void ciphud$roundEffect(GuiPipeline pipeline, Identifier sprite, int x, int y, int w, int h, CallbackInfo ci) {
		if (!CipHud.rounding || !sprite.getPath().contains("effect_background")) return;
		ciphud$rounded(x, y, x + w, y + h, sprite.getPath().contains("ambient") ? 0xB0203848 : 0xB0101010);
		ci.cancel();
	}

	private void ciphud$rounded(int x0, int y0, int x1, int y1, int color) {
		boolean was = CipHud.rounding;
		CipHud.rounding = false; // our own fill calls must not recurse
		int r = Math.min(Config.radius(), Math.min(x1 - x0, y1 - y0) / 2);
		for (int i = 0; i < r; i++) {
			double dy = r - i - 0.5;
			int inset = (int) Math.round(r - Math.sqrt(r * r - dy * dy));
			fill(x0 + inset, y0 + i, x1 - inset, y0 + i + 1, color);
			fill(x0 + inset, y1 - i - 1, x1 - inset, y1 - i, color);
		}
		if (y1 - r > y0 + r) fill(x0, y0 + r, x1, y1 - r, color);
		CipHud.rounding = was;
	}
}
