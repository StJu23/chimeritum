package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

/**
 * Replenish: Harvesting a fully grown crop replants it automatically (uses one seed from the drops).
 */
public final class ReplenishEnchantmentEffect {
    private ReplenishEnchantmentEffect() {}

    /** Called by SBToolEvents whenever a block is broken with a tool that has this enchant. */
    public static void modifyDrops(ServerWorld world, PlayerEntity player, BlockState state, BlockPos pos, int level, List<ItemStack> drops) {

        if (!(state.getBlock() instanceof CropBlock crop) || !crop.isMature(state)) return;
        Item seed = state.getBlock().asItem(); // for crops the block item IS the seed (wheat -> wheat seeds)
        for (ItemStack stack : drops) {
            if (stack.isOf(seed)) {
                stack.decrement(1);
                world.setBlockState(pos, crop.getDefaultState()); // age 0 = freshly planted
                return;
            }
        }
    }
}
