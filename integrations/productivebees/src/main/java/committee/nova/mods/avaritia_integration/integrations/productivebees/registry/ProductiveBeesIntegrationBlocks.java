package committee.nova.mods.avaritia_integration.integrations.productivebees.registry;

import committee.nova.mods.avaritia_integration.AvaritiaIntegration;
import committee.nova.mods.avaritia_integration.integrations.productivebees.block.NeutroniumCollectorNestBlock;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ProductiveBeesIntegrationBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AvaritiaIntegration.MOD_ID);

    public static final DeferredBlock<Block> COMB_BLAZE_CUBE = registerComb("comb_blaze_cube");
    public static final DeferredBlock<Block> COMB_DIAMOND_LATTICE = registerComb("comb_diamond_lattice");
    public static final DeferredBlock<Block> COMB_CRYSTAL_MATRIX = registerComb("comb_crystal_matrix");
    public static final DeferredBlock<Block> COMB_STAR_FUEL = registerComb("comb_star_fuel");
    public static final DeferredBlock<Block> COMB_NEUTRONIUM = registerComb("comb_neutronium");
    public static final DeferredBlock<Block> COMB_INFINITY = registerComb("comb_infinity");

    public static final DeferredBlock<NeutroniumCollectorNestBlock> NEUTRONIUM_COLLECTOR_NEST = BLOCKS.registerBlock(
            "neutronium_collector_nest", NeutroniumCollectorNestBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEEHIVE));

    private ProductiveBeesIntegrationBlocks() {}

    private static DeferredBlock<Block> registerComb(String id) {
        return BLOCKS.registerSimpleBlock(id, BlockBehaviour.Properties.ofFullCopy(Blocks.HONEYCOMB_BLOCK));
    }
}
