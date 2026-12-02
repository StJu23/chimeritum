package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Prosecute: The higher the target's health, the more damage: +0.1% per level for each % of health left.
 */
public record ProsecuteEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ProsecuteEnchantmentEffect> CODEC = MapCodec.unit(ProsecuteEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (SBHelper.wasKilled(target)) return;
        float remaining = target.getHealth() / target.getMaxHealth(); // 1.0 = full health
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * remaining * 0.1f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
