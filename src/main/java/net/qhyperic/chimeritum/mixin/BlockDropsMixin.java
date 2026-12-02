package net.qhyperic.chimeritum.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBToolEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

/** Lets the Skyblock tool enchants change block drops (see SBToolEvents). */
@Mixin(Block.class)
public class BlockDropsMixin {
    @Inject(method = "getDroppedStacks(Lnet/minecraft/block/BlockState;Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/entity/BlockEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)Ljava/util/List;",
            at = @At("RETURN"), cancellable = true)
    private static void chimeritum$modifyDrops(BlockState state, ServerWorld world, BlockPos pos, BlockEntity blockEntity,
                                              Entity entity, ItemStack tool, CallbackInfoReturnable<List<ItemStack>> cir) {
        List<ItemStack> drops = new ArrayList<>(cir.getReturnValue()); // copy, the original list may be read-only
        SBToolEvents.handle(world, state, pos, entity, tool, drops);
        cir.setReturnValue(drops);
    }
}
