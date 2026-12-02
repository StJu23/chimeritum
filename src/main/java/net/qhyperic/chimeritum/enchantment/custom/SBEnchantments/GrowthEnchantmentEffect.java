package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.Identifier;

/**
 * Growth: +0.5 max health per level, per armor piece.
 */
public final class GrowthEnchantmentEffect {
    private GrowthEnchantmentEffect() {}

    /**
     * Stat enchants don't need custom code: Minecraft's own attribute effect does the work.
     * This just builds it. Level 1 = 0.5f, every level after adds 0.5f.
     */
    public static AttributeEnchantmentEffect create(Identifier id) {
        return new AttributeEnchantmentEffect(id, EntityAttributes.GENERIC_MAX_HEALTH,
                EnchantmentLevelBasedValue.linear(0.5f, 0.5f), EntityAttributeModifier.Operation.ADD_VALUE);
    }
}
