package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * Refrigerate: ULTIMATE. Whoever hits you gets frozen and slowed (longer with level).
 */
public record RefrigerateEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<RefrigerateEnchantmentEffect> CODEC = MapCodec.unit(RefrigerateEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity wearer = SBHelper.attacker(context); // you (wearing the enchanted armor)
        Entity enemy = user;                              // whoever hit you
        if (wearer == null) return;

        if (!(enemy instanceof LivingEntity attacker)) return;
        attacker.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 20 + 10 * level, level - 1));
        attacker.setFrozenTicks(140 + 10 * level);
        world.spawnParticles(ParticleTypes.SNOWFLAKE, attacker.getX(), attacker.getBodyY(0.5), attacker.getZ(), 15, 0.3, 0.5, 0.3, 0.02);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
