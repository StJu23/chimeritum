package net.qhyperic.chimeritum.enchantment;

import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
import net.minecraft.item.Item;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Formatting;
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
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.GrowthEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SugarRushEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.BigBrainEnchantmentEffect;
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
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.ReplenishEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.HarvestingEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.PristineEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SmeltingTouchEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.TelekinesisEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.PiscaryEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.AnglerEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.MagnetEnchantmentEffect;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SpikedHookEnchantmentEffect;

import java.util.function.Consumer;

/** All Skyblock-style enchants. Called from ModEnchantments.bootstrap (datagen). */
public class ModSBEnchantments {
    public static final RegistryKey<Enchantment> CLEAVE = key("cleave");
    public static final RegistryKey<Enchantment> CRITICAL = key("critical");
    public static final RegistryKey<Enchantment> CUBISM = key("cubism");
    public static final RegistryKey<Enchantment> DRAGON_HUNTER = key("dragon_hunter");
    public static final RegistryKey<Enchantment> ENDER_SLAYER = key("ender_slayer");
    public static final RegistryKey<Enchantment> SMOLDERING = key("smoldering");
    public static final RegistryKey<Enchantment> TABASCO = key("tabasco");
    public static final RegistryKey<Enchantment> EXECUTE = key("execute");
    public static final RegistryKey<Enchantment> PROSECUTE = key("prosecute");
    public static final RegistryKey<Enchantment> GIANT_KILLER = key("giant_killer");
    public static final RegistryKey<Enchantment> TITAN_KILLER = key("titan_killer");
    public static final RegistryKey<Enchantment> FIRST_STRIKE = key("first_strike");
    public static final RegistryKey<Enchantment> TRIPLE_STRIKE = key("triple_strike");
    public static final RegistryKey<Enchantment> LETHALITY = key("lethality");
    public static final RegistryKey<Enchantment> LIFE_STEAL = key("life_steal");
    public static final RegistryKey<Enchantment> SYPHON = key("syphon");
    public static final RegistryKey<Enchantment> MANA_STEAL = key("mana_steal");
    public static final RegistryKey<Enchantment> VAMPIRISM = key("vampirism");
    public static final RegistryKey<Enchantment> EXPERIENCE = key("experience");
    public static final RegistryKey<Enchantment> CHAMPION = key("champion");
    public static final RegistryKey<Enchantment> SCAVENGER = key("scavenger");
    public static final RegistryKey<Enchantment> LUCK = key("luck");
    public static final RegistryKey<Enchantment> DIVINE_GIFT = key("divine_gift");
    public static final RegistryKey<Enchantment> VENOMOUS = key("venomous");
    public static final RegistryKey<Enchantment> VICIOUS = key("vicious");
    public static final RegistryKey<Enchantment> THUNDERLORD = key("thunderlord");
    public static final RegistryKey<Enchantment> THUNDERBOLT = key("thunderbolt");
    public static final RegistryKey<Enchantment> COMBO = key("combo");
    public static final RegistryKey<Enchantment> INFERNO = key("inferno");
    public static final RegistryKey<Enchantment> ONE_FOR_ALL = key("one_for_all");
    public static final RegistryKey<Enchantment> SOUL_EATER = key("soul_eater");
    public static final RegistryKey<Enchantment> SWARM = key("swarm");
    public static final RegistryKey<Enchantment> FATAL_TEMPO = key("fatal_tempo");
    public static final RegistryKey<Enchantment> ULTIMATE_JERRY = key("ultimate_jerry");
    public static final RegistryKey<Enchantment> ULTIMATE_WISE = key("ultimate_wise");
    public static final RegistryKey<Enchantment> AIMING = key("aiming");
    public static final RegistryKey<Enchantment> CHANCE = key("chance");
    public static final RegistryKey<Enchantment> INFINITE_QUIVER = key("infinite_quiver");
    public static final RegistryKey<Enchantment> OVERLOAD = key("overload");
    public static final RegistryKey<Enchantment> SNIPE = key("snipe");
    public static final RegistryKey<Enchantment> TOXOPHILITE = key("toxophilite");
    public static final RegistryKey<Enchantment> DUPLEX = key("duplex");
    public static final RegistryKey<Enchantment> REND = key("rend");
    public static final RegistryKey<Enchantment> GROWTH = key("growth");
    public static final RegistryKey<Enchantment> SUGAR_RUSH = key("sugar_rush");
    public static final RegistryKey<Enchantment> BIG_BRAIN = key("big_brain");
    public static final RegistryKey<Enchantment> REJUVENATE = key("rejuvenate");
    public static final RegistryKey<Enchantment> RESPITE = key("respite");
    public static final RegistryKey<Enchantment> COUNTER_STRIKE = key("counter_strike");
    public static final RegistryKey<Enchantment> REFLECTION = key("reflection");
    public static final RegistryKey<Enchantment> TRUE_PROTECTION = key("true_protection");
    public static final RegistryKey<Enchantment> TRANSYLVANIAN = key("transylvanian");
    public static final RegistryKey<Enchantment> LAST_STAND = key("last_stand");
    public static final RegistryKey<Enchantment> LEGION = key("legion");
    public static final RegistryKey<Enchantment> NO_PAIN_NO_GAIN = key("no_pain_no_gain");
    public static final RegistryKey<Enchantment> REFRIGERATE = key("refrigerate");
    public static final RegistryKey<Enchantment> REPLENISH = key("replenish");
    public static final RegistryKey<Enchantment> HARVESTING = key("harvesting");
    public static final RegistryKey<Enchantment> PRISTINE = key("pristine");
    public static final RegistryKey<Enchantment> SMELTING_TOUCH = key("smelting_touch");
    public static final RegistryKey<Enchantment> TELEKINESIS = key("telekinesis");
    public static final RegistryKey<Enchantment> PISCARY = key("piscary");
    public static final RegistryKey<Enchantment> ANGLER = key("angler");
    public static final RegistryKey<Enchantment> MAGNET = key("magnet");
    public static final RegistryKey<Enchantment> SPIKED_HOOK = key("spiked_hook");

