package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Transylvanian: Heals you a little every time you hit something (0.1 HP per level, per piece).
 */
public record TransylvanianEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<TransylvanianEnchantmentEffect> CODEC = MapCodec.unit(TransylvanianEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs when YOU hit something while wearing this armor
        LivingEntity attacker = SBHelper.attacker(context); // you
        if (attacker == null) return;

        attacker.heal(0.1f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
