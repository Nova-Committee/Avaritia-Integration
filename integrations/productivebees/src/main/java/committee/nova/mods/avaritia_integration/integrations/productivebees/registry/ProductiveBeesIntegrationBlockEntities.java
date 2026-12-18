package committee.nova.mods.avaritia_integration.integrations.productivebees.registry;

import committee.nova.mods.avaritia_integration.AvaritiaIntegration;
import committee.nova.mods.avaritia_integration.integrations.productivebees.block.NeutroniumCollectorNestBlockEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ProductiveBeesIntegrationBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, AvaritiaIntegration.MOD_ID);

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NeutroniumCollectorNestBlockEntity>>
            NEUTRONIUM_COLLECTOR_NEST = BLOCK_ENTITIES.register("neutronium_collector_nest",
            () -> BlockEntityType.Builder.of(NeutroniumCollectorNestBlockEntity::new,
                    ProductiveBeesIntegrationBlocks.NEUTRONIUM_COLLECTOR_NEST.get()).build(null));

    private ProductiveBeesIntegrationBlockEntities() {}

    /** Hoppers and pipes reach the hive's output slots, as with Productive Bees' own hives. */
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, NEUTRONIUM_COLLECTOR_NEST.get(),
                (nest, side) -> nest.getItemHandler());
    }
}
