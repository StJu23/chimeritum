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
 * CounterStrike: Getting hit gives you Resistance for a short time (longer with level).
 */
public record CounterStrikeEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<CounterStrikeEnchantmentEffect> CODEC = MapCodec.unit(CounterStrikeEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity wearer = SBHelper.attacker(context); // you (wearing the enchanted armor)
        Entity enemy = user;                              // whoever hit you
        if (wearer == null) return;

        wearer.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 20 * (1 + level), 0, false, false, true));
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
