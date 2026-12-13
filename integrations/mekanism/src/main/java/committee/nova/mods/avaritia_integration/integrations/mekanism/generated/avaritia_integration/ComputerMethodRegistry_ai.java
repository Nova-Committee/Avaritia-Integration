package committee.nova.mods.avaritia_integration.integrations.mekanism.generated.avaritia_integration;

import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityCollectingFactory;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityCollectingFactory$ComputerHandler;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityCompressingFactory;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityCompressingFactory$ComputerHandler;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityMIFactory;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityMIFactory$ComputerHandler;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.machine.TileEntityNeutronCollector;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.machine.TileEntityNeutronCollector$ComputerHandler;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.machine.TileEntitySingularityCompressor;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.machine.TileEntitySingularityCompressor$ComputerHandler;

import mekanism.common.integration.computer.FactoryRegistry;
import mekanism.common.integration.computer.IComputerMethodRegistry;
import mekanism.common.tile.base.CapabilityTileEntity;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.base.TileEntityUpdateable;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import mekanism.common.tile.prefab.TileEntityRecipeMachine;

public final class ComputerMethodRegistry_ai implements IComputerMethodRegistry {

    @Override
    public void register() {
        Class<?>[] machineParents = { TileEntityUpdateable.class, CapabilityTileEntity.class, TileEntityMekanism.class,
                TileEntityConfigurableMachine.class, TileEntityRecipeMachine.class, TileEntityProgressMachine.class };
        FactoryRegistry.register(TileEntityNeutronCollector.class, TileEntityNeutronCollector$ComputerHandler::new,
                machineParents);
        FactoryRegistry.register(TileEntitySingularityCompressor.class,
                TileEntitySingularityCompressor$ComputerHandler::new, machineParents);

        FactoryRegistry.register(TileEntityMIFactory.class, TileEntityMIFactory$ComputerHandler::new,
                TileEntityUpdateable.class, CapabilityTileEntity.class, TileEntityMekanism.class,
                TileEntityConfigurableMachine.class);
        Class<?>[] factoryParents = { TileEntityUpdateable.class, CapabilityTileEntity.class, TileEntityMekanism.class,
                TileEntityConfigurableMachine.class, TileEntityMIFactory.class };
        FactoryRegistry.register(TileEntityCollectingFactory.class, TileEntityCollectingFactory$ComputerHandler::new,
                factoryParents);
        FactoryRegistry.register(TileEntityCompressingFactory.class, TileEntityCompressingFactory$ComputerHandler::new,
                factoryParents);
    }
}
