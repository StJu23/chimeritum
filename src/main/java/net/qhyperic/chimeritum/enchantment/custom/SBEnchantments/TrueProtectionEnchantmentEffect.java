package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

/**
 * TrueProtection: +2 protection points against everything (like extra Protection levels).
 */
public record TrueProtectionEnchantmentEffect() implements EnchantmentValueEffect {
    public static final MapCodec<TrueProtectionEnchantmentEffect> CODEC = MapCodec.unit(TrueProtectionEnchantmentEffect::new);

    // Minecraft gives us a number (inputValue) and we return a changed one
    @Override
    public float apply(int level, Random random, float inputValue) {

        return inputValue + 2 * level;
    }

    @Override
    public MapCodec<? extends EnchantmentValueEffect> getCodec() {
        return CODEC;
    }
}
