package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

/**
 * Piscary: Fish bite faster (like Lure, 1 second per level).
 */
public record PiscaryEnchantmentEffect() implements EnchantmentValueEffect {
    public static final MapCodec<PiscaryEnchantmentEffect> CODEC = MapCodec.unit(PiscaryEnchantmentEffect::new);

    // Minecraft gives us a number (inputValue) and we return a changed one
    @Override
    public float apply(int level, Random random, float inputValue) {

        return inputValue + level;
    }

    @Override
    public MapCodec<? extends EnchantmentValueEffect> getCodec() {
        return CODEC;
    }
}
