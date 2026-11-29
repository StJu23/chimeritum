package net.qhyperic.chimeritum.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.qhyperic.chimeritum.Chimeritum;
import net.qhyperic.chimeritum.item.custom.Souflame_totemItem;
import net.qhyperic.chimeritum.item.custom.TerminatorItem;

public class ModItems {

    public static final Item FALLEN_GRACE = registerItem("fallen_grace", new Item(new Item.Settings()));

    public static final Item FALLEN_EFFIGY = registerItem( "fallen_effigy", new Item(new Item.Settings()));

    public static final Item RAW_ALLOY = registerItem( "raw_alloy", new Item(new Item.Settings()));

    public static final Item BLOODSHOT_ALLOY = registerItem( "bloodshot_alloy", new Item(new Item.Settings()));

    public static final Item SOULFIRE_TOTEM = registerItem("soulflame_totem", new Souflame_totemItem(new Item.Settings().maxCount(1).maxDamage(320)));

    public static  final Item BLOOMING_BEFALL = registerItem("blooming_befall", new Item(new Item.Settings().maxCount(16)));

    public static final Item LIMINAL_LIQUOR = registerItem("liminal_liquor", new Item(new Item.Settings().maxCount(16)));

    public static final Item BLAZING_BOUQUET = registerItem("blazing_bouquet", new Item(new Item.Settings().maxCount(16)));

    public static final Item BEFAZING_BOUQUELOOM = registerItem("befazing_bouqueloom", new Item(new Item.Settings().maxCount(16)));

    public static final Item HYPR_LOAD = registerItem("hypr_load", new Item(new Item.Settings()));

    public  static final Item EXPERIENCED_ORB = registerItem("experienced_orb", new Item(new Item.Settings().fireproof().maxCount(1).rarity(Rarity.EPIC)));

    public static final Item TERMINATOR = registerItem("terminator", new TerminatorItem(new Item.Settings().fireproof().maxDamage(1561).rarity(Rarity.EPIC)));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(Chimeritum.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Chimeritum.LOGGER.info("Registering Mod Items For" + Chimeritum.MOD_ID);



    }
}
