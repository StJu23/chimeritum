package net.qhyperic.chimeritum.item.custom;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class TerminatorItem extends BowItem {


    public TerminatorItem(Settings settings) {
        super(settings);
    }

    // Runs when you right click with the Terminator
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand); // the bow you're holding

        if (!world.isClient) {
            // Only the server spawns arrows. Step 3 goes here!
            float[] angles = {-5f, 0f, 5f};
            for (float angle : angles) {
                System.out.println("pew");
                ArrowEntity arrow = new ArrowEntity(world, user, new ItemStack(Items.ARROW), stack);
                arrow.setVelocity(user, user.getPitch(), user.getYaw() + angle, 0f, 3.0f, 0f);
                world.spawnEntity(arrow);
                arrow.setDamage(100 / 3.0);
            }
        }

        user.getItemCooldownManager().set(this, 2); // 5 ticks = 0.25 seconds between shots
        return TypedActionResult.success(stack);    // "done", without starting to draw the bow
    }
}
