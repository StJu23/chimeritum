package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Execute: The lower the target's health, the more damage: +0.2% per level for each % of missing health.
 */
public record ExecuteEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ExecuteEnchantmentEffect> CODEC = MapCodec.unit(ExecuteEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (SBHelper.wasKilled(target)) return;
        float missing = 1f - target.getHealth() / target.getMaxHealth(); // 0.0 = full, 1.0 = almost dead
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * missing * 0.2f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
