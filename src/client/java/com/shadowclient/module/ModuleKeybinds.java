package com.shadowclient.module;

import com.mojang.blaze3d.platform.InputConstants;
import com.shadowclient.ShadowClient;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.util.IdentityHashMap;
import java.util.Map;

/** Registers persisted module key mappings once during client initialization. */
public final class ModuleKeybinds {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("shadowclient", "modules"));
    private static final Map<Module, KeyMapping> MAPPINGS = new IdentityHashMap<>();

    private ModuleKeybinds() {}

    public static void register(ModuleRegistry registry) {
        for (Module module : registry.all()) {
            int keyCode = module.keyCode();
            if (keyCode <= 0 || keyCode == InputConstants.UNKNOWN.getValue()) {
                continue;
            }
            KeyMapping mapping = new KeyMapping(
                    "key.shadowclient.module." + module.name().toLowerCase().replace(' ', '_'),
                    InputConstants.Type.KEYBOARD,
                    keyCode,
                    CATEGORY
            );
            MAPPINGS.put(module, KeyMappingHelper.registerKeyMapping(mapping));
        }
    }

    public static void tick() {
        for (Map.Entry<Module, KeyMapping> entry : MAPPINGS.entrySet()) {
            while (entry.getValue().consumeClick()) {
                entry.getKey().toggle();
                ShadowClient.saveConfig();
            }
        }
    }
}
