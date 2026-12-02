package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * LastStand: ULTIMATE. Below 40% health you get Resistance (Resistance II from level 4).
 */
public record LastStandEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<LastStandEnchantmentEffect> CODEC = MapCodec.unit(LastStandEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs every tick (20 times a second) while the item is equipped
        if (!(user instanceof LivingEntity wearer)) return;

        if (wearer.getHealth() > wearer.getMaxHealth() * 0.4f) return;
        StatusEffectInstance current = wearer.getStatusEffect(StatusEffects.RESISTANCE);
        if (current == null || current.getDuration() < 5) {
            int amp = level >= 4 ? 1 : 0;
            wearer.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 25, amp, false, false, true));
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
