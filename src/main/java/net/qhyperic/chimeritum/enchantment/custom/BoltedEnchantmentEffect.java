package net.qhyperic.chimeritum.enchantment.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AnvilBlock;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

import java.util.Random;
import java.util.random.RandomGenerator;

public record BoltedEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<BoltedEnchantmentEffect> CODEC = MapCodec.unit(BoltedEnchantmentEffect::new);


    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {

        if (level ==1 ) {
            int r = world.getRandom().nextBetween(1, 10);
            EntityType.LIGHTNING_BOLT.spawn(world, user.getBlockPos(), SpawnReason.TRIGGERED);
            user.timeUntilRegen=0;
            user.damage(user.getDamageSources().lightningBolt(), r);
        }
        if (level == 2) {
            int r = world.getRandom().nextBetween(1, 20);
            EntityType.LIGHTNING_BOLT.spawn(world, user.getBlockPos(), SpawnReason.TRIGGERED);
            user.timeUntilRegen=0;
            user.damage(user.getDamageSources().lightningBolt(), r);
        }
        if (level == 3) {
            EntityType.LIGHTNING_BOLT.spawn(world, user.getBlockPos(), SpawnReason.TRIGGERED);
            int r = world.getRandom().nextBetween(1, 20);
            int res = r*2;

            user.timeUntilRegen=0;
            user.damage(user.getDamageSources().lightningBolt(), res);
            if (res >= 40) {
                world.getServer().getPlayerManager().broadcast(Text.literal("Max Hit!"), false);
                world.playSound(null, user.getBlockPos(), SoundEvents.BLOCK_ANVIL_LAND, SoundCategory.PLAYERS, 1500, 0.5f);
                world.spawnParticles(ParticleTypes.SOUL,  user.getX(),user.getY()+2,user.getZ(),1000,0.3,1000,0.3,0.02);
                world.spawnParticles(ParticleTypes.GLOW_SQUID_INK,  user.getX(),user.getY(),user.getZ(),1,0, -0.2,0,0.03);
                world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME,  user.getX(),user.getY()+0.1,user.getZ(),1000,0.3,1.3,0.3,0.04);
            }

            else {
                world.getServer().getPlayerManager().broadcast(Text.literal("Rolled:" + res), false);
            }
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
