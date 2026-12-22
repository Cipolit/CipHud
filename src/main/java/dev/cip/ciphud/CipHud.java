package dev.cip.ciphud;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class CipHud implements ClientModInitializer {
	/** Element being drawn with rounded backgrounds, read by the mixin. Render thread only. */
	public static boolean rounding;

	@Override
	public void onInitializeClient() {
		Config.load();
		wrap(Part.ACTIONBAR, VanillaHudElements.OVERLAY_MESSAGE);
		wrap(Part.HOTBAR, VanillaHudElements.HOTBAR, VanillaHudElements.ARMOR_BAR, VanillaHudElements.HEALTH_BAR,
				VanillaHudElements.FOOD_BAR, VanillaHudElements.AIR_BAR, VanillaHudElements.MOUNT_HEALTH,
				VanillaHudElements.INFO_BAR, VanillaHudElements.INFO_BAR_FOREGROUND,
				VanillaHudElements.EXPERIENCE_LEVEL, VanillaHudElements.HELD_ITEM_TOOLTIP);
		wrap(Part.CHAT, VanillaHudElements.CHAT);
		wrap(Part.TAB, VanillaHudElements.PLAYER_LIST);
		wrap(Part.SCOREBOARD, VanillaHudElements.SCOREBOARD);
		wrap(Part.SUBTITLES, VanillaHudElements.SUBTITLES);
		wrap(Part.EFFECTS, VanillaHudElements.MOB_EFFECTS);

		KeyMapping open = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.ciphud.config",
				InputConstants.Type.KEYBOARD, InputConstants.KEY_RSHIFT, KeyMapping.Category.MISC));
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (open.consumeClick()) client.gui.setScreen(ConfigScreen.create(null));
		});
	}

	private static void wrap(Part part, Identifier... ids) {
		for (Identifier id : ids) {
			HudElementRegistry.replaceElement(id, original -> new HudElement() {
				@Override
				public void update(DeltaTracker delta) {
					original.update(delta);
				}

				@Override
				public void extractRenderState(GuiGraphicsExtractor g) {
					draw(part, original, g);
				}
			});
		}
	}

	private static void draw(Part part, HudElement original, GuiGraphicsExtractor g) {
		Config.Entry e = Config.get(part);
		if (!e.enabled) return;
		float ax = part.anchorX * g.guiWidth();
		float ay = part.anchorY * g.guiHeight() + part.offsetY;
		g.pose().pushMatrix();
		g.pose().translate(ax + e.x, ay + e.y);
		g.pose().scale(e.scale, e.scale);
		g.pose().translate(-ax, -ay);
		rounding = part.canRound && e.rounded;
		try {
			original.extractRenderState(g);
		} finally {
			rounding = false;
			g.pose().popMatrix();
		}
	}
}
