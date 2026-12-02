package com.visualplus.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VisualPlusConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("visualplus.json");
	private static VisualPlusConfig instance = new VisualPlusConfig();

	public boolean fovEnabled = false;
	public int fov = 110;

	public boolean cameraEnabled = false;
	public int cameraDistance = 4;
	public boolean cameraThroughWalls = false;

	public static VisualPlusConfig get() {
		return instance;
	}

	public static void load() {
		try {
			if (Files.exists(FILE)) {
				VisualPlusConfig loaded = GSON.fromJson(Files.readString(FILE), VisualPlusConfig.class);
				if (loaded != null) instance = loaded;
			}
		} catch (Exception e) {
			System.err.println("[VisualPlus] 설정 로드 실패, 기본값 사용: " + e);
		}
		instance.fov = Math.max(30, Math.min(180, instance.fov));
		instance.cameraDistance = Math.max(1, Math.min(30, instance.cameraDistance));
	}

	public static void save() {
		try {
			Files.writeString(FILE, GSON.toJson(instance));
		} catch (IOException e) {
			System.err.println("[VisualPlus] 설정 저장 실패: " + e);
		}
	}
}
