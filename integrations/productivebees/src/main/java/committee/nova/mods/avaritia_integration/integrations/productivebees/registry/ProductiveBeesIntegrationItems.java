package committee.nova.mods.avaritia_integration.integrations.productivebees.registry;

import committee.nova.mods.avaritia_integration.AvaritiaIntegration;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ProductiveBeesIntegrationItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AvaritiaIntegration.MOD_ID);

    public static final DeferredItem<Item> BLAZE_CUBE_COMB = ITEMS.registerSimpleItem("blaze_cube_comb");
    public static final DeferredItem<Item> DIAMOND_LATTICE_COMB = ITEMS.registerSimpleItem("diamond_lattice_comb");
    public static final DeferredItem<Item> CRYSTAL_MATRIX_COMB = ITEMS.registerSimpleItem("crystal_matrix_comb",
            new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<Item> STAR_FUEL_COMB = ITEMS.registerSimpleItem("star_fuel_comb",
            new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final DeferredItem<Item> NEUTRONIUM_COMB = ITEMS.registerSimpleItem("neutronium_comb",
            new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<Item> INFINITY_COMB = ITEMS.registerSimpleItem("infinity_comb",
            new Item.Properties().rarity(Rarity.EPIC));

    public static final DeferredItem<BlockItem> COMB_BLAZE_CUBE =
            ITEMS.registerSimpleBlockItem(ProductiveBeesIntegrationBlocks.COMB_BLAZE_CUBE);
    public static final DeferredItem<BlockItem> COMB_DIAMOND_LATTICE =
            ITEMS.registerSimpleBlockItem(ProductiveBeesIntegrationBlocks.COMB_DIAMOND_LATTICE);
    public static final DeferredItem<BlockItem> COMB_CRYSTAL_MATRIX = ITEMS.registerSimpleBlockItem(
            ProductiveBeesIntegrationBlocks.COMB_CRYSTAL_MATRIX, new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<BlockItem> COMB_STAR_FUEL = ITEMS.registerSimpleBlockItem(
            ProductiveBeesIntegrationBlocks.COMB_STAR_FUEL, new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final DeferredItem<BlockItem> COMB_NEUTRONIUM = ITEMS.registerSimpleBlockItem(
            ProductiveBeesIntegrationBlocks.COMB_NEUTRONIUM, new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<BlockItem> COMB_INFINITY = ITEMS.registerSimpleBlockItem(
            ProductiveBeesIntegrationBlocks.COMB_INFINITY, new Item.Properties().rarity(Rarity.EPIC));

    public static final DeferredItem<BlockItem> NEUTRONIUM_COLLECTOR_NEST = ITEMS.registerSimpleBlockItem(
            ProductiveBeesIntegrationBlocks.NEUTRONIUM_COLLECTOR_NEST, new Item.Properties().rarity(Rarity.RARE));

    private ProductiveBeesIntegrationItems() {}
}
