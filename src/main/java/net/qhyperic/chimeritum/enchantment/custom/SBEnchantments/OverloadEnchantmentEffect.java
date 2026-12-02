package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Overload: Fully drawn (critical) arrows deal +10% damage per level.
 */
public record OverloadEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<OverloadEnchantmentEffect> CODEC = MapCodec.unit(OverloadEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs once when an arrow is shot with the enchanted bow
        LivingEntity shooter = SBHelper.attacker(context);
        if (shooter == null || !(user instanceof PersistentProjectileEntity arrow)) return;

        if (!arrow.isCritical()) return;
        arrow.setDamage(arrow.getDamage() * (1 + 0.10 * level));
        world.spawnParticles(ParticleTypes.ELECTRIC_SPARK, arrow.getX(), arrow.getY(), arrow.getZ(), 10, 0.1, 0.1, 0.1, 0.1);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
