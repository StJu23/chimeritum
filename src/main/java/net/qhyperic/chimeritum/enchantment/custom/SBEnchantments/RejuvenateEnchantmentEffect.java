package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Rejuvenate: Slowly regenerates health. Faster with level and with more enchanted pieces.
 */
public record RejuvenateEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<RejuvenateEnchantmentEffect> CODEC = MapCodec.unit(RejuvenateEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs every tick (20 times a second) while the item is equipped
        if (!(user instanceof LivingEntity wearer)) return;

        int interval = 100 - level * 10; // ticks between heals
        if (wearer.age % interval == 0) wearer.heal(0.5f);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
