package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.mob.Monster;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.server.world.ServerWorld;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Shared tools for all the Skyblock-style enchant effects.
 */
public final class SBHelper {
    private SBHelper() {}

    /** The one holding/wearing the enchanted item. */
    public static LivingEntity attacker(EnchantmentEffectContext context) {
        return context.owner() instanceof LivingEntity living ? living : null;
    }

    /** The mob that got hit. Hitting a part of the Ender Dragon counts as hitting the dragon. */
    public static LivingEntity target(Entity hit) {
        if (hit instanceof EnderDragonPart part) return part.owner;
        return hit instanceof LivingEntity living ? living : null;
    }

    /** Your current attack damage stat (weapon + Strength + other boosts). */
    public static float weaponDamage(LivingEntity attacker) {
        return (float) attacker.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
    }

    /** Same rule as vanilla critical hits: falling, not on the ground, not climbing, not in water. */
    public static boolean isCrit(LivingEntity attacker) {
        return attacker.fallDistance > 0 && !attacker.isOnGround() && !attacker.isClimbing() && !attacker.isTouchingWater();
    }

    /**
     * Extra damage on top of the normal hit. Resets the invulnerability frames first (like Bolted does),
     * otherwise the game ignores it because the mob was just hit.
     * Magic damage has no attacker, so it doesn't add extra knockback; drops and XP still count as your kill.
     */
    public static void bonusDamage(ServerWorld world, LivingEntity target, float amount) {
        if (amount <= 0 || !target.isAlive()) return;
        target.timeUntilRegen = 0;
        target.damage(world.getDamageSources().magic(), amount);
    }

    /** True if the normal hit already killed the target. */
    public static boolean wasKilled(LivingEntity target) {
        return target.isDead() || !target.isAlive();
    }

    /** Lightning that looks and sounds real but doesn't hurt anyone or start fires. */
    public static void cosmeticLightning(ServerWorld world, Entity at) {
        LightningEntity bolt = EntityType.LIGHTNING_BOLT.create(world);
        if (bolt == null) return;
        bolt.refreshPositionAfterTeleport(at.getPos());
        bolt.setCosmetic(true);
        world.spawnEntity(bolt);
    }

    /** All monsters within radius blocks of center, except the ones in exclude. */
    public static List<LivingEntity> nearbyMonsters(ServerWorld world, Entity center, double radius, Entity... exclude) {
        List<Entity> skip = Arrays.asList(exclude);
        return world.getEntitiesByClass(LivingEntity.class, center.getBoundingBox().expand(radius),
                e -> e instanceof Monster && e.isAlive() && !skip.contains(e));
    }

    /** Rolls the mob's loot table one more time and drops the result (for Luck, Chance, Divine Gift). */
    public static void dropLootAgain(ServerWorld world, LivingEntity target, LivingEntity killer) {
        LootTable table = world.getServer().getReloadableRegistries().getLootTable(target.getLootTable());
        LootContextParameterSet params = new LootContextParameterSet.Builder(world)
                .add(LootContextParameters.THIS_ENTITY, target)
                .add(LootContextParameters.ORIGIN, target.getPos())
                .add(LootContextParameters.DAMAGE_SOURCE, world.getDamageSources().generic())
                .addOptional(LootContextParameters.ATTACKING_ENTITY, killer)
                .build(LootContextTypes.ENTITY);
        table.generateLoot(params, target::dropStack);
    }

    /** Doubles a list of drops (for Harvesting, Pristine). */
    public static void duplicate(List<ItemStack> drops) {
        List<ItemStack> copies = new ArrayList<>();
        for (ItemStack stack : drops) copies.add(stack.copy());
        drops.addAll(copies);
    }
}
