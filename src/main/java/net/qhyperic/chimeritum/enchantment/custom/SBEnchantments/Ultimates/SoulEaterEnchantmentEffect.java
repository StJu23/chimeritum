package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * SoulEater: ULTIMATE. Killing a mob absorbs its soul: your next hit deals bonus damage based on that mob's strength.
 */
public record SoulEaterEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<SoulEaterEnchantmentEffect> CODEC = MapCodec.unit(SoulEaterEnchantmentEffect::new);
    private static final Map<UUID, Float> SOULS = new HashMap<>(); // stored bonus per attacker

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        UUID id = attacker.getUuid();
        if (SBHelper.wasKilled(target)) {
            // Absorb the soul: mobs that hit hard give more
            float mobDamage = target.getAttributes().hasAttribute(EntityAttributes.GENERIC_ATTACK_DAMAGE)
                    ? (float) target.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE) : 2f;
            SOULS.put(id, mobDamage * 2f * level);
            world.spawnParticles(ParticleTypes.SOUL, target.getX(), target.getBodyY(0.5), target.getZ(), 20, 0.3, 0.5, 0.3, 0.05);
            return;
        }
        Float soul = SOULS.remove(id);
        if (soul != null) {
            SBHelper.bonusDamage(world, target, soul);
            world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, target.getX(), target.getBodyY(0.5), target.getZ(), 30, 0.3, 0.5, 0.3, 0.05);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
