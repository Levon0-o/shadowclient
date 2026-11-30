package com.shadowclient.crystal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Controlled, world-independent regression scenarios for End Crystal damage math. */
class CrystalDamageCalculatorTest {
    private static final double EPSILON = 1.0e-9;

    @Test
    void pointBlankUnarmoredFullExposureUsesVanillaImpactFormula() {
        assertEquals(85.0, CrystalDamageCalculator.estimate(0, 6, 1, 0, 0, 0), EPSILON);
    }

    @Test
    void damageFallsToZeroAtExplosionDiameter() {
        assertEquals(0.0, CrystalDamageCalculator.estimate(12, 6, 1, 0, 0, 0), EPSILON);
    }

    @Test
    void distanceAndExposureReduceImpact() {
        assertEquals(32.5, CrystalDamageCalculator.estimate(6, 6, 1, 0, 0, 0), EPSILON);
        assertEquals(12.25, CrystalDamageCalculator.estimate(6, 6, 0.5, 0, 0, 0), EPSILON);
    }

    @Test
    void armorAndToughnessReduceDamage() {
        double unarmored = CrystalDamageCalculator.estimate(0, 6, 1, 0, 0, 0);
        double armored = CrystalDamageCalculator.estimate(0, 6, 1, 20, 0, 0);
        double tough = CrystalDamageCalculator.estimate(0, 6, 1, 20, 8, 0);
        assertTrue(armored < unarmored);
        assertTrue(tough < unarmored);
    }

    @Test
    void protectionEpfsReduceDamageByExpectedFraction() {
        double base = CrystalDamageCalculator.estimate(0, 6, 1, 0, 0, 0);
        assertEquals(base * 0.6, CrystalDamageCalculator.estimate(0, 6, 1, 0, 0, 8), EPSILON);
        assertEquals(0.0, CrystalDamageCalculator.estimate(0, 6, 1, 0, 0, 20), EPSILON);
    }

    @Test
    void invalidInputsAreSafeAndDefensiveInputsAreClamped() {
        assertEquals(0.0, CrystalDamageCalculator.estimate(Double.NaN, 6, 1, 0, 0, 0), EPSILON);
        assertEquals(0.0, CrystalDamageCalculator.estimate(-1, 6, 1, 0, 0, 0), EPSILON);
        assertEquals(85.0, CrystalDamageCalculator.estimate(0, 6, 2, -10, -5, -2), EPSILON);
    }
}
