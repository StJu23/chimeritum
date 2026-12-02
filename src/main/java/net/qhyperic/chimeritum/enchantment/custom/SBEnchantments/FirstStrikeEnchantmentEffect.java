package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

/**
 * FirstStrike: Your first hit on a mob deals +25% weapon damage per level.
 */
public record FirstStrikeEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<FirstStrikeEnchantmentEffect> CODEC = MapCodec.unit(FirstStrikeEnchantmentEffect::new);
    // Every mob that was already hit once. Weak = forgotten automatically when the mob is gone.
    private static final Set<Entity> ALREADY_HIT = Collections.newSetFromMap(new WeakHashMap<>());

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (ALREADY_HIT.add(target)) { // add() returns true only the first time
            SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.25f * level);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
