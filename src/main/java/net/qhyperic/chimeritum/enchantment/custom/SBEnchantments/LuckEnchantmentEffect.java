package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Luck: Killing a mob has a 5% chance per level to drop its loot twice.
 */
public record LuckEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<LuckEnchantmentEffect> CODEC = MapCodec.unit(LuckEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (SBHelper.wasKilled(target) && world.getRandom().nextFloat() < 0.05f * level) {
            SBHelper.dropLootAgain(world, target, attacker);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
