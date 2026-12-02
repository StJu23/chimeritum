package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Cubism: +10% weapon damage per level against creepers, slimes and magma cubes.
 */
public record CubismEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<CubismEnchantmentEffect> CODEC = MapCodec.unit(CubismEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        // MagmaCubeEntity extends SlimeEntity, so it counts too
        if (target instanceof CreeperEntity || target instanceof SlimeEntity) {
            SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.10f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
