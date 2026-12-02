package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Aiming: Arrows lock on to the closest monster in front of you (range grows with level).
 */
public record AimingEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<AimingEnchantmentEffect> CODEC = MapCodec.unit(AimingEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs once when an arrow is shot with the enchanted bow
        LivingEntity shooter = SBHelper.attacker(context);
        if (shooter == null || !(user instanceof PersistentProjectileEntity arrow)) return;

        double range = 8 + level * 4;
        Vec3d look = shooter.getRotationVec(1f);
        LivingEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (LivingEntity e : SBHelper.nearbyMonsters(world, shooter, range, shooter)) {
            Vec3d toMob = e.getEyePos().subtract(shooter.getEyePos());
            if (toMob.normalize().dotProduct(look) < 0.9) continue; // only mobs roughly in front of you
            if (toMob.length() < bestDist) { bestDist = toMob.length(); best = e; }
        }
        if (best == null) return;
        double speed = arrow.getVelocity().length();
        Vec3d dir = best.getBoundingBox().getCenter().subtract(arrow.getPos()).normalize();
        arrow.setVelocity(dir.multiply(speed));
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
