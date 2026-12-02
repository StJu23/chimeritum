package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.mob.GuardianEntity;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * SpikedHook: Hitting water mobs with the rod deals +1 damage per level.
 */
public record SpikedHookEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<SpikedHookEnchantmentEffect> CODEC = MapCodec.unit(SpikedHookEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (target instanceof WaterCreatureEntity || target instanceof GuardianEntity || target instanceof DrownedEntity) {
            SBHelper.bonusDamage(world, target, 1f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
