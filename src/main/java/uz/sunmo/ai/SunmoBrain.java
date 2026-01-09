package uz.sunmo.ai;

import net.minecraft.entity.player.PlayerEntity;
import uz.sunmo.entity.SunmoEntity;

/**
 * SUNMO AI BRAIN
 * Aqlli qarorlar, player tahlili va holat boshqaruvi
 */
public final class SunmoBrain {

    private SunmoBrain() {
        // static class
    }

    /**
     * THINK — har tick chaqiriladi
     * Sunmo qaror qabul qiladi, holat va taktika belgilaydi
     */
    public static void think(SunmoEntity sunmo, PlayerEntity player) {

        if (player == null || sunmo.getWorld().isClient) return;

        double distance = sunmo.distanceTo(player);

        // === State update ===
        SunmoState currentState = sunmo.getState();

        switch (currentState) {

            case STALK -> {
                // Playerni kuzatish, holatni oshirish sharti bilan
                if (distance < 20 || player.experienceLevel > 5) {
                    sunmo.setState(currentState.next());
                }
            }

            case HUNT -> {
                // Player kuchini sinash
                if (distance < 15 && player.getHealth() < 10) {
                    sunmo.setState(currentState.next());
                }
                // kuzatish va pozitsiya o‘zgartirish
                followPlayer(sunmo, player);
            }

            case DESTROY -> {
                // Uyga hujum, tuzoq
                if (distance < 10) {
                    destroyHome(sunmo, player);
                }
            }

            case EXECUTE -> {
                // Player o‘lmaguncha hujum
                attackPlayer(sunmo, player);
            }
        }
    }

    // === HELPER METHODS ===

    private static void followPlayer(SunmoEntity sunmo, PlayerEntity player) {
        sunmo.getNavigation().startMovingTo(player, 1.2);
    }

    private static void destroyHome(SunmoEntity sunmo, PlayerEntity player) {
        // Player yonidagi blokni buzish (oddiy misol)
        sunmo.getWorld().breakBlock(player.getBlockPos().add(1,0,0), true, sunmo);
    }

    private static void attackPlayer(SunmoEntity sunmo, PlayerEntity player) {
        if (sunmo.squaredDistanceTo(player) < 4) {
            sunmo.tryAttack(player);
        } else {
            followPlayer(sunmo, player);
        }
    }
}