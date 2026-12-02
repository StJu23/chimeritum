package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Venomous: Poisons and slows the target. Longer and stronger with level.
 */
public record VenomousEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<VenomousEnchantmentEffect> CODEC = MapCodec.unit(VenomousEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int duration = 40 + level * 20; // ticks: 3s at level 1, 7s at level 5
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, duration, 0), attacker);
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, duration, (level - 1) / 2), attacker);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
