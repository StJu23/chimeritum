package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * Swarm: ULTIMATE. +2% weapon damage per level for every monster within 10 blocks (max 16).
 */
public record SwarmEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<SwarmEnchantmentEffect> CODEC = MapCodec.unit(SwarmEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int nearby = Math.min(SBHelper.nearbyMonsters(world, attacker, 10, attacker).size(), 16);
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * nearby * 0.02f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
