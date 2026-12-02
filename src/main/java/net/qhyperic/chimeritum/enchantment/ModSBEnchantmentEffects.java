package net.qhyperic.chimeritum.enchantment;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.qhyperic.chimeritum.Chimeritum;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.CleaveEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.CriticalEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.CubismEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.DragonHunterEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.EnderSlayerEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SmolderingEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.TabascoEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ExecuteEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ProsecuteEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.GiantKillerEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.TitanKillerEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.FirstStrikeEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.TripleStrikeEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.LethalityEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.LifeStealEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SyphonEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ManaStealEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.VampirismEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ExperienceEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ChampionEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ScavengerEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.LuckEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.DivineGiftEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.VenomousEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ViciousEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ThunderlordEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ThunderboltEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.ComboEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.InfernoEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.OneForAllEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.SoulEaterEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.SwarmEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.FatalTempoEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.UltimateJerryEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.UltimateWiseEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.AimingEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ChanceEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.InfiniteQuiverEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.OverloadEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SnipeEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ToxophiliteEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.DuplexEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.RendEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.RejuvenateEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.RespiteEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.CounterStrikeEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ReflectionEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.TrueProtectionEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.TransylvanianEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.LastStandEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.LegionEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.NoPainNoGainEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates.RefrigerateEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.PiscaryEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.AnglerEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.MagnetEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SpikedHookEnchantmentEffect;

/** Registers the effect types of all Skyblock-style enchants. (Tool enchants run through mixin/BlockDropsMixin.) */
public class ModSBEnchantmentEffects {
    public static void registerSBEnchantmentEffects() {
        // Effects that DO something (hit, tick, shoot)
        entity("cleave", CleaveEnchantmentEffect.CODEC);
        entity("critical", CriticalEnchantmentEffect.CODEC);
        entity("cubism", CubismEnchantmentEffect.CODEC);
        entity("dragon_hunter", DragonHunterEnchantmentEffect.CODEC);
        entity("ender_slayer", EnderSlayerEnchantmentEffect.CODEC);
        entity("smoldering", SmolderingEnchantmentEffect.CODEC);
        entity("tabasco", TabascoEnchantmentEffect.CODEC);
        entity("execute", ExecuteEnchantmentEffect.CODEC);
        entity("prosecute", ProsecuteEnchantmentEffect.CODEC);
        entity("giant_killer", GiantKillerEnchantmentEffect.CODEC);
        entity("titan_killer", TitanKillerEnchantmentEffect.CODEC);
        entity("first_strike", FirstStrikeEnchantmentEffect.CODEC);
        entity("triple_strike", TripleStrikeEnchantmentEffect.CODEC);
        entity("lethality", LethalityEnchantmentEffect.CODEC);
        entity("life_steal", LifeStealEnchantmentEffect.CODEC);
        entity("syphon", SyphonEnchantmentEffect.CODEC);
        entity("mana_steal", ManaStealEnchantmentEffect.CODEC);
        entity("vampirism", VampirismEnchantmentEffect.CODEC);
        entity("experience", ExperienceEnchantmentEffect.CODEC);
        entity("champion", ChampionEnchantmentEffect.CODEC);
        entity("scavenger", ScavengerEnchantmentEffect.CODEC);
        entity("luck", LuckEnchantmentEffect.CODEC);
        entity("divine_gift", DivineGiftEnchantmentEffect.CODEC);
        entity("venomous", VenomousEnchantmentEffect.CODEC);
        entity("vicious", ViciousEnchantmentEffect.CODEC);
        entity("thunderlord", ThunderlordEnchantmentEffect.CODEC);
        entity("thunderbolt", ThunderboltEnchantmentEffect.CODEC);
        entity("combo", ComboEnchantmentEffect.CODEC);
        entity("inferno", InfernoEnchantmentEffect.CODEC);
        entity("one_for_all", OneForAllEnchantmentEffect.CODEC);
        entity("soul_eater", SoulEaterEnchantmentEffect.CODEC);
        entity("swarm", SwarmEnchantmentEffect.CODEC);
        entity("fatal_tempo", FatalTempoEnchantmentEffect.CODEC);
        entity("ultimate_jerry", UltimateJerryEnchantmentEffect.CODEC);
        entity("ultimate_wise", UltimateWiseEnchantmentEffect.CODEC);
        entity("aiming", AimingEnchantmentEffect.CODEC);
        entity("chance", ChanceEnchantmentEffect.CODEC);
        entity("overload", OverloadEnchantmentEffect.CODEC);
        entity("snipe", SnipeEnchantmentEffect.CODEC);
        entity("toxophilite", ToxophiliteEnchantmentEffect.CODEC);
        entity("duplex", DuplexEnchantmentEffect.CODEC);
        entity("rend", RendEnchantmentEffect.CODEC);
        entity("rejuvenate", RejuvenateEnchantmentEffect.CODEC);
        entity("respite", RespiteEnchantmentEffect.CODEC);
        entity("counter_strike", CounterStrikeEnchantmentEffect.CODEC);
        entity("reflection", ReflectionEnchantmentEffect.CODEC);
        entity("transylvanian", TransylvanianEnchantmentEffect.CODEC);
        entity("last_stand", LastStandEnchantmentEffect.CODEC);
        entity("legion", LegionEnchantmentEffect.CODEC);
        entity("no_pain_no_gain", NoPainNoGainEnchantmentEffect.CODEC);
        entity("refrigerate", RefrigerateEnchantmentEffect.CODEC);
        entity("magnet", MagnetEnchantmentEffect.CODEC);
        entity("spiked_hook", SpikedHookEnchantmentEffect.CODEC);

        // Effects that change a number (arrows used, protection, fishing)
        value("infinite_quiver", InfiniteQuiverEnchantmentEffect.CODEC);
        value("true_protection", TrueProtectionEnchantmentEffect.CODEC);
        value("piscary", PiscaryEnchantmentEffect.CODEC);
        value("angler", AnglerEnchantmentEffect.CODEC);

    }

    private static void entity(String name, MapCodec<? extends EnchantmentEntityEffect> codec) {
        Registry.register(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE, Identifier.of(Chimeritum.MOD_ID, name), codec);
    }

    private static void value(String name, MapCodec<? extends EnchantmentValueEffect> codec) {
        Registry.register(Registries.ENCHANTMENT_VALUE_EFFECT_TYPE, Identifier.of(Chimeritum.MOD_ID, name), codec);
    }
}
