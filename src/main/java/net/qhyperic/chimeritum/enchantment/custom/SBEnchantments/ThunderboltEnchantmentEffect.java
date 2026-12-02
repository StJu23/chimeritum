package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * Thunderbolt: Every 3rd hit, lightning hits all monsters within 2 blocks of the target.
 */
public record ThunderboltEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ThunderboltEnchantmentEffect> CODEC = MapCodec.unit(ThunderboltEnchantmentEffect::new);
    private static final Map<UUID, Integer> HITS = new HashMap<>(); // counted per attacker

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int hits = HITS.merge(attacker.getUuid(), 1, Integer::sum);
        if (hits % 3 != 0) return;
        SBHelper.cosmeticLightning(world, target);
        float damage = SBHelper.weaponDamage(attacker) * 0.10f * level;
        SBHelper.bonusDamage(world, target, damage);
        for (LivingEntity e : SBHelper.nearbyMonsters(world, target, 2, attacker, target)) {
            SBHelper.bonusDamage(world, e, damage);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
