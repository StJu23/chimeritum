package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Magnet: While your bobber is out, experience orbs nearby fly to you (range grows with level).
 */
public record MagnetEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<MagnetEnchantmentEffect> CODEC = MapCodec.unit(MagnetEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs every tick (20 times a second) while the item is equipped
        if (!(user instanceof LivingEntity wearer)) return;

        if (!(wearer instanceof PlayerEntity player) || player.fishHook == null) return;
        double range = 6 + level;
        for (ExperienceOrbEntity orb : world.getEntitiesByClass(ExperienceOrbEntity.class, player.getBoundingBox().expand(range), o -> true)) {
            Vec3d pull = player.getPos().subtract(orb.getPos()).normalize().multiply(0.3);
            orb.setVelocity(orb.getVelocity().add(pull));
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
