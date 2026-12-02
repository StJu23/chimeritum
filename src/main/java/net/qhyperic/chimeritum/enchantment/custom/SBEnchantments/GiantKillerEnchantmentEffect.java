package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * GiantKiller: Bonus damage against targets with more max health than you (capped at +25% per level).
 */
public record GiantKillerEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<GiantKillerEnchantmentEffect> CODEC = MapCodec.unit(GiantKillerEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        float ratio = target.getMaxHealth() / attacker.getMaxHealth();
        if (ratio <= 1f) return;
        float bonus = Math.min((ratio - 1f) * 0.1f * level, 0.25f * level);
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * bonus);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
