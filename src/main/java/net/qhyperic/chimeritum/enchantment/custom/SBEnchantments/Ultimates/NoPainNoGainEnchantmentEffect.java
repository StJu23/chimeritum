package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * NoPainNoGain: ULTIMATE. 20% chance to gain experience whenever you get hit (more per level).
 */
public record NoPainNoGainEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<NoPainNoGainEnchantmentEffect> CODEC = MapCodec.unit(NoPainNoGainEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity wearer = SBHelper.attacker(context); // you (wearing the enchanted armor)
        Entity enemy = user;                              // whoever hit you
        if (wearer == null) return;

        if (world.getRandom().nextFloat() < 0.2f) {
            ExperienceOrbEntity.spawn(world, wearer.getPos(), 2 * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
