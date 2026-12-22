package dev.cip.ciphud;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.FloatSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ConfigScreen {
	public static Screen create(Screen parent) {
		ConfigCategory.Builder toggle = category("toggle");
		ConfigCategory.Builder scale = category("scale");
		ConfigCategory.Builder position = category("position");
		ConfigCategory.Builder rounded = category("rounded");

		rounded.option(Option.<Integer>createBuilder()
				.name(Component.translatable("ciphud.option.radius"))
				.binding(3, Config::radius, Config::setRadius)
				.controller(o -> IntegerSliderControllerBuilder.create(o).range(1, 8).step(1))
				.build());

		for (Part p : Part.values()) {
			Config.Entry e = Config.get(p);
			toggle.option(Option.<Boolean>createBuilder()
					.name(Component.translatable(p.key()))
					.binding(true, () -> e.enabled, v -> e.enabled = v)
					.controller(TickBoxControllerBuilder::create)
					.build());
			scale.option(Option.<Float>createBuilder()
					.name(Component.translatable(p.key()))
					.binding(1f, () -> e.scale, v -> e.scale = v)
					.controller(o -> FloatSliderControllerBuilder.create(o).range(0.5f, 2f).step(0.05f))
					.build());
			position.group(OptionGroup.createBuilder()
					.name(Component.translatable(p.key()))
					.option(offset("X", () -> e.x, v -> e.x = v))
					.option(offset("Y", () -> e.y, v -> e.y = v))
					.build());
			if (p.canRound) {
				rounded.option(Option.<Boolean>createBuilder()
						.name(Component.translatable(p.key()))
						.binding(true, () -> e.rounded, v -> e.rounded = v)
						.controller(TickBoxControllerBuilder::create)
						.build());
			}
		}

		return YetAnotherConfigLib.createBuilder()
				.title(Component.literal("CipHud"))
				.category(toggle.build())
				.category(scale.build())
				.category(position.build())
				.category(rounded.build())
				.save(Config::save)
				.build()
				.generateScreen(parent);
	}

	private static ConfigCategory.Builder category(String name) {
		return ConfigCategory.createBuilder().name(Component.translatable("ciphud.category." + name));
	}

	private static Option<Integer> offset(String axis, java.util.function.Supplier<Integer> get,
			java.util.function.Consumer<Integer> set) {
		return Option.<Integer>createBuilder()
				.name(Component.literal(axis))
				.binding(0, get, set)
				.controller(o -> IntegerSliderControllerBuilder.create(o).range(-800, 800).step(1))
				.build();
	}
}
