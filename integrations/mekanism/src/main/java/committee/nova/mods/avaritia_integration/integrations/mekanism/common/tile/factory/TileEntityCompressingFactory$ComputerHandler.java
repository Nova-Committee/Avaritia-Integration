package committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory;

import net.minecraft.world.item.ItemStack;

import mekanism.common.integration.computer.BaseComputerHelper;
import mekanism.common.integration.computer.ComputerException;
import mekanism.common.integration.computer.ComputerMethodFactory;
import mekanism.common.integration.computer.MethodData;
import mekanism.common.integration.computer.annotation.MethodFactory;

@MethodFactory(target = TileEntityCompressingFactory.class)
public final class TileEntityCompressingFactory$ComputerHandler extends
                                                                ComputerMethodFactory<TileEntityCompressingFactory> {

    private static final String[] PROCESS_NAMES = { "process" };
    private static final Class<?>[] PROCESS_TYPES = { int.class };

    public TileEntityCompressingFactory$ComputerHandler() {
        register(MethodData.builder("getInput", TileEntityCompressingFactory$ComputerHandler::getInput_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(ItemStack.class));
        register(MethodData.builder("getOutput", TileEntityCompressingFactory$ComputerHandler::getOutput_1)
                .arguments(PROCESS_NAMES, PROCESS_TYPES).returnType(ItemStack.class));
    }

    public static Object getInput_1(TileEntityCompressingFactory subject,
                                    BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getInput(helper.getInt(0)));
    }

    public static Object getOutput_1(TileEntityCompressingFactory subject,
                                     BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getOutput(helper.getInt(0)));
    }
}
