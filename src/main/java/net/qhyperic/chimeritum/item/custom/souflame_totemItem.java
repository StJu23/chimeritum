package net.qhyperic.chimeritum.item.custom;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;
import net.qhyperic.chimeritum.Chimeritum;

import java.util.Map;


public class souflame_totemItem extends Item {

    private static final Map<Block, Block>  SOULFLAME_TOTEM_MAP =
            Map.of(
                    Blocks.STONE, Blocks.COAL_ORE, Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE, Blocks.DEEPSLATE_COAL_ORE, Blocks.COAL_BLOCK, Blocks.COAL_BLOCK, Blocks.IRON_ORE,
                    Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE, Blocks.DEEPSLATE_IRON_ORE, Blocks.IRON_BLOCK,Blocks.IRON_BLOCK, Blocks.DIAMOND_ORE,
                    Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.DIAMOND_BLOCK, Blocks.DIAMOND_BLOCK, Blocks.ANCIENT_DEBRIS

            );

    public souflame_totemItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        Block clickedBlock = world.getBlockState(context.getBlockPos()) .getBlock();

        if (SOULFLAME_TOTEM_MAP.containsKey(clickedBlock)){
            if (!world.isClient()) {
                world.setBlockState(context.getBlockPos(), SOULFLAME_TOTEM_MAP.get(clickedBlock).getDefaultState());

                context.getStack().damage(1, ((ServerWorld)  world), ((ServerPlayerEntity) context.getPlayer()),
            item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                world.playSound(null, context.getBlockPos(), SoundEvents.BLOCK_GRINDSTONE_USE, SoundCategory.BLOCKS);
            }
        }
        return ActionResult.SUCCESS;

    }
}

