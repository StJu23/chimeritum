package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.mob.ShulkerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * EnderSlayer: +15% weapon damage per level against endermen, endermites, shulkers and the dragon.
 */
public record EnderSlayerEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<EnderSlayerEnchantmentEffect> CODEC = MapCodec.unit(EnderSlayerEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (target instanceof EndermanEntity || target instanceof EndermiteEntity
                || target instanceof ShulkerEntity || target instanceof EnderDragonEntity) {
            SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.15f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
