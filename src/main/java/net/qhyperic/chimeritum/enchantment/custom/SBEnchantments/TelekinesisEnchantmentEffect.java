package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

/**
 * Telekinesis: Drops go straight into your inventory (whatever doesn't fit still drops).
 */
public final class TelekinesisEnchantmentEffect {
    private TelekinesisEnchantmentEffect() {}

    /** Called by SBToolEvents whenever a block is broken with a tool that has this enchant. */
    public static void modifyDrops(ServerWorld world, PlayerEntity player, BlockState state, BlockPos pos, int level, List<ItemStack> drops) {

        for (ItemStack stack : drops) {
            player.getInventory().insertStack(stack); // shrinks the stack by what fit
        }
        drops.removeIf(ItemStack::isEmpty);
    }
}
