package committee.nova.mods.avaritia_integration.integrations.productivebees;

import committee.nova.mods.avaritia_integration.integrations.productivebees.registry.ProductiveBeesIntegrationBlockEntities;
import committee.nova.mods.avaritia_integration.integrations.productivebees.registry.ProductiveBeesIntegrationBlocks;
import committee.nova.mods.avaritia_integration.integrations.productivebees.registry.ProductiveBeesIntegrationItems;
import committee.nova.mods.avaritia_integration.module.Module;

import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;

public final class ProductiveBeesModule implements Module {

    @Override
    public void init(IEventBus registryBus) {
        ProductiveBeesIntegrationBlocks.BLOCKS.register(registryBus);
        ProductiveBeesIntegrationItems.ITEMS.register(registryBus);
        ProductiveBeesIntegrationBlockEntities.BLOCK_ENTITIES.register(registryBus);
        registryBus.addListener(ProductiveBeesIntegrationBlockEntities::registerCapabilities);
    }

    @Override
    public void collectCreativeTabItems(CreativeModeTab.ItemDisplayParameters parameters,
                                        CreativeModeTab.Output output) {
        ProductiveBeesIntegrationItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
    }
}
