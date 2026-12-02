package net.qhyperic.chimeritum;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.client.model.FabricModelPredicateProviderRegistry;
import net.minecraft.util.Identifier;
import net.qhyperic.chimeritum.client.EnchantmentTooltips;
import net.qhyperic.chimeritum.item.ModItems;

public class ChimeritumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Short descriptions under every Chimeritum enchant in tooltips
        EnchantmentTooltips.register();

        // Tell the game how far the Terminator is drawn, so the model can switch pictures.
        // "pulling" = 1 while you hold right click with it, 0 otherwise.
        FabricModelPredicateProviderRegistry.register(ModItems.TERMINATOR, Identifier.ofVanilla("pulling"),
                (stack, world, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        // "pull" = 0.0 when you start drawing, 1.0 after a full second (20 ticks).
        FabricModelPredicateProviderRegistry.register(ModItems.TERMINATOR, Identifier.ofVanilla("pull"),
                (stack, world, entity, seed) -> {
                    if (entity == null || entity.getActiveItem() != stack) return 0.0f;
                    return (stack.getMaxUseTime(entity) - entity.getItemUseTimeLeft()) / 20.0f;
                });
    }
}
