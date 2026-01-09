package uz.sunmo.ai;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import uz.sunmo.entity.SunmoEntity;
import uz.sunmo.util.SunmoUtil;
import uz.sunmo.world.HomeTracker;

/**
 * SUNMO Dynamic AI Loop
 * Aqlli harakatlar, player kuzatuv va horror effects
 */
public final class SunmoAIHandler {

    private SunmoAIHandler() {
        // static class
    }

    public static void tickAI(SunmoEntity sunmo, PlayerEntity player, long worldTick) {
        if (player == null || sunmo.getWorld().isClient) return;

        // === Update memory ===
        SunmoMemory memory = sunmo.getMemory();
        memory.updateMemory(player, worldTick);

        // === Check player distance ===
        double distance = sunmo.distanceTo(player);

        // === State transition logic ===
        SunmoState currentState = sunmo.getState();

        switch (currentState) {

            case STALK:
                if (distance < 25 || player.experienceLevel > 5) {
                    sunmo.setState(currentState.next());
                } else {
                    stalkPlayer(sunmo, player);
                }
                break;

            case HUNT:
                huntPlayer(sunmo, player, distance);
                break;

            case DESTROY:
                destroyPlayerHome(sunmo, player, memory.getLastKnownHome());
                break;

            case EXECUTE:
                executePlayer(sunmo, player, distance);
                break;
        }

        // === Random horror effects ===
        maybeScarePlayer(player, distance);
    }

    // === HELPER METHODS ===

    private static void stalkPlayer(SunmoEntity sunmo, PlayerEntity player) {
        // orqasida kuzatish, ko‘rinmaydi
        BlockPos target = SunmoUtil.randomOffset(player.getBlockPos(), 5);
        sunmo.getNavigation().startMovingTo(target, 0.8);
    }

    private static void huntPlayer(SunmoEntity sunmo, PlayerEntity player, double distance) {
        if (distance < 15 && player.getHealth() < 10) {
            sunmo.setState(SunmoState.DESTROY);
        } else {
            sunmo.getNavigation().startMovingTo(player, 1.0);
        }
    }

    private static void destroyPlayerHome(SunmoEntity sunmo, PlayerEntity player, BlockPos homePos) {
        if (homePos == null) homePos = HomeTracker.trackHome(player, homePos);

        BlockPos targetBlock = SunmoUtil.randomOffset(homePos, 2);
        sunmo.getWorld().breakBlock(targetBlock, true, sunmo);

        if (sunmo.squaredDistanceTo(player) < 9) {
            sunmo.setState(SunmoState.EXECUTE);
        }
    }

    private static void executePlayer(SunmoEntity sunmo, PlayerEntity player, double distance) {
        if (distance < 4) {
            sunmo.tryAttack(player);
        } else {
            sunmo.getNavigation().startMovingTo(player, 1.2);
        }
    }

    private static void maybeScarePlayer(PlayerEntity player, double distance) {
        if (distance < 20 && SunmoUtil.randomInt(0, 100) < 5) {
            player.sendMessage(
                    net.minecraft.text.Text.literal("You feel a chilling presence nearby..."), true);
        }
    }
}