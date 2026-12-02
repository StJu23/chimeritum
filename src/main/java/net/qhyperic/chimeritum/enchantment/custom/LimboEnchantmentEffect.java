package net.qhyperic.chimeritum.enchantment.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record LimboEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<LimboEnchantmentEffect> CODEC = MapCodec.unit(LimboEnchantmentEffect::new);
    private static final Map<UUID, Integer> CHARGES = new HashMap<>();

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // user = the attacker (who hit you), context.owner() = you (the one wearing the chestplate)
        Entity wearer = context.owner();
        if (wearer == null) return;

        UUID id = wearer.getUuid();

        // Count the hit
        int charges = CHARGES.getOrDefault(id, 0);
        charges = charges + 1;
        CHARGES.put(id, charges);

        // Hits needed: level 1 = 20, level 5 = 8
        int needed = 20 - (level - 1) * 3;
        // int needed = 3; // <- use this line instead while testing

        if (charges < needed) {
            // Not full yet: show the charge bar above the hotbar
            if (wearer instanceof PlayerEntity player) {
                String bar = "■".repeat(charges) + "□".repeat(needed - charges);
                player.sendMessage(Text.literal("Limbo " + bar), true);
            }
            return;
        }

        // FULL! Reset and trigger Limbo
        CHARGES.remove(id);

        double radius = level * 4;                                  // level 1 = 4 blocks, level 5 = 20 blocks
        int freezeTicks = (level == 5) ? 20 : 10 + (level - 1) * 2; // 0.5s, 0.6s, 0.7s, 0.8s, 1.0s

        Box area = wearer.getBoundingBox().expand(radius);
        List<Entity> nearby = world.getOtherEntities(wearer, area);

        for (Entity e : nearby) {
            if (!(e instanceof HostileEntity mob)) continue; // only freeze monsters

            // 1. Push away from you (gets stronger with level: 0.8 at level 1, 2.0 at level 5)
            double pushStrength = 0.1 + level * 0.1;
            mob.takeKnockback(pushStrength, wearer.getX() - mob.getX(), wearer.getZ() - mob.getZ());
            mob.velocityModified = true; // send the push to the client

            // 2. Freeze: Slowness doesn't stop the push, so they fly, land, and then can't move.
            //    +10 ticks so the time in the air doesn't eat up the freeze.
            mob.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, freezeTicks + 10, 255, false, false));
            mob.setFrozenTicks(140 + freezeTicks + 10); // icy powder-snow look

            // Little burst on every frozen mob
            world.spawnParticles(ParticleTypes.SNOWFLAKE, mob.getX(), mob.getY() + 1, mob.getZ(), 20, 0.3, 0.5, 0.3, 0.02);
        }

        // The big moment around you
        world.playSound(null, wearer.getBlockPos(), SoundEvents.BLOCK_GLASS_BREAK, SoundCategory.PLAYERS, 1.5f, 0.5f);
        world.playSound(null, wearer.getBlockPos(), SoundEvents.ENTITY_PLAYER_HURT_FREEZE, SoundCategory.PLAYERS, 1.5f, 0.8f);
        world.spawnParticles(ParticleTypes.SOUL, wearer.getX(), wearer.getY() + 1, wearer.getZ(), 150, radius / 3, 0.5, radius / 3, 0.05);
        world.spawnParticles(ParticleTypes.SNOWFLAKE, wearer.getX(), wearer.getY() + 1, wearer.getZ(), 200, radius / 3, 0.5, radius / 3, 0.1);

        if (wearer instanceof PlayerEntity player) {
            player.sendMessage(Text.literal("§bLIMBO!"), true);
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
