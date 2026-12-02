package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Syphon: Critical hits heal you for 0.5 HP per level.
 */
public record SyphonEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<SyphonEnchantmentEffect> CODEC = MapCodec.unit(SyphonEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (SBHelper.isCrit(attacker)) attacker.heal(0.5f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
