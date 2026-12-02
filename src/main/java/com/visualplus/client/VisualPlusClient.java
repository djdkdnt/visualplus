package com.visualplus.client;

import com.visualplus.config.VisualPlusConfig;
import com.visualplus.mixin.SimpleOptionAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;

public class VisualPlusClient implements ClientModInitializer {
	// FOV를 덮어쓰기 전 바닐라 값 (복원용)
	private Integer originalFov = null;

	@Override
	public void onInitializeClient() {
		VisualPlusConfig.load();
		ClientTickEvents.END_CLIENT_TICK.register(this::tick);
		ClientLifecycleEvents.CLIENT_STOPPING.register(client -> restore(client));
	}

	private void tick(MinecraftClient client) {
		if (client.options == null) return;
		VisualPlusConfig c = VisualPlusConfig.get();
		SimpleOption<Integer> opt = client.options.getFov();

		if (c.fovEnabled) {
			if (originalFov == null) originalFov = opt.getValue();
			if (opt.getValue() != c.fov) {
				setRaw(opt, c.fov);
			}
		} else {
			restore(client);
		}
	}

	private void restore(MinecraftClient client) {
		if (originalFov != null && client.options != null) {
			setRaw(client.options.getFov(), Math.max(30, Math.min(110, originalFov)));
			originalFov = null;
		}
	}

	@SuppressWarnings("unchecked")
	private void setRaw(SimpleOption<Integer> opt, int value) {
		((SimpleOptionAccessor<Integer>) (Object) opt).visualplus$setRawValue(value);
	}
}
