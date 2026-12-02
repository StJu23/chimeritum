package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * Legion: ULTIMATE. Every other player within 30 blocks makes you stronger (Strength, up to the enchant level).
 */
public record LegionEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<LegionEnchantmentEffect> CODEC = MapCodec.unit(LegionEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs every tick (20 times a second) while the item is equipped
        if (!(user instanceof LivingEntity wearer)) return;

        if (wearer.age % 20 != 0) return; // once per second is enough
        int others = world.getEntitiesByClass(PlayerEntity.class, wearer.getBoundingBox().expand(30), p -> p != wearer).size();
        if (others == 0) return;
        int amp = Math.min(others, level) - 1;
        wearer.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 40, amp, false, false, true));
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
