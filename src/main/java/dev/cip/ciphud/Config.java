package dev.cip.ciphud;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

public class Config {
	public static class Entry {
		public boolean enabled = true;
		public float scale = 1f;
		public int x, y;
		public boolean rounded = true;
	}

	private static final class Data {
		int radius = 3;
		Map<Part, Entry> parts = new EnumMap<>(Part.class);
	}

	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("ciphud.json");
	private static Data data = new Data();

	public static Entry get(Part part) {
		return data.parts.computeIfAbsent(part, p -> new Entry());
	}

	public static int radius() {
		return data.radius;
	}

	public static void setRadius(int radius) {
		data.radius = radius;
	}

	public static void load() {
		if (!Files.exists(FILE)) return;
		try {
			Data loaded = GSON.fromJson(Files.readString(FILE), Data.class);
			if (loaded != null && loaded.parts != null) {
				loaded.parts.remove(null);
				loaded.parts.values().removeIf(e -> e == null);
				data = loaded;
			}
		} catch (IOException | RuntimeException ex) {
			System.err.println("[CipHud] config rusak, pakai default: " + ex);
		}
	}

	public static void save() {
		try {
			Files.writeString(FILE, GSON.toJson(data));
		} catch (IOException ex) {
			System.err.println("[CipHud] gagal simpan config: " + ex);
		}
	}
}
