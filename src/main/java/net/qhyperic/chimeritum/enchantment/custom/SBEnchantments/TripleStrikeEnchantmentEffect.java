package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * TripleStrike: Your first three hits on a mob deal +10% weapon damage per level.
 */
public record TripleStrikeEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<TripleStrikeEnchantmentEffect> CODEC = MapCodec.unit(TripleStrikeEnchantmentEffect::new);
    private static final Map<Entity, Integer> HITS = new WeakHashMap<>();

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int hits = HITS.merge(target, 1, Integer::sum);
        if (hits <= 3) {
            SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.10f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
