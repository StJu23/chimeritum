package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;

/**
 * Pristine: 2% chance per level for a block to drop double, with a sparkle.
 */
public final class PristineEnchantmentEffect {
    private PristineEnchantmentEffect() {}

    /** Called by SBToolEvents whenever a block is broken with a tool that has this enchant. */
    public static void modifyDrops(ServerWorld world, PlayerEntity player, BlockState state, BlockPos pos, int level, List<ItemStack> drops) {

        if (world.getRandom().nextFloat() >= 0.02f * level) return;
        SBHelper.duplicate(drops);
        world.spawnParticles(ParticleTypes.END_ROD, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 10, 0.3, 0.3, 0.3, 0.05);
        world.playSound(null, pos, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.BLOCKS, 1f, 1.2f);
    }
}
