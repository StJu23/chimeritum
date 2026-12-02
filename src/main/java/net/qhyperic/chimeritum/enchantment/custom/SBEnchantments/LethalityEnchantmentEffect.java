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
 * Lethality: Each hit shreds the target's armor for 4 seconds (stacks 4 times): +3% damage per level per stack.
 */
public record LethalityEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<LethalityEnchantmentEffect> CODEC = MapCodec.unit(LethalityEnchantmentEffect::new);
    private static final Map<Entity, long[]> SHRED = new WeakHashMap<>();

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        long now = world.getTime();
        long[] data = SHRED.computeIfAbsent(target, t -> new long[]{0, 0}); // {stacks, expires at}
        if (now > data[1]) data[0] = 0;          // shred ran out
        data[0] = Math.min(data[0] + 1, 4);
        data[1] = now + 80;                      // 80 ticks = 4 seconds
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.03f * level * data[0]);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
