package net.qhyperic.chimeritum.enchantment;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.qhyperic.chimeritum.Chimeritum;
import net.minecraft.registry.Registry;
import net.qhyperic.chimeritum.enchantment.custom.BoltedEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.ChimeraEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.LimboEnchantmentEffect;

public class ModEnchantmentsEffects {
    public static final MapCodec<? extends EnchantmentEntityEffect> BOLTED =
            registerEntityEffect("bolted", BoltedEnchantmentEffect.CODEC);
    public static final MapCodec<? extends EnchantmentEntityEffect> CHIMERA =
            registerEntityEffect("chimera", ChimeraEnchantmentEffect.CODEC);
    public static final MapCodec<? extends EnchantmentEntityEffect> LIMBO =
            registerEntityEffect("limbo", LimboEnchantmentEffect.CODEC);
    private static MapCodec<? extends EnchantmentEntityEffect> registerEntityEffect(String name,
                                                                                    MapCodec<? extends EnchantmentEntityEffect> codec ){
        return Registry.register(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE, Identifier.of(Chimeritum.MOD_ID, name), codec);
    }

    public static void registerEnchantmentEffects() {
        Chimeritum.LOGGER.info("Registering Mod Enchantment Effects" + Chimeritum.MOD_ID);
        ModSBEnchantmentEffects.registerSBEnchantmentEffects();


    }
}
