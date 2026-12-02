package net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.Ultimates;

import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.qhyperic.chimeritum.enchantment.custom.SBEnchantments.SBHelper;

/**
 * Duplex: ULTIMATE. Shoots a second burning arrow that deals 20% damage per level.
 */
public record DuplexEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<DuplexEnchantmentEffect> CODEC = MapCodec.unit(DuplexEnchantmentEffect::new);

    @Override
    public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
        // Runs once when an arrow is shot with the enchanted bow
        LivingEntity shooter = SBHelper.attacker(context);
        if (shooter == null || !(user instanceof PersistentProjectileEntity arrow)) return;

        ArrowEntity second = new ArrowEntity(world, shooter, new ItemStack(Items.ARROW), arrow.getWeaponStack());
        second.setPosition(arrow.getX(), arrow.getY() + 0.15, arrow.getZ());
        second.setVelocity(arrow.getVelocity());
        second.setDamage(arrow.getDamage() * 0.2 * level);
        second.setOnFireFor(100f);
        second.pickupType = PersistentProjectileEntity.PickupPermission.CREATIVE_ONLY;
        world.spawnEntity(second);
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> getCodec() {
        return CODEC;
    }
}
