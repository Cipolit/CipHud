package dev.cip.ciphud;

import java.util.Locale;

/** HUD groups. anchor = the screen point that stays fixed while scaling. */
public enum Part {
	ACTIONBAR(0.5f, 1, -68, true),
	HOTBAR(0.5f, 1, 0, false),
	CHAT(0, 1, -40, true),
	TAB(0.5f, 0, 0, true),
	SCOREBOARD(1, 0.5f, 0, true),
	SUBTITLES(1, 1, -30, true),
	EFFECTS(1, 0, 0, true);

	public final float anchorX, anchorY;
	public final int offsetY;
	public final boolean canRound;

	Part(float anchorX, float anchorY, int offsetY, boolean canRound) {
		this.anchorX = anchorX;
		this.anchorY = anchorY;
		this.offsetY = offsetY;
		this.canRound = canRound;
	}

	public String key() {
		return "ciphud.part." + name().toLowerCase(Locale.ROOT);
	}
}
