package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Experience: Killing a mob has a 12.5% chance per level to drop extra experience.
 */
public record ExperienceEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ExperienceEnchantmentEffect> CODEC = MapCodec.unit(ExperienceEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (!SBHelper.wasKilled(target)) return;
        if (world.getRandom().nextFloat() < 0.125f * level) {
            ExperienceOrbEntity.spawn(world, target.getPos(), 3 + level * 2);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
