package uz.sunmo.world;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

/**
 * SUNMO Home Tracker
 * Player uyini aniqlash va xotirada saqlash
 */
public final class HomeTracker {

    private HomeTracker() {
        // static class
    }

    /**
     * Player uyini taxminiy aniqlash
     * Oddiy: birinchi joylashgan pozitsiyani saqlaydi
     */
    public static BlockPos trackHome(PlayerEntity player, BlockPos lastKnown) {
        if (lastKnown != null) return lastKnown;

        // Oddiy logika: player pozitsiyasi — uy markazi
        BlockPos homePos = player.getBlockPos();

        // Qo‘shimcha: yerni tekshirish mumkin (yaqin chest/bloklar)
        return homePos;
    }
}