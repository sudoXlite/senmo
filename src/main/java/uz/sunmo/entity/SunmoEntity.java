package uz.sunmo.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import uz.sunmo.ai.SunmoBrain;
import uz.sunmo.ai.SunmoState;

/**
 * SUNMO Entity
 * Aqlli, kuzatuvchi, hostile mob
 */
public class SunmoEntity extends HostileEntity {

    // === AI STATE ===
    private SunmoState state = SunmoState.STALK;

    protected SunmoEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 0;
    }

    /**
     * ATTRIBUTES (HP, DAMAGE, SPEED)
     */
    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0D);
    }

    /**
     * BASIC GOALS (faqat minimal)
     */
    @Override
    protected void initGoals() {
        this.goalSelector.add(8, new WanderAroundFarGoal(this, 0.6));
        this.goalSelector.add(9, new LookAtEntityGoal(this, PlayerEntity.class, 16f));

        this.targetSelector.add(1,
                new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    /**
     * MAIN TICK LOOP
     */
    @Override
    public void tick() {
        super.tick();

        if (this.getWorld().isClient) return;

        // BOSHLANG‘ICHDA KO‘RINMAS
        if (this.age < 24000) {
            this.setInvisible(true);
            this.setSilent(true);
        } else {
            this.setInvisible(false);
            this.setSilent(false);
        }

        PlayerEntity player = this.getWorld()
                .getClosestPlayer(this, 50);

        if (player != null) {
            SunmoBrain.think(this, player);
        }
    }

    /**
     * STATE MANAGEMENT
     */
    public SunmoState getState() {
        return state;
    }

    public void setState(SunmoState newState) {
        this.state = newState;
    }
}