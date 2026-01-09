package uz.sunmo.util;

import net.minecraft.util.math.BlockPos;

import java.util.Random;

/**
 * SUNMO Utility
 * Yordamchi funksiyalar
 */
public final class SunmoUtil {

    private static final Random RANDOM = new Random();

    private SunmoUtil() {
        // static helper class
    }

    /**
     * Masofa hisoblash squaredDistance
     */
    public static double distanceSquared(BlockPos a, BlockPos b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        double dz = a.getZ() - b.getZ();
        return dx*dx + dy*dy + dz*dz;
    }

    /**
     * Random integer [min, max]
     */
    public static int randomInt(int min, int max) {
        if (min >= max) return min;
        return RANDOM.nextInt(max - min + 1) + min;
    }

    /**
     * Random double [min, max)
     */
    public static double randomDouble(double min, double max) {
        if (min >= max) return min;
        return min + (max - min) * RANDOM.nextDouble();
    }

    /**
     * BlockPos ga random offset qo‘shish
     */
    public static BlockPos randomOffset(BlockPos pos, int radius) {
        int dx = randomInt(-radius, radius);
        int dy = randomInt(-1, 1); // vertikal kichik offset
        int dz = randomInt(-radius, radius);
        return pos.add(dx, dy, dz);
    }

    /**
     * Clamp double value
     */
    public static double clamp(double val, double min, double max) {
        if (val < min) return min;
        if (val > max) return max;
        return val;
    }
}