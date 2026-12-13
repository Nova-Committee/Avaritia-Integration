package committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory;

import net.minecraft.world.item.ItemStack;

import mekanism.common.integration.computer.BaseComputerHelper;
import mekanism.common.integration.computer.ComputerException;
import mekanism.common.integration.computer.ComputerMethodFactory;
import mekanism.common.integration.computer.MethodData;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerIInventorySlotWrapper;
import mekanism.common.integration.computer.annotation.MethodFactory;

@MethodFactory(target = TileEntityMIFactory.class)
@SuppressWarnings("rawtypes")
public final class TileEntityMIFactory$ComputerHandler extends ComputerMethodFactory<TileEntityMIFactory> {

    public TileEntityMIFactory$ComputerHandler() {
        register(MethodData.builder("getEnergyItem", TileEntityMIFactory$ComputerHandler::energySlot$getEnergyItem)
                .returnType(ItemStack.class));
        register(MethodData.builder("isAutoSortEnabled", TileEntityMIFactory$ComputerHandler::isAutoSortEnabled_0)
                .returnType(boolean.class));
        register(MethodData.builder("getEnergyUsage", TileEntityMIFactory$ComputerHandler::getEnergyUsage_0)
                .returnType(long.class));
        register(MethodData.builder("getTicksRequired", TileEntityMIFactory$ComputerHandler::getTicksRequired_0)
                .returnType(int.class));
        register(MethodData.builder("setAutoSort", TileEntityMIFactory$ComputerHandler::setAutoSort_1)
                .requiresPublicSecurity().arguments(new String[] { "enabled" }, new Class<?>[] { boolean.class }));
        register(MethodData.builder("getRecipeProgress", TileEntityMIFactory$ComputerHandler::getRecipeProgress_1)
                .arguments(new String[] { "process" }, new Class<?>[] { int.class }).returnType(int.class));
    }

    public static Object energySlot$getEnergyItem(TileEntityMIFactory subject,
                                                  BaseComputerHelper helper) throws ComputerException {
        return helper.convert(ComputerIInventorySlotWrapper.getStack(subject.energySlot));
    }

    public static Object isAutoSortEnabled_0(TileEntityMIFactory subject,
                                             BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.isSorting());
    }

    public static Object getEnergyUsage_0(TileEntityMIFactory subject,
                                          BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getLastUsage());
    }

    public static Object getTicksRequired_0(TileEntityMIFactory subject,
                                            BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getTicksRequired());
    }

    public static Object setAutoSort_1(TileEntityMIFactory subject,
                                       BaseComputerHelper helper) throws ComputerException {
        subject.setAutoSort(helper.getBoolean(0));
        return helper.voidResult();
    }

    public static Object getRecipeProgress_1(TileEntityMIFactory subject,
                                             BaseComputerHelper helper) throws ComputerException {
        return helper.convert(subject.getRecipeProgress(helper.getInt(0)));
    }
}
