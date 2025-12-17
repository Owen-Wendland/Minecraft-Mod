package org.yorpgorp.bizzarecraft.damage;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

public class DamageFlavors {
    public static void damageEntityWithPlayer(LivingEntity target, ServerPlayer attacker, float amount) {
        // Create a damage source whose "entity attacker" is the player
        DamageSource source = target.damageSources().playerAttack(attacker);

        // Apply damage
        target.setHealth(target.getHealth() - amount);

        if (target.getHealth() <= 0) {
            target.die(source);
        }
    }
}
