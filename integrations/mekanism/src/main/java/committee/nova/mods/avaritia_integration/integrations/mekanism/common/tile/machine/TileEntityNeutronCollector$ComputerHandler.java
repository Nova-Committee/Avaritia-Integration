package committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.machine;

import net.minecraft.world.item.ItemStack;

import mekanism.api.chemical.ChemicalStack;
import mekanism.common.integration.computer.BaseComputerHelper;
import mekanism.common.integration.computer.ComputerException;
import mekanism.common.integration.computer.ComputerMethodFactory;
import mekanism.common.integration.computer.MethodData;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerChemicalTankWrapper;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerIInventorySlotWrapper;
import mekanism.common.integration.computer.annotation.MethodFactory;

@MethodFactory(target = TileEntityNeutronCollector.class)
public final class TileEntityNeutronCollector$ComputerHandler extends
                                                              ComputerMethodFactory<TileEntityNeutronCollector> {

    public TileEntityNeutronCollector$ComputerHandler() {
        register(MethodData.builder("getInput", TileEntityNeutronCollector$ComputerHandler::gasTank$getInput)
                .returnType(ChemicalStack.class));
        register(MethodData
                .builder("getInputCapacity", TileEntityNeutronCollector$ComputerHandler::gasTank$getInputCapacity)
                .returnType(long.class));
        register(
                MethodData.builder("getInputNeeded", TileEntityNeutronCollector$ComputerHandler::gasTank$getInputNeeded)
                        .returnType(long.class));
        register(MethodData
                .builder("getInputFilledPercentage",
                        TileEntityNeutronCollector$ComputerHandler::gasTank$getInputFilledPercentage)
                .returnType(double.class));
        register(MethodData
                .builder("getInputItem", TileEntityNeutronCollector$ComputerHandler::gasInputSlot$getInputItem)
                .returnType(ItemStack.class));
        register(MethodData.builder("getOutput", TileEntityNeutronCollector$ComputerHandler::outputSlot$getOutput)
                .returnType(ItemStack.class));
        register(MethodData
                .builder("getEnergyItem", TileEntityNeutronCollector$ComputerHandler::energySlot$getEnergyItem)
                .returnType(ItemStack.class));
        register(MethodData.builder("getEnergyUsage", TileEntityNeutronCollector$ComputerHandler::getEnergyUsage_0)
                .returnType(long.class));
    }

    public static Object gasTank$getInput(TileEntityNeutronCollector subject,
                                          BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getStack(subject.gasTank));
    }

    public static Object gasTank$getInputCapacity(TileEntityNeutronCollector subject,
                                                  BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getCapacity(subject.gasTank));
    }

    public static Object gasTank$getInputNeeded(TileEntityNeutronCollector subject,
                                                BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getNeeded(subject.gasTank));
    }

    public static Object gasTank$getInputFilledPercentage(TileEntityNeutronCollector subject,
                                                          BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getFilledPercentage(subject.gasTank));
    }

    public static Object gasInputSlot$getInputItem(TileEntityNeutronCollector subject,
                                                   BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.gasInputSlot));
    }

    public static Object outputSlot$getOutput(TileEntityNeutronCollector subject,
                                              BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.outputSlot));
    }

    public static Object energySlot$getEnergyItem(TileEntityNeutronCollector subject,
                                                  BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.energySlot));
    }

    public static Object getEnergyUsage_0(TileEntityNeutronCollector subject,
                                          BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getActive() ? subject.getEnergyContainer().getEnergyPerTick() : 0L);
    }
}
