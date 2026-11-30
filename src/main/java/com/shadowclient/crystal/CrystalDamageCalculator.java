package com.shadowclient.crystal;

/**
 * Pure, deterministic End Crystal explosion-damage approximation.
 *
 * <p>The estimate uses Minecraft's vanilla explosion impact formula, followed by the
 * standard armor/toughness reduction and an explicitly supplied protection EPF value.
 * Exposure must be supplied by the caller (0..1); this class deliberately has no world,
 * entity, or rendering dependencies so its math can be tested independently.</p>
 */
public final class CrystalDamageCalculator {
    private static final double MAX_PROTECTION_EPFS = 20.0;

    private CrystalDamageCalculator() {}

    /**
     * Estimates health damage from an explosion.
     *
     * @param distance distance from explosion center to the entity's explosion sample point
     * @param power vanilla explosion power (an End Crystal uses power 6)
     * @param exposure ray-sampled visibility fraction, clamped to 0..1
     * @param armor armor points, clamped to 0..30
     * @param toughness armor toughness, clamped to 0..20
     * @param protectionEpfs combined explosion-protection EPF, clamped to 0..20
     * @return non-negative estimated health damage
     */
    public static double estimate(double distance, double power, double exposure,
                                  double armor, double toughness, double protectionEpfs) {
        if (!Double.isFinite(distance) || !Double.isFinite(power)
                || !Double.isFinite(exposure) || !Double.isFinite(armor)
                || !Double.isFinite(toughness) || !Double.isFinite(protectionEpfs)
                || distance < 0.0 || power <= 0.0) {
            return 0.0;
        }

        double diameter = power * 2.0;
        double impact = (1.0 - distance / diameter) * clamp(exposure, 0.0, 1.0);
        if (impact <= 0.0) {
            return 0.0;
        }

        // Vanilla explosion impact-to-damage conversion, before defensive reductions.
        double damage = ((impact * impact + impact) * 0.5 * 7.0 * diameter) + 1.0;

        double safeArmor = clamp(armor, 0.0, 30.0);
        double safeToughness = clamp(toughness, 0.0, 20.0);
        double armorDivisor = 2.0 + safeToughness / 4.0;
        double armorReduction = clamp(safeArmor - damage / armorDivisor,
                safeArmor * 0.2, 20.0);
        damage *= 1.0 - armorReduction / 25.0;

        double epfs = clamp(protectionEpfs, 0.0, MAX_PROTECTION_EPFS);
        damage *= 1.0 - epfs / MAX_PROTECTION_EPFS;
        return Math.max(0.0, damage);
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
