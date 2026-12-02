package net.qhyperic.chimeritum.enchantment;

import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.value.MultiplyEnchantmentEffect;
import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import net.qhyperic.chimeritum.Chimeritum;
import net.qhyperic.chimeritum.enchantment.custom.BoltedEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.ChimeraEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.LimboEnchantmentEffect;

public class ModEnchantments {
    public  static final RegistryKey<Enchantment> BOLTED =
            RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(Chimeritum.MOD_ID , "bolted"));

    public static final RegistryKey<Enchantment> CHIMERA =
            RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(Chimeritum.MOD_ID , "chimera"));

    public static final RegistryKey<Enchantment> LIMBO =
            RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(Chimeritum.MOD_ID , "limbo"));

    public static void bootstrap(Registerable<Enchantment> registerable) {
        var enchantments = registerable.getRegistryLookup(RegistryKeys.ENCHANTMENT);
        var items = registerable.getRegistryLookup(RegistryKeys.ITEM);

        register(registerable, BOLTED,  Enchantment.builder(Enchantment.definition(
                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                items.getOrThrow(ItemTags.SWORD_ENCHANTABLE),
                5,
                3,
                Enchantment.leveledCost(5,12),
                Enchantment.leveledCost(30,12),
                2,
                AttributeModifierSlot.MAINHAND))
                .exclusiveSet(enchantments.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
                .addEffect(EnchantmentEffectComponentTypes.POST_ATTACK,
                        EnchantmentEffectTarget.ATTACKER,
                        EnchantmentEffectTarget.VICTIM,
                        new BoltedEnchantmentEffect()));

        register(registerable, CHIMERA, Enchantment.builder(Enchantment.definition(
                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                items.getOrThrow(ItemTags.SWORD_ENCHANTABLE),
                5,
                5,
                Enchantment.leveledCost(15,20),
                Enchantment.leveledCost(15,20),
                        3,
                        AttributeModifierSlot.MAINHAND))
                .exclusiveSet(enchantments.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
                .addEffect(EnchantmentEffectComponentTypes.DAMAGE,
                        new MultiplyEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.2f, 0.2f)))
                .addEffect(EnchantmentEffectComponentTypes.POST_ATTACK,
                        EnchantmentEffectTarget.ATTACKER,
                        EnchantmentEffectTarget.VICTIM,
                        new ChimeraEnchantmentEffect()));

        register(registerable, LIMBO, Enchantment.builder(Enchantment.definition(
                        items.getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE),
                        items.getOrThrow(ItemTags.CHEST_ARMOR),
                        5,
                        5,
                        Enchantment.leveledCost(15,20),
                        Enchantment.leveledCost(15,20),
                        3,
                        AttributeModifierSlot.CHEST))
                    .addEffect(EnchantmentEffectComponentTypes.POST_ATTACK,
                        EnchantmentEffectTarget.VICTIM,
                        EnchantmentEffectTarget.ATTACKER,
                            new LimboEnchantmentEffect()));

        // All the Skyblock-style weapon enchants live in their own file
        ModSBEnchantments.bootstrap(registerable);

    }

    private static void register(Registerable<Enchantment> registry, RegistryKey<Enchantment> key, Enchantment.Builder builder) {
        registry.register(key, builder.build(key.getValue()));
    }
}
