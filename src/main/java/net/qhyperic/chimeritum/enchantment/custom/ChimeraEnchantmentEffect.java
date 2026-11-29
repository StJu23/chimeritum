package net.qhyperic.chimeritum.enchantment.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

public record ChimeraEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ChimeraEnchantmentEffect> CODEC = MapCodec.unit(ChimeraEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        if (level == 1) {
            System.out.println("nthn");
        }
        if (level == 2) {
            Entity attacker = context.owner();
            Vec3d direction = attacker.getPos().subtract(user.getPos());
            user.setVelocity(direction.multiply(0.1));
            user.velocityModified = true;
        }
        if (level == 3) {
            Entity attacker = context.owner();
            Vec3d direction = attacker.getPos().subtract(user.getPos());
            user.setVelocity(direction.multiply(0.05));
            user.velocityModified = true;

        }
        if (level == 4) {
            Entity attacker = context.owner();
            Vec3d direction = attacker.getPos().subtract(user.getPos());
            user.setVelocity(direction.multiply(0.1));
            user.velocityModified = true;

        }
        if (level == 5) {
            Entity attacker = context.owner();
            Vec3d direction = attacker.getPos().subtract(user.getPos());
            user.setVelocity(direction.multiply(0.2));
            user.velocityModified = true;

        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
