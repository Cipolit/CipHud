package dev.cip.ciphud;

/** HUD groups. anchor = the screen point that stays fixed while scaling. */
public enum Part {
	ACTIONBAR("Actionbar", 0.5f, 1, -68, true),
	HOTBAR("Area Hotbar", 0.5f, 1, 0, false),
	CHAT("Chat", 0, 1, -40, true),
	TAB("Tab List", 0.5f, 0, 0, true),
	SCOREBOARD("Scoreboard", 1, 0.5f, 0, true),
	SUBTITLES("Subtitles", 1, 1, -30, true),
	EFFECTS("Potion Effects", 1, 0, 0, true);

	public final String label;
	public final float anchorX, anchorY;
	public final int offsetY;
	public final boolean canRound;

	Part(String label, float anchorX, float anchorY, int offsetY, boolean canRound) {
		this.label = label;
		this.anchorX = anchorX;
		this.anchorY = anchorY;
		this.offsetY = offsetY;
		this.canRound = canRound;
	}
}
