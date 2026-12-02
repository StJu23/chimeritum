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
 * Vampirism: Killing a mob heals 10% of your missing health per level.
 */
public record VampirismEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<VampirismEnchantmentEffect> CODEC = MapCodec.unit(VampirismEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (!SBHelper.wasKilled(target)) return;
        float missing = attacker.getMaxHealth() - attacker.getHealth();
        attacker.heal(missing * 0.10f * level);
        world.spawnParticles(ParticleTypes.HEART, attacker.getX(), attacker.getBodyY(1.0), attacker.getZ(), 3, 0.3, 0.2, 0.3, 0);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
