package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.Identifier;

/**
 * BigBrain: No intelligence stat in Minecraft: +1 Luck per level instead (better fishing and chest loot).
 */
public final class BigBrainEnchantmentEffect {
    private BigBrainEnchantmentEffect() {}

    /**
     * Stat enchants don't need custom code: Minecraft's own attribute effect does the work.
     * This just builds it. Level 1 = 1f, every level after adds 1f.
     */
    public static AttributeEnchantmentEffect create(Identifier id) {
        return new AttributeEnchantmentEffect(id, EntityAttributes.GENERIC_LUCK,
                EnchantmentLevelBasedValue.linear(1f, 1f), EntityAttributeModifier.Operation.ADD_VALUE);
    }
}
