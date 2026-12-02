package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.AbstractPiglinEntity;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.GhastEntity;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.entity.mob.MagmaCubeEntity;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.entity.mob.ZoglinEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Tabasco: +5% weapon damage per level against Nether mobs (blazes, ghasts, piglins, hoglins, wither skeletons...).
 */
public record TabascoEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<TabascoEnchantmentEffect> CODEC = MapCodec.unit(TabascoEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        boolean nether = target instanceof BlazeEntity || target instanceof GhastEntity || target instanceof MagmaCubeEntity
                || target instanceof WitherSkeletonEntity || target instanceof AbstractPiglinEntity
                || target instanceof HoglinEntity || target instanceof ZoglinEntity;
        if (nether) {
            SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.05f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
