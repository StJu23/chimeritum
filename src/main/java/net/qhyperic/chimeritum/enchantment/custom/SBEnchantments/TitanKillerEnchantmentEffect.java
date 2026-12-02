package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * TitanKiller: +1% weapon damage per level for each armor point the target has (max 20 points).
 */
public record TitanKillerEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<TitanKillerEnchantmentEffect> CODEC = MapCodec.unit(TitanKillerEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int armor = Math.min(target.getArmor(), 20);
        if (armor <= 0) return;
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * armor * 0.01f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
