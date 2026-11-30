package com.shadowclient.module.crystal;

import com.shadowclient.module.Category;
import com.shadowclient.module.Module;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tracks currently loaded End Crystals within 12 blocks of the local player.
 *
 * <p>The module is informational only: it does not place or break crystals. The snapshot
 * is refreshed on the client end tick, discarded on world/player changes, and cleared
 * immediately when disabled. Position and distance values are immutable snapshot data.</p>
 */
public final class CrystalDetector extends Module {
    private static final double SEARCH_RADIUS = 12.0;

    private final List<CrystalInfo> crystals = new ArrayList<>();
    private final List<CrystalInfo> readOnlyCrystals = Collections.unmodifiableList(crystals);
    private ClientLevel lastLevel;
    private Player lastPlayer;

    public CrystalDetector() {
        super("Crystal Detector", "Tracks nearby loaded End Crystals and their distances.", Category.MISC);
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    /** Current live snapshot. The returned list is read-only and updated on client ticks. */
    public List<CrystalInfo> crystals() {
        return readOnlyCrystals;
    }

    public int count() {
        return crystals.size();
    }

    private void tick(Minecraft client) {
        ClientLevel level = client.level;
        Player player = client.player;
        if (!enabled() || level == null || player == null) {
            clear(level, player);
            return;
        }

        if (level != lastLevel || player != lastPlayer) {
            crystals.clear();
            lastLevel = level;
            lastPlayer = player;
        }

        AABB searchBounds = player.getBoundingBox().inflate(SEARCH_RADIUS);
        crystals.clear();
        for (EndCrystal crystal : level.getEntitiesOfClass(EndCrystal.class, searchBounds)) {
            if (crystal == null || crystal.isRemoved()) {
                continue;
            }
            Vec3 position = crystal.position();
            double distance = position.distanceTo(player.position());
            if (distance <= SEARCH_RADIUS) {
                crystals.add(new CrystalInfo(position.x, position.y, position.z, distance));
            }
        }
    }

    private void clear(ClientLevel level, Player player) {
        crystals.clear();
        lastLevel = level;
        lastPlayer = player;
    }

    @Override
    protected void onDisable() {
        crystals.clear();
        lastLevel = null;
        lastPlayer = null;
    }

    @Override
    public String detail() {
        return enabled() ? count() + " nearby" : "Disabled";
    }

    /** Immutable world-position and player-distance snapshot for a detected crystal. */
    public record CrystalInfo(double x, double y, double z, double distance) {}
}
