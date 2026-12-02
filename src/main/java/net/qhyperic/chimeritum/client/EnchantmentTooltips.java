package net.qhyperic.chimeritum.client;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.qhyperic.chimeritum.Chimeritum;

import java.util.List;

/**
 * Puts a short description (from the lang file, key "enchantment.chimeritum.<name>.desc")
 * under every Chimeritum enchant in an item's tooltip. Works on enchanted items and enchanted books.
 */
public final class EnchantmentTooltips {
    private EnchantmentTooltips() {}

    public static void register() {
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            addDescriptions(stack.get(DataComponentTypes.ENCHANTMENTS), lines);
            addDescriptions(stack.get(DataComponentTypes.STORED_ENCHANTMENTS), lines); // enchanted books
        });
    }

    private static void addDescriptions(ItemEnchantmentsComponent enchants, List<Text> lines) {
        if (enchants == null || enchants.isEmpty()) return;

        for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : enchants.getEnchantmentEntries()) {
            RegistryEntry<Enchantment> enchantment = entry.getKey();
            var key = enchantment.getKey();
            if (key.isEmpty() || !key.get().getValue().getNamespace().equals(Chimeritum.MOD_ID)) continue;

            // Find the tooltip line with this enchant's name ("Soul Eater V") and put the description below it
            String name = Enchantment.getName(enchantment, entry.getIntValue()).getString();
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).getString().equals(name)) {
                    String descKey = "enchantment." + Chimeritum.MOD_ID + "." + key.get().getValue().getPath() + ".desc";
                    lines.add(i + 1, Text.literal("  ").append(Text.translatable(descKey)).formatted(Formatting.DARK_GRAY));
                    break;
                }
            }
        }
    }
}
