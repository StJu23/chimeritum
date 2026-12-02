package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments;

import net.minecraft.block.BlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.qhyperic.chimeritum.enchantment.ModSBEnchantments;

import java.util.List;

/**
 * Tool enchants (Telekinesis, Smelting Touch...) need to change what a block drops.
 * Enchantments can't do that by themselves, so mixin/BlockDropsMixin calls handle() every time
 * Minecraft works out a block's drops.
 */
public final class SBToolEvents {
    private SBToolEvents() {}

    @FunctionalInterface
    private interface DropModifier {
        void modifyDrops(ServerWorld world, PlayerEntity player, BlockState state, BlockPos pos, int level, List<ItemStack> drops);
    }

    public static void handle(ServerWorld world, BlockState state, BlockPos pos, Entity breaker, ItemStack tool, List<ItemStack> drops) {
        // Only blocks broken by a player with a tool
        if (!(breaker instanceof PlayerEntity player) || tool == null || tool.isEmpty()) return;
        run(world, player, tool, state, pos, drops, ModSBEnchantments.REPLENISH, ReplenishEnchantmentEffect::modifyDrops);
        run(world, player, tool, state, pos, drops, ModSBEnchantments.HARVESTING, HarvestingEnchantmentEffect::modifyDrops);
        run(world, player, tool, state, pos, drops, ModSBEnchantments.PRISTINE, PristineEnchantmentEffect::modifyDrops);
        run(world, player, tool, state, pos, drops, ModSBEnchantments.SMELTING_TOUCH, SmeltingTouchEnchantmentEffect::modifyDrops);
        run(world, player, tool, state, pos, drops, ModSBEnchantments.TELEKINESIS, TelekinesisEnchantmentEffect::modifyDrops);
    }

    private static void run(ServerWorld world, PlayerEntity player, ItemStack tool, BlockState state, BlockPos pos,
                            List<ItemStack> drops, RegistryKey<Enchantment> key, DropModifier modifier) {
        var entry = world.getRegistryManager().get(RegistryKeys.ENCHANTMENT).getEntry(key);
        if (entry.isEmpty()) return;
        int level = EnchantmentHelper.getLevel(entry.get(), tool);
        if (level > 0) modifier.modifyDrops(world, player, state, pos, level, drops);
    }
}
