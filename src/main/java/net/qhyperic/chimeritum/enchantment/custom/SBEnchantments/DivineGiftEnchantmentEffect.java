package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

/**
 * DivineGift: Magic Find: killing a mob has a 2% chance per level to drop its loot 3 more times.
 */
public record DivineGiftEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<DivineGiftEnchantmentEffect> CODEC = MapCodec.unit(DivineGiftEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        LivingEntity attacker = SBHelper.attacker(context); // you
        LivingEntity target = SBHelper.target(user);        // the mob you hit
        if (attacker == null || target == null) return;

        if (!SBHelper.wasKilled(target) || world.getRandom().nextFloat() >= 0.02f * level) return;
        for (int i = 0; i < 3; i++) SBHelper.dropLootAgain(world, target, attacker);
        world.playSound(null, target.getBlockPos(), SoundEvents.ENTITY_PLAYER_LEVELUP, SoundCategory.PLAYERS, 1f, 1.5f);
        if (attacker instanceof PlayerEntity player) player.sendMessage(Text.literal("§d§lRARE DROP!"), true);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
