package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Reflection: When a projectile hits you, the shooter takes 0.5 damage per level back.
 */
public record ReflectionEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ReflectionEnchantmentEffect> CODEC = MapCodec.unit(ReflectionEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity wearer = SBHelper.attacker(context); // you (wearing the enchanted armor)
        Entity enemy = user;                              // whoever hit you
        if (wearer == null) return;

        if (enemy instanceof LivingEntity shooter && shooter.distanceTo(wearer) > 4) { // far away = was a projectile
            SBHelper.bonusDamage(world, shooter, 0.5f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
