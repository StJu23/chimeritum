package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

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
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * FatalTempo: ULTIMATE. Hitting fast builds tempo (up to 10 stacks, resets after 3s without hitting): +3% damage per level per stack.
 */
public record FatalTempoEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<FatalTempoEnchantmentEffect> CODEC = MapCodec.unit(FatalTempoEnchantmentEffect::new);
    private static final Map<UUID, long[]> TEMPO = new HashMap<>();

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        UUID id = attacker.getUuid();
        long now = world.getTime();
        long[] data = TEMPO.computeIfAbsent(id, k -> new long[]{0, 0}); // {stacks, last hit}
        if (now - data[1] > 60) data[0] = 0; // 60 ticks = 3 seconds
        data[0] = Math.min(data[0] + 1, 10);
        data[1] = now;
        SBHelper.bonusDamage(world, target, SBHelper.weaponDamage(attacker) * 0.03f * level * data[0]);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
