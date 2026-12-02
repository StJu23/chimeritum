package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

/**
 * Harvesting: Fully grown crops have a 12.5% chance per level to drop double.
 */
public final class HarvestingEnchantmentEffect {
    private HarvestingEnchantmentEffect() {}

    /** Called by SBToolEvents whenever a block is broken with a tool that has this enchant. */
    public static void modifyDrops(ServerWorld world, PlayerEntity player, BlockState state, BlockPos pos, int level, List<ItemStack> drops) {

        if (!(state.getBlock() instanceof CropBlock crop) || !crop.isMature(state)) return;
        if (world.getRandom().nextFloat() < 0.125f * level) SBHelper.duplicate(drops);
    }
}
