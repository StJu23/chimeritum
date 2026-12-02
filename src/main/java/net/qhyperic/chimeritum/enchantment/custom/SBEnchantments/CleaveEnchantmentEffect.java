package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Cleave: Hits also damage nearby monsters for 10% of your weapon damage per level.
 */
public record CleaveEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<CleaveEnchantmentEffect> CODEC = MapCodec.unit(CleaveEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        float splash = SBHelper.weaponDamage(attacker) * 0.10f * level;
        double radius = 3 + level * 0.3;
        for (LivingEntity e : SBHelper.nearbyMonsters(world, target, radius, attacker, target)) {
            SBHelper.bonusDamage(world, e, splash);
        }
        world.spawnParticles(ParticleTypes.SWEEP_ATTACK, target.getX(), target.getBodyY(0.5), target.getZ(),
                3, radius / 2, 0.2, radius / 2, 0);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
