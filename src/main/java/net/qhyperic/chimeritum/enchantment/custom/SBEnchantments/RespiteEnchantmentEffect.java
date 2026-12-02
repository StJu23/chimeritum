package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Respite: Regenerates health while you're out of combat (not hurt in the last 2 seconds).
 */
public record RespiteEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<RespiteEnchantmentEffect> CODEC = MapCodec.unit(RespiteEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs every tick (20 times a second) while the item is equipped
        if (!(user instanceof LivingEntity wearer)) return;

        if (wearer.getRecentDamageSource() == null && wearer.age % 40 == 0) {
            wearer.heal(0.25f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
