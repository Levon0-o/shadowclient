package com.shadowclient.module.crystal;

import com.shadowclient.crystal.CrystalDamageCalculator;
import com.shadowclient.module.Category;
import com.shadowclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

/**
 * Displays a conservative informational self-damage estimate for the nearest detected
 * crystal. The current module estimate assumes full exposure and zero enchantment EPF;
 * callers needing exact estimates should supply world exposure and protection explicitly
 * to {@link CrystalDamageCalculator}.
 */
public final class CrystalDamage extends Module {
    private final CrystalDetector detector;

    public CrystalDamage(CrystalDetector detector) {
        super("Crystal Damage", "Estimates nearby End Crystal explosion damage; no combat actions.", Category.MISC);
        this.detector = detector;
    }

    @Override
    public String detail() {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (!enabled() || player == null || client.level == null) {
            return enabled() ? "No world" : "Disabled";
        }
        if (detector.crystals().isEmpty()) {
            return "No nearby crystals";
        }

        double nearestDistance = Double.POSITIVE_INFINITY;
        for (CrystalDetector.CrystalInfo crystal : detector.crystals()) {
            nearestDistance = Math.min(nearestDistance, crystal.distance());
        }
        double estimate = CrystalDamageCalculator.estimate(nearestDistance, 6.0, 1.0,
                player.getArmorValue(), 0.0, 0.0);
        return String.format(java.util.Locale.ROOT, "Self %.1f (max exposure)", estimate);
    }
}
