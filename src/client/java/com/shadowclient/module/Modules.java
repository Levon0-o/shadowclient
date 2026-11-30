package com.shadowclient.module;

import com.shadowclient.module.crystal.CrystalDamage;
import com.shadowclient.module.crystal.CrystalDetector;
import com.shadowclient.module.hud.CoordinatesModule;
import com.shadowclient.module.hud.DirectionModule;
import com.shadowclient.module.hud.FpsModule;
import com.shadowclient.module.movement.SprintModule;

/** Central registration point for every client module. */
public final class Modules {
    private Modules() {}

    public static void registerAll(ModuleRegistry registry) {
        registry.register(new SprintModule());
        registry.register(new CoordinatesModule());
        registry.register(new FpsModule());
        registry.register(new DirectionModule());

        CrystalDetector crystalDetector = new CrystalDetector();
        registry.register(crystalDetector);
        registry.register(new CrystalDamage(crystalDetector));
    }
}
