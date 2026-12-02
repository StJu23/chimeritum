package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.util.math.random.Random;

/**
 * InfiniteQuiver: 6% chance per level to not use up an arrow.
 */
public record InfiniteQuiverEnchantmentEffect() implements EnchantmentValueEffect {
    public static final MapCodec<InfiniteQuiverEnchantmentEffect> CODEC = MapCodec.unit(InfiniteQuiverEnchantmentEffect::new);

    // Minecraft gives us a number (inputValue) and we return a changed one
    @Override
    public float apply(int level, Random random, float inputValue) {

        return random.nextFloat() < 0.06f * level ? 0 : inputValue; // 0 arrows used = free shot
    }

    @Override
    public MapCodec<? extends EnchantmentValueEffect> getCodec() {
        return CODEC;
    }
}
