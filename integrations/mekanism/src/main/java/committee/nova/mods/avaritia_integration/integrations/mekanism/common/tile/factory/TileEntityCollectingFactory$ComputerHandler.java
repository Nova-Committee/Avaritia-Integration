package committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory;

import net.minecraft.world.item.ItemStack;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.common.integration.computer.BaseComputerHelper;
import mekanism.common.integration.computer.ComputerException;
import mekanism.common.integration.computer.ComputerMethodFactory;
import mekanism.common.integration.computer.MethodData;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerChemicalTankWrapper;
import mekanism.common.integration.computer.annotation.MethodFactory;

@MethodFactory(target = TileEntityCollectingFactory.class)
public final class TileEntityCollectingFactory$ComputerHandler extends
                                                               ComputerMethodFactory<TileEntityCollectingFactory> {

    private static final String[] PROCESS_NAMES = { "process" };
    private static final Class<?>[] PROCESS_TYPES = { int.class };

    public TileEntityCollectingFactory$ComputerHandler() {
        register(MethodData.builder("getInput", TileEntityCollectingFactory$ComputerHandler::getInput_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(ChemicalStack.class));
        register(MethodData.builder("getInputCapacity", TileEntityCollectingFactory$ComputerHandler::getInputCapacity_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(long.class));
        register(MethodData.builder("getInputNeeded", TileEntityCollectingFactory$ComputerHandler::getInputNeeded_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(long.class));
        register(MethodData
                .builder("getInputFilledPercentage",
                        TileEntityCollectingFactory$ComputerHandler::getInputFilledPercentage_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(double.class));
        register(MethodData.builder("getOutput", TileEntityCollectingFactory$ComputerHandler::getOutput_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(ItemStack.class));
    }

    public static Object getInput_1(TileEntityCollectingFactory subject,
                                    BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getStack(inputTank(subject, helper.getInt(0))));
    }

    public static Object getInputCapacity_1(TileEntityCollectingFactory subject,
                                            BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getCapacity(inputTank(subject, helper.getInt(0))));
    }

    public static Object getInputNeeded_1(TileEntityCollectingFactory subject,
                                          BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getNeeded(inputTank(subject, helper.getInt(0))));
    }

    public static Object getInputFilledPercentage_1(TileEntityCollectingFactory subject,
                                                    BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerChemicalTankWrapper.getFilledPercentage(inputTank(subject, helper.getInt(0))));
    }

    public static Object getOutput_1(TileEntityCollectingFactory subject,
                                     BaseComputerHelper helper) throws ComputerException {
        int process = helper.getInt(0);
        subject.validateValidProcess(process);
        return helper.convert(subject.outputSlot[process].getStack());
    }

    private static IChemicalTank inputTank(TileEntityCollectingFactory subject, int process) throws ComputerException {
        subject.validateValidProcess(process);
        return subject.inputTank[process];
    }
}
