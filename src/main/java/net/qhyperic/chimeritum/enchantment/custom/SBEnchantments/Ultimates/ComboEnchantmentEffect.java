package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * Combo: ULTIMATE. Kills within 5 seconds of each other build a combo that gives Strength (up to the enchant level).
 */
public record ComboEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<ComboEnchantmentEffect> CODEC = MapCodec.unit(ComboEnchantmentEffect::new);
    private static final Map<UUID, Long> LAST_KILL = new HashMap<>();
    private static final Map<UUID, Integer> COMBO = new HashMap<>();

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (!SBHelper.wasKilled(target)) return;
        UUID id = attacker.getUuid();
        long now = world.getTime();
        boolean inTime = now - LAST_KILL.getOrDefault(id, -1000L) <= 100; // 100 ticks = 5 seconds
        int combo = inTime ? COMBO.getOrDefault(id, 0) + 1 : 1;
        LAST_KILL.put(id, now);
        COMBO.put(id, combo);

        int strength = Math.min(combo, level) - 1; // amplifier 0 = Strength I
        attacker.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 100, strength));
        if (attacker instanceof PlayerEntity player) {
            player.sendMessage(Text.literal("§6+" + combo + " Kill Combo"), true);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
