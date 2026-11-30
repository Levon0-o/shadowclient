package com.shadowclient;

import com.mojang.blaze3d.platform.InputConstants;
import com.shadowclient.config.ConfigManager;
import com.shadowclient.gui.ClickGuiScreen;
import com.shadowclient.module.Module;
import com.shadowclient.module.ModuleRegistry;
import com.shadowclient.module.Modules;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class ShadowClient implements ClientModInitializer {
    public static final ModuleRegistry MODULES = new ModuleRegistry();
    public static final ConfigManager CONFIG = new ConfigManager();
    private static final KeyMapping.Category KEY_CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("shadowclient", "main"));
    private static KeyMapping openGuiKey;

    @Override
    public void onInitializeClient() {
        Modules.registerAll(MODULES);
        CONFIG.load(MODULES);
        openGuiKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.shadowclient.open_gui",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_RIGHT_SHIFT,
                KEY_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.consumeClick()) {
                if (client.gui.screen() == null) {
                    client.gui.setScreen(new ClickGuiScreen());
                }
            }
            for (Module module : MODULES.all()) {
                int code = module.keyCode();
                if (code != InputConstants.UNKNOWN.getValue()) {
                    // Module key mappings are handled by the shared key polling layer.
                    ModuleKeybinds.tick(client, module);
                }
            }
        });
    }

    public static void saveConfig() {
        CONFIG.save(MODULES);
    }
}
