package committee.nova.mods.avaritia_integration.integrations.productivebees;

import committee.nova.mods.avaritia_integration.api.load.IntegrationDataPackRegistrar;
import committee.nova.mods.avaritia_integration.api.load.IntegrationRule;
import committee.nova.mods.avaritia_integration.api.load.IntegrationRuntime;
import committee.nova.mods.avaritia_integration.module.ModModule;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(AIProductiveBeesIntegrationMod.MOD_ID)
public final class AIProductiveBeesIntegrationMod implements ModModule {

    public static final String MOD_ID = "avaritia_integration_productivebees";
    public static final String DEPENDENCY_MOD_ID = "productivebees";

    public AIProductiveBeesIntegrationMod(IEventBus bus) {
        IntegrationDataPackRegistrar.register(bus, MOD_ID, "Avaritia Integration Productive Bees Data");
        if (IntegrationRuntime.shouldLoad(MOD_ID, this)) {
            IntegrationRuntime.load(MOD_ID, bus, new ProductiveBeesModule());
        }
    }

    @Override
    public IntegrationRule defaultLoadRule() {
        return ModModule.rule(ModModule.dependency(DEPENDENCY_MOD_ID));
    }
}
