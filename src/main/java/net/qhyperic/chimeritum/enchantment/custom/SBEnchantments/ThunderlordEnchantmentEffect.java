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
 * Thunderlord: Every 3rd hit calls (harmless) lightning on the target and deals bonus damage.
 */
public record ThunderlordEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ThunderlordEnchantmentEffect> CODEC = MapCodec.unit(ThunderlordEnchantmentEffect::new);
    private static final Map<UUID, Integer> HITS = new HashMap<>(); // counted per attacker

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        int hits = HITS.merge(attacker.getUuid(), 1, Integer::sum);
        if (hits % 3 != 0) return;
        SBHelper.cosmeticLightning(world, target);
        SBHelper.bonusDamage(world, target, 2f * level + SBHelper.weaponDamage(attacker) * 0.10f * level);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
