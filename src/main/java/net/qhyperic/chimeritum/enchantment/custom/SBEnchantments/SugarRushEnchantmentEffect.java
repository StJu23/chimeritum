package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.Identifier;

/**
 * SugarRush: +2% movement speed per level.
 */
public final class SugarRushEnchantmentEffect {
    private SugarRushEnchantmentEffect() {}

    /**
     * Stat enchants don't need custom code: Minecraft's own attribute effect does the work.
     * This just builds it. Level 1 = 0.02f, every level after adds 0.02f.
     */
    public static AttributeEnchantmentEffect create(Identifier id) {
        return new AttributeEnchantmentEffect(id, EntityAttributes.GENERIC_MOVEMENT_SPEED,
                EnchantmentLevelBasedValue.linear(0.02f, 0.02f), EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    }
}
