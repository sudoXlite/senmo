package uz.sunmo.ai;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

/**
 * SUNMO Memory
 * Player harakatlarini eslab qolish
 */
public class SunmoMemory {

    private BlockPos lastKnownHome;
    private int lastPlayerLevel;
    private long lastSeenTick;

    public SunmoMemory() {
        this.lastKnownHome = null;
        this.lastPlayerLevel = 0;
        this.lastSeenTick = 0;
    }

    /**
     * Player ma'lumotlarini yangilash
     */
    public void updateMemory(PlayerEntity player, long currentTick) {
        this.lastKnownHome = player.getBlockPos();
        this.lastPlayerLevel = player.experienceLevel;
        this.lastSeenTick = currentTick;
    }

    /**
     * Player uyini olish
     */
    public BlockPos getLastKnownHome() {
        return lastKnownHome;
    }

    /**
     * Player darajasi
     */
    public int getLastPlayerLevel() {
        return lastPlayerLevel;
    }

    /**
     * Oxirgi ko‘rilgan vaqt
     */
    public long getLastSeenTick() {
        return lastSeenTick;
    }

    /**
     * Check: player juda uzoqda bo‘lsa (forgetting)
     */
    public boolean isPlayerForgotten(long currentTick) {
        return (currentTick - lastSeenTick) > 12000; // taxminan 10 daqiqa
    }
}