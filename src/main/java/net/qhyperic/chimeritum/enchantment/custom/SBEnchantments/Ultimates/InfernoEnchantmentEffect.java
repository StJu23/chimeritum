package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * Inferno: ULTIMATE. Every 10th hit sets the target on fire and deals a big burst of damage.
 */
public record InfernoEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<InfernoEnchantmentEffect> CODEC = MapCodec.unit(InfernoEnchantmentEffect::new);
    private static final Map<UUID, Integer> HITS = new HashMap<>(); // counted per attacker

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int hits = HITS.merge(attacker.getUuid(), 1, Integer::sum);
        if (hits % 10 != 0) return;
        target.setOnFireFor(6f);
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * (1.25f + 0.25f * level));
        world.spawnParticles(ParticleTypes.FLAME, target.getX(), target.getBodyY(0.5), target.getZ(), 60, 0.4, 0.6, 0.4, 0.05);
        world.playSound(null, target.getBlockPos(), SoundEvents.ENTITY_BLAZE_SHOOT, SoundCategory.PLAYERS, 1f, 0.6f);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
