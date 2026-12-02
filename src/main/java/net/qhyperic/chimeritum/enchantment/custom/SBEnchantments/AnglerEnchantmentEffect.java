package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

/**
 * Angler: +0.5 fishing luck per level (better catches, like Luck of the Sea).
 */
public record AnglerEnchantmentEffect() implements EnchantmentValueEffect {
    public static final MapCodec<AnglerEnchantmentEffect> CODEC = MapCodec.unit(AnglerEnchantmentEffect::new);

    // Minecraft gives us a number (inputValue) and we return a changed one
    @Override
    public float apply(int level, Random random, float inputValue) {

        return inputValue + 0.5f * level;
    }

    @Override
    public MapCodec<? extends EnchantmentValueEffect> getCodec() {
        return CODEC;
    }
}
