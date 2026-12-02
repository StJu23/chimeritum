package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Toxophilite: Fully drawn arrows fly 5% faster per level (faster = more damage).
 */
public record ToxophiliteEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ToxophiliteEnchantmentEffect> CODEC = MapCodec.unit(ToxophiliteEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs once when an arrow is shot with the enchanted bow
        LivingEntity shooter = SBHelper.attacker(context);
        if (shooter == null || !(user instanceof PersistentProjectileEntity arrow)) return;

        if (!arrow.isCritical()) return;
        arrow.setVelocity(arrow.getVelocity().multiply(1 + 0.05 * level));
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
