package com.visualplus.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ConfigScreenFactory {
	public static Screen create(Screen parent) {
		VisualPlusConfig c = VisualPlusConfig.get();

		ConfigBuilder builder = ConfigBuilder.create()
				.setParentScreen(parent)
				.setTitle(Text.literal("Visual Plus"))
				.setSavingRunnable(VisualPlusConfig::save);
		ConfigEntryBuilder e = builder.entryBuilder();

		ConfigCategory fov = builder.getOrCreateCategory(Text.literal("시야각 (FOV)"));
		fov.addEntry(e.startBooleanToggle(Text.literal("FOV 확장 사용"), c.fovEnabled)
				.setDefaultValue(false)
				.setSaveConsumer(v -> c.fovEnabled = v)
				.build());
		fov.addEntry(e.startIntSlider(Text.literal("FOV 값"), c.fov, 30, 180)
				.setDefaultValue(110)
				.setSaveConsumer(v -> c.fov = v)
				.build());

		ConfigCategory cam = builder.getOrCreateCategory(Text.literal("3인칭 카메라"));
		cam.addEntry(e.startBooleanToggle(Text.literal("카메라 거리 확장 사용"), c.cameraEnabled)
				.setDefaultValue(false)
				.setSaveConsumer(v -> c.cameraEnabled = v)
				.build());
		cam.addEntry(e.startIntSlider(Text.literal("카메라 거리 (칸)"), c.cameraDistance, 1, 30)
				.setDefaultValue(4)
				.setSaveConsumer(v -> c.cameraDistance = v)
				.build());
		cam.addEntry(e.startBooleanToggle(Text.literal("벽 통과 카메라 (서버 허락 필요)"), c.cameraThroughWalls)
				.setDefaultValue(false)
				.setSaveConsumer(v -> c.cameraThroughWalls = v)
				.build());

		return builder.build();
	}
}