    /** Which items an enchant goes on, and in which slot it works. */
    private enum Group {
        WEAPON(ItemTags.WEAPON_ENCHANTABLE, ItemTags.SWORD_ENCHANTABLE, AttributeModifierSlot.MAINHAND),
        BOW(ItemTags.BOW_ENCHANTABLE, ItemTags.BOW_ENCHANTABLE, AttributeModifierSlot.MAINHAND),
        ARMOR(ItemTags.ARMOR_ENCHANTABLE, ItemTags.ARMOR_ENCHANTABLE, AttributeModifierSlot.ARMOR),
        CHEST(ItemTags.CHEST_ARMOR_ENCHANTABLE, ItemTags.CHEST_ARMOR_ENCHANTABLE, AttributeModifierSlot.CHEST),
        HEAD(ItemTags.HEAD_ARMOR_ENCHANTABLE, ItemTags.HEAD_ARMOR_ENCHANTABLE, AttributeModifierSlot.HEAD),
        FEET(ItemTags.FOOT_ARMOR_ENCHANTABLE, ItemTags.FOOT_ARMOR_ENCHANTABLE, AttributeModifierSlot.FEET),
        MINING(ItemTags.MINING_ENCHANTABLE, ItemTags.MINING_ENCHANTABLE, AttributeModifierSlot.MAINHAND),
        HOE(ItemTags.HOES, ItemTags.HOES, AttributeModifierSlot.MAINHAND),
        FISHING(ItemTags.FISHING_ENCHANTABLE, ItemTags.FISHING_ENCHANTABLE, AttributeModifierSlot.MAINHAND);

        final TagKey<Item> supported, primary;
        final AttributeModifierSlot slot;

        Group(TagKey<Item> supported, TagKey<Item> primary, AttributeModifierSlot slot) {
            this.supported = supported;
            this.primary = primary;
            this.slot = slot;
        }
    }

