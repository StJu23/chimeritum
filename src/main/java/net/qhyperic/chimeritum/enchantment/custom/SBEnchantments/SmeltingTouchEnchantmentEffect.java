package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

/**
 * SmeltingTouch: Mined blocks drop their smelted version (iron ore -> iron ingot, sand -> glass...).
 */
public final class SmeltingTouchEnchantmentEffect {
    private SmeltingTouchEnchantmentEffect() {}

    /** Called by SBToolEvents whenever a block is broken with a tool that has this enchant. */
    public static void modifyDrops(ServerWorld world, PlayerEntity player, BlockState state, BlockPos pos, int level, List<ItemStack> drops) {

        for (int i = 0; i < drops.size(); i++) {
            ItemStack stack = drops.get(i);
            var recipe = world.getRecipeManager().getFirstMatch(RecipeType.SMELTING, new SingleStackRecipeInput(stack), world);
            if (recipe.isPresent()) {
                ItemStack result = recipe.get().value().getResult(world.getRegistryManager());
                drops.set(i, result.copyWithCount(result.getCount() * stack.getCount()));
            }
        }
    }
}
