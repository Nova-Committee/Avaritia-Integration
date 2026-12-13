package committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.machine;

import net.minecraft.world.item.ItemStack;

import mekanism.common.integration.computer.BaseComputerHelper;
import mekanism.common.integration.computer.ComputerException;
import mekanism.common.integration.computer.ComputerMethodFactory;
import mekanism.common.integration.computer.MethodData;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerIInventorySlotWrapper;
import mekanism.common.integration.computer.annotation.MethodFactory;

@MethodFactory(target = TileEntitySingularityCompressor.class)
public final class TileEntitySingularityCompressor$ComputerHandler extends
                                                                   ComputerMethodFactory<TileEntitySingularityCompressor> {

    public TileEntitySingularityCompressor$ComputerHandler() {
        register(MethodData.builder("getInput", TileEntitySingularityCompressor$ComputerHandler::inputSlot$getInput)
                .returnType(ItemStack.class));
        register(MethodData.builder("getOutput", TileEntitySingularityCompressor$ComputerHandler::outputSlot$getOutput)
                .returnType(ItemStack.class));
        register(MethodData
                .builder("getEnergyItem", TileEntitySingularityCompressor$ComputerHandler::energySlot$getEnergyItem)
                .returnType(ItemStack.class));
        register(MethodData.builder("getEnergyUsage", TileEntitySingularityCompressor$ComputerHandler::getEnergyUsage_0)
                .returnType(long.class));
    }

    public static Object inputSlot$getInput(TileEntitySingularityCompressor subject,
                                            BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.inputSlot));
    }

    public static Object outputSlot$getOutput(TileEntitySingularityCompressor subject,
                                              BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.outputSlot));
    }

    public static Object energySlot$getEnergyItem(TileEntitySingularityCompressor subject,
                                                  BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.energySlot));
    }

    public static Object getEnergyUsage_0(TileEntitySingularityCompressor subject,
                                          BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getActive() ? subject.getEnergyContainer().getEnergyPerTick() : 0L);
    }
}