    public static void bootstrap(Registerable<Enchantment> registerable) {
        var enchantments = registerable.getRegistryLookup(RegistryKeys.ENCHANTMENT);
        var items = registerable.getRegistryLookup(RegistryKeys.ITEM);

        // ===== Normal enchants =====
        add(registerable, items, null, CLEAVE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new CleaveEnchantmentEffect()));
        add(registerable, items, null, CRITICAL, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new CriticalEnchantmentEffect()));
        add(registerable, items, null, CUBISM, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new CubismEnchantmentEffect()));
        add(registerable, items, null, DRAGON_HUNTER, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new DragonHunterEnchantmentEffect()));
        add(registerable, items, null, ENDER_SLAYER, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new EnderSlayerEnchantmentEffect()));
        add(registerable, items, null, SMOLDERING, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new SmolderingEnchantmentEffect()));
        add(registerable, items, null, TABASCO, Group.WEAPON, 3,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new TabascoEnchantmentEffect()));
        add(registerable, items, null, EXECUTE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ExecuteEnchantmentEffect()));
        add(registerable, items, null, PROSECUTE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ProsecuteEnchantmentEffect()));
        add(registerable, items, null, GIANT_KILLER, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new GiantKillerEnchantmentEffect()));
        add(registerable, items, null, TITAN_KILLER, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new TitanKillerEnchantmentEffect()));
        add(registerable, items, null, FIRST_STRIKE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new FirstStrikeEnchantmentEffect()));
        add(registerable, items, null, TRIPLE_STRIKE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new TripleStrikeEnchantmentEffect()));
        add(registerable, items, null, LETHALITY, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new LethalityEnchantmentEffect()));
        add(registerable, items, null, LIFE_STEAL, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new LifeStealEnchantmentEffect()));
        add(registerable, items, null, SYPHON, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new SyphonEnchantmentEffect()));
        add(registerable, items, null, MANA_STEAL, Group.WEAPON, 3,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ManaStealEnchantmentEffect()));
        add(registerable, items, null, VAMPIRISM, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new VampirismEnchantmentEffect()));
        add(registerable, items, null, EXPERIENCE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ExperienceEnchantmentEffect()));
        add(registerable, items, null, CHAMPION, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ChampionEnchantmentEffect()));
        add(registerable, items, null, SCAVENGER, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ScavengerEnchantmentEffect()));
        add(registerable, items, null, LUCK, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new LuckEnchantmentEffect()));
        add(registerable, items, null, DIVINE_GIFT, Group.WEAPON, 3,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new DivineGiftEnchantmentEffect()));
        add(registerable, items, null, VENOMOUS, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new VenomousEnchantmentEffect()));
        add(registerable, items, null, VICIOUS, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ViciousEnchantmentEffect()));
        add(registerable, items, null, THUNDERLORD, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ThunderlordEnchantmentEffect()));
        add(registerable, items, null, THUNDERBOLT, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ThunderboltEnchantmentEffect()));
        add(registerable, items, null, AIMING, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPAWNED, new AimingEnchantmentEffect()));
        add(registerable, items, null, CHANCE, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ChanceEnchantmentEffect()));
        add(registerable, items, null, INFINITE_QUIVER, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.AMMO_USE, new InfiniteQuiverEnchantmentEffect()));
        add(registerable, items, null, OVERLOAD, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPAWNED, new OverloadEnchantmentEffect()));
        add(registerable, items, null, SNIPE, Group.BOW, 4,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new SnipeEnchantmentEffect()));
        add(registerable, items, null, TOXOPHILITE, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPAWNED, new ToxophiliteEnchantmentEffect()));
        add(registerable, items, null, GROWTH, Group.ARMOR, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, GrowthEnchantmentEffect.create(GROWTH.getValue())));
        add(registerable, items, null, SUGAR_RUSH, Group.FEET, 3,
                b -> b.addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, SugarRushEnchantmentEffect.create(SUGAR_RUSH.getValue())));
        add(registerable, items, null, BIG_BRAIN, Group.HEAD, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, BigBrainEnchantmentEffect.create(BIG_BRAIN.getValue())));
        add(registerable, items, null, REJUVENATE, Group.ARMOR, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.TICK, new RejuvenateEnchantmentEffect()));
        add(registerable, items, null, RESPITE, Group.ARMOR, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.TICK, new RespiteEnchantmentEffect()));
        add(registerable, items, null, COUNTER_STRIKE, Group.CHEST, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.VICTIM, EnchantmentEffectTarget.ATTACKER, new CounterStrikeEnchantmentEffect()));
        add(registerable, items, null, REFLECTION, Group.ARMOR, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.VICTIM, EnchantmentEffectTarget.ATTACKER, new ReflectionEnchantmentEffect()));
        add(registerable, items, null, TRUE_PROTECTION, Group.CHEST, 1,
                b -> b.addEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION, new TrueProtectionEnchantmentEffect()));
        add(registerable, items, null, TRANSYLVANIAN, Group.ARMOR, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.ATTACKER, new TransylvanianEnchantmentEffect()));
        add(registerable, items, null, REPLENISH, Group.HOE, 1,
                b -> { /* handled in SBToolEvents */ });
        add(registerable, items, null, HARVESTING, Group.HOE, 5,
                b -> { /* handled in SBToolEvents */ });
        add(registerable, items, null, PRISTINE, Group.MINING, 5,
                b -> { /* handled in SBToolEvents */ });
        add(registerable, items, null, SMELTING_TOUCH, Group.MINING, 1,
                b -> { /* handled in SBToolEvents */ });
        add(registerable, items, null, TELEKINESIS, Group.MINING, 1,
                b -> { /* handled in SBToolEvents */ });
        add(registerable, items, null, PISCARY, Group.FISHING, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.FISHING_TIME_REDUCTION, new PiscaryEnchantmentEffect()));
        add(registerable, items, null, ANGLER, Group.FISHING, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.FISHING_LUCK_BONUS, new AnglerEnchantmentEffect()));
        add(registerable, items, null, MAGNET, Group.FISHING, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.TICK, new MagnetEnchantmentEffect()));
        add(registerable, items, null, SPIKED_HOOK, Group.FISHING, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new SpikedHookEnchantmentEffect()));

        // ===== Ultimate enchants =====
        // Rare, pink + bold in the tooltip, and only ONE ultimate per item
        RegistryEntryList<Enchantment> ultimates = RegistryEntryList.of(
                enchantments.getOrThrow(COMBO),
                enchantments.getOrThrow(INFERNO),
                enchantments.getOrThrow(ONE_FOR_ALL),
                enchantments.getOrThrow(SOUL_EATER),
                enchantments.getOrThrow(SWARM),
                enchantments.getOrThrow(FATAL_TEMPO),
                enchantments.getOrThrow(ULTIMATE_JERRY),
                enchantments.getOrThrow(ULTIMATE_WISE),
                enchantments.getOrThrow(DUPLEX),
                enchantments.getOrThrow(REND),
                enchantments.getOrThrow(LAST_STAND),
                enchantments.getOrThrow(LEGION),
                enchantments.getOrThrow(NO_PAIN_NO_GAIN),
                enchantments.getOrThrow(REFRIGERATE));
        add(registerable, items, ultimates, COMBO, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ComboEnchantmentEffect()));
        add(registerable, items, ultimates, INFERNO, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new InfernoEnchantmentEffect()));
        add(registerable, items, ultimates, ONE_FOR_ALL, Group.WEAPON, 1,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new OneForAllEnchantmentEffect()));
        add(registerable, items, ultimates, SOUL_EATER, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new SoulEaterEnchantmentEffect()));
        add(registerable, items, ultimates, SWARM, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new SwarmEnchantmentEffect()));
        add(registerable, items, ultimates, FATAL_TEMPO, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new FatalTempoEnchantmentEffect()));
        add(registerable, items, ultimates, ULTIMATE_JERRY, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new UltimateJerryEnchantmentEffect()));
        add(registerable, items, ultimates, ULTIMATE_WISE, Group.WEAPON, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new UltimateWiseEnchantmentEffect()));
        add(registerable, items, ultimates, DUPLEX, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPAWNED, new DuplexEnchantmentEffect()));
        add(registerable, items, ultimates, REND, Group.BOW, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new RendEnchantmentEffect()));
        add(registerable, items, ultimates, LAST_STAND, Group.CHEST, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.TICK, new LastStandEnchantmentEffect()));
        add(registerable, items, ultimates, LEGION, Group.CHEST, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.TICK, new LegionEnchantmentEffect()));
        add(registerable, items, ultimates, NO_PAIN_NO_GAIN, Group.CHEST, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.VICTIM, EnchantmentEffectTarget.ATTACKER, new NoPainNoGainEnchantmentEffect()));
        add(registerable, items, ultimates, REFRIGERATE, Group.CHEST, 5,
                b -> b.addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.VICTIM, EnchantmentEffectTarget.ATTACKER, new RefrigerateEnchantmentEffect()));
    }

    /** ultimates == null means a normal enchant. */
    private static void add(Registerable<Enchantment> registerable, RegistryEntryLookup<Item> items,
                            RegistryEntryList<Enchantment> ultimates, RegistryKey<Enchantment> key,
                            Group group, int maxLevel, Consumer<Enchantment.Builder> effects) {
        boolean ultimate = ultimates != null;
        Enchantment.Builder builder = Enchantment.builder(Enchantment.definition(
                items.getOrThrow(group.supported),
                items.getOrThrow(group.primary),
                ultimate ? 1 : 5,                 // weight: ultimates are rare
                maxLevel,
                Enchantment.leveledCost(10, 10),
                Enchantment.leveledCost(30, 10),
                ultimate ? 8 : 2,                 // anvil cost
                group.slot));
        if (ultimate) builder.exclusiveSet(ultimates);
        effects.accept(builder);

        Enchantment enchantment = builder.build(key.getValue());
        if (ultimate) {
            // Same enchant, but the name is pink and bold, like Skyblock ultimates
            enchantment = new Enchantment(
                    enchantment.description().copy().formatted(Formatting.LIGHT_PURPLE, Formatting.BOLD),
                    enchantment.definition(), enchantment.exclusiveSet(), enchantment.effects());
        }
        registerable.register(key, enchantment);
    }

    private static RegistryKey<Enchantment> key(String name) {
        return RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(Chimeritum.MOD_ID, name));
    }
}
