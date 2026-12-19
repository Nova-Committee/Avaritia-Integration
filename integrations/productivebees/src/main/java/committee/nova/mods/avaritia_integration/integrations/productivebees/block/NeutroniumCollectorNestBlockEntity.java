package committee.nova.mods.avaritia_integration.integrations.productivebees.block;

import committee.nova.mods.avaritia_integration.integrations.productivebees.registry.ProductiveBeesIntegrationBlockEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import cy.jdkdigital.productivebees.common.block.entity.AdvancedBeehiveBlockEntity;
import cy.jdkdigital.productivebees.common.entity.bee.ConfigurableBee;
import cy.jdkdigital.productivelib.common.block.entity.InventoryHandlerHelper;

/**
 * An advanced beehive that only houses Neutronium Bees and, like an Avaritia neutron collector,
 * slowly produces neutron piles: one pile every {@link #TICKS_PER_PILE} ticks per bee inside.
 */
public class NeutroniumCollectorNestBlockEntity extends AdvancedBeehiveBlockEntity {

    public static final ResourceLocation NEUTRONIUM_BEE = ResourceLocation.fromNamespaceAndPath(
            "avaritia_integration", "avaritia_neutronium");
    private static final ResourceLocation NEUTRON_PILE = ResourceLocation.fromNamespaceAndPath("avaritia", "neutron_pile");
    /** 6 minutes per bee. */
    public static final int TICKS_PER_PILE = 7200;
    private static final String PROGRESS_KEY = "avaritia_neutron_progress";

    private int neutronProgress;

    public NeutroniumCollectorNestBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public BlockEntityType<?> getType() {
        return ProductiveBeesIntegrationBlockEntities.NEUTRONIUM_COLLECTOR_NEST.get();
    }

    @Override
    public boolean acceptsBee(Bee bee) {
        return bee instanceof ConfigurableBee configurable
                && NEUTRONIUM_BEE.equals(configurable.getBeeType())
                && super.acceptsBee(bee);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, NeutroniumCollectorNestBlockEntity nest) {
        AdvancedBeehiveBlockEntity.tick(level, pos, state, nest);
        nest.collectNeutrons();
    }

    private void collectNeutrons() {
        int bees = getOccupantCount();
        if (bees <= 0) {
            return;
        }
        neutronProgress += bees;
        if (neutronProgress < TICKS_PER_PILE) {
            return;
        }
        if (inventoryHandler instanceof InventoryHandlerHelper.BlockEntityItemStackHandler handler) {
            ItemStack leftover = handler.addOutput(new ItemStack(BuiltInRegistries.ITEM.get(NEUTRON_PILE)));
            if (!leftover.isEmpty()) {
                // output is full: hold the progress until there is room again
                neutronProgress = TICKS_PER_PILE;
                return;
            }
        }
        neutronProgress -= TICKS_PER_PILE;
        setChanged();
    }

    @Override
    public void savePacketNBT(CompoundTag tag, HolderLookup.Provider provider) {
        super.savePacketNBT(tag, provider);
        tag.putInt(PROGRESS_KEY, neutronProgress);
    }

    @Override
    public void loadPacketNBT(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadPacketNBT(tag, provider);
        neutronProgress = tag.getInt(PROGRESS_KEY);
    }
}
