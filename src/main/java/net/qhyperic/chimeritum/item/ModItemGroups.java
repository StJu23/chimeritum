package net.qhyperic.chimeritum.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.qhyperic.chimeritum.Chimeritum;

import static net.qhyperic.chimeritum.item.ModItems.*;

public class ModItemGroups {

    public static final ItemGroup CHIMERITUM_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Chimeritum.MOD_ID, "chimeritum_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.FALLEN_GRACE))
                    .displayName(Text.translatable("itemgroup.chimeritum.chimeritum_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(FALLEN_GRACE);
                        entries.add(FALLEN_EFFIGY);
                        entries.add(RAW_ALLOY);
                        entries.add(BLOODSHOT_ALLOY);
                        entries.add(SOULFIRE_TOTEM);
                        entries.add(BLOOMING_BEFALL);
                        entries.add(LIMINAL_LIQUOR);
                        entries.add(BLAZING_BOUQUET);
                        entries.add(BEFAZING_BOUQUELOOM);
                        entries.add(HYPR_LOAD);
                        entries.add(EXPERIENCED_ORB);
                        entries.add(TERMINATOR);
                    }).build());


    public static void registerItemGroups() {
        Chimeritum.LOGGER.info("Registering Item Groups for" + Chimeritum.MOD_ID);
    }
}
