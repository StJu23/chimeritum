package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * ManaSteal: No mana in Minecraft, so it steals hunger instead: 20% chance per level to restore food on hit.
 */
public record ManaStealEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ManaStealEnchantmentEffect> CODEC = MapCodec.unit(ManaStealEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (attacker instanceof PlayerEntity player && world.getRandom().nextFloat() < 0.2f * level) {
            player.getHungerManager().add(1, 0.5f);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
