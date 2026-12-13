package committee.nova.mods.avaritia_integration.integrations.mekanism.common;

import committee.nova.mods.avaritia_integration.integrations.mekanism.common.content.blocktype.MekIntegrationFactoryType;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.registries.MekIntegrationBlocks;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.registries.MekIntegrationChemicals;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.registries.MekIntegrationTileEntityTypes;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.tile.factory.TileEntityMIFactory;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.util.MekIntegrationUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ConfigTracker;
import net.neoforged.fml.config.ModConfig;

import mekanism.api.chemical.IChemicalTank;
import mekanism.api.security.IBlockSecurityUtils;
import mekanism.api.security.SecurityMode;
import mekanism.common.config.MekanismConfig;
import mekanism.common.integration.computer.BaseComputerHelper;
import mekanism.common.integration.computer.BoundMethodHolder;
import mekanism.common.integration.computer.ComputerException;
import mekanism.common.integration.computer.FactoryRegistry;
import mekanism.common.inventory.slot.BasicInventorySlot;
import mekanism.common.tier.FactoryTier;
import mekanism.common.tile.base.TileEntityMekanism;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.doCallRealMethod;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;

class MachineComputerTest {

    private static final ConfigTracker SERVER_CONFIG = new ConfigTracker();

    @BeforeAll
    static void loadComputerRegistries() {
        SERVER_CONFIG.registerConfig(ModConfig.Type.SERVER, MekanismConfig.general.getConfigSpec(),
                ModList.get().getModContainerById("mekanism").orElseThrow());
        SERVER_CONFIG.loadDefaultServerConfigs();
        FactoryRegistry.load();
    }

    @AfterAll
    static void unloadConfig() {
        SERVER_CONFIG.unloadConfigs(ModConfig.Type.SERVER);
    }

    @Test
    void compressorReportsLiveSlotsAndInheritedProgress() throws ComputerException {
        var tile = MekIntegrationTileEntityTypes.SINGULARITY_COMPRESSOR.get().create(BlockPos.ZERO,
                MekIntegrationBlocks.SINGULARITY_COMPRESSOR.get().defaultBlockState());
        var methods = new Methods(tile);
        assertSlots(tile, methods, "getInput");
        assertEquals(tile.getOperatingTicks(), methods.call("getRecipeProgress"));
        assertEquals(tile.getTicksRequired(), methods.call("getTicksRequired"));
        tile.setLevel(mock(Level.class));
        assertEquals(0L, methods.call("getEnergyUsage"));
        tile.setActive(true);
        assertEquals(tile.getEnergyContainer().getEnergyPerTick(), methods.call("getEnergyUsage"));
    }

    @Test
    void collectorReportsLiveSlotsChemicalAndInheritedProgress() throws ComputerException {
        var tile = MekIntegrationTileEntityTypes.NEUTRON_COLLECTOR.get().create(BlockPos.ZERO,
                MekIntegrationBlocks.NEUTRON_COLLECTOR.get().defaultBlockState());
        var methods = new Methods(tile);
        assertSlots(tile, methods, "getInputItem");
        assertTank(tile.gasTank, methods);
        assertEquals(tile.getOperatingTicks(), methods.call("getRecipeProgress"));
        assertEquals(tile.getTicksRequired(), methods.call("getTicksRequired"));
        tile.setLevel(mock(Level.class));
        assertEquals(0L, methods.call("getEnergyUsage"));
        tile.setActive(true);
        assertEquals(tile.getEnergyContainer().getEnergyPerTick(), methods.call("getEnergyUsage"));
    }

    private static void assertSlots(TileEntityMekanism tile, Methods methods,
                                    String inputName) throws ComputerException {
        int slot = 0;
        for (String name : new String[] { inputName, "getOutput", "getEnergyItem" }) {
            setItem(tile, slot, slot + 1);
            assertEquals(item(slot + 1), methods.call(name));
            slot++;
        }
    }

    private static void setItem(TileEntityMekanism tile, int slot, int count) {
        ((BasicInventorySlot) tile.getInventorySlots(null).get(slot))
                .setStackUnchecked(new ItemStack(Items.DIAMOND, count));
    }

    private static Map<String, Object> item(int count) {
        return Map.of("name", "minecraft:diamond", "count", count);
    }

    private static void assertTank(IChemicalTank tank, Methods methods, Object... process) throws ComputerException {
        tank.setStackUnchecked(MekIntegrationChemicals.neutron(127));
        assertEquals(Map.of("name", "avaritia_integration:neutron", "amount", 127L), methods.call("getInput", process));
        assertEquals(tank.getCapacity(), methods.call("getInputCapacity", process));
        assertEquals(tank.getCapacity() - 127, methods.call("getInputNeeded", process));
        assertEquals(127D / tank.getCapacity(), methods.call("getInputFilledPercentage", process));
    }

    static Stream<Arguments> factories() {
        return Arrays.stream(MekIntegrationUtils.getFactoryTier()).flatMap(
                tier -> Arrays.stream(MekIntegrationFactoryType.values()).map(type -> Arguments.of(tier, type)));
    }

    private static TileEntityMIFactory<?> factory(FactoryTier tier, MekIntegrationFactoryType type) {
        var block = MekIntegrationBlocks.getMekIntegrationFactory(tier, type).get();
        return MekIntegrationTileEntityTypes.getFactoryTile(tier, type).get().create(BlockPos.ZERO,
                block.defaultBlockState());
    }

    @ParameterizedTest
    @MethodSource("factories")
    void factoryBindsSlotsProgressAndValidatesIndices(FactoryTier tier, MekIntegrationFactoryType type)
                                                                                                        throws ComputerException {
        var tile = factory(tier, type);
        var methods = new Methods(tile);
        int process = tier.processes - 1;
        tile.progress[process] = 19;
        assertEquals(19, methods.call("getRecipeProgress", process));
        assertEquals(tile.getTicksRequired(), methods.call("getTicksRequired"));
        assertEquals(tile.getLastUsage(), methods.call("getEnergyUsage"));
        setItem(tile, tile.getInventorySlots(null).size() - 1, 1);
        assertEquals(item(1), methods.call("getEnergyItem"));
        if (type == MekIntegrationFactoryType.NEUTRON_COLLECTING) {
            assertTank(tile.getChemicalTanks(null).get(process), methods, process);
            setItem(tile, process, 4);
            assertIndexRejected(methods, tier.processes, "getInputCapacity", "getInputNeeded",
                    "getInputFilledPercentage");
        } else {
            setItem(tile, process * 2, 3);
            setItem(tile, process * 2 + 1, 4);
            assertEquals(item(3), methods.call("getInput", process));
        }
        assertEquals(item(4), methods.call("getOutput", process));
        assertIndexRejected(methods, tier.processes, "getRecipeProgress", "getInput", "getOutput");
    }

    private static void assertIndexRejected(Methods methods, int processes, String... names) {
        for (String name : names) {
            assertThrows(ComputerException.class, () -> methods.call(name, -1), name);
            assertThrows(ComputerException.class, () -> methods.call(name, processes), name);
        }
    }

    @Test
    void autoSortRequiresPublicSecurity() throws ComputerException {
        var tile = factory(FactoryTier.BASIC, MekIntegrationFactoryType.SINGULARITY_COMPRESSING);
        Level level = mock(Level.class);
        doCallRealMethod().when(level).getCapability(IBlockSecurityUtils.INSTANCE.securityCapability(),
                tile.getBlockPos(), tile.getBlockState(), tile, null);
        tile.setLevel(level);
        var methods = new Methods(tile);
        methods.call("setAutoSort", true);
        assertEquals(true, methods.call("isAutoSortEnabled"));
        for (var mode : new SecurityMode[] { SecurityMode.PRIVATE, SecurityMode.TRUSTED }) {
            tile.getSecurity().setMode(mode);
            assertThrows(ComputerException.class, () -> methods.call("setAutoSort", false));
            assertEquals(true, methods.call("isAutoSortEnabled"));
        }
    }

    private static final class Methods extends BoundMethodHolder {

        Methods(TileEntityMekanism tile) {
            tile.getComputerMethods(this);
        }

        Object call(String name, Object... args) throws ComputerException {
            var method = methods.get(name).stream().filter(m -> m.argumentNames().length == args.length)
                    .findFirst().orElseThrow(() -> new AssertionError("Missing method " + name));
            var helper = mock(BaseComputerHelper.class, CALLS_REAL_METHODS);
            if (args.length == 1 && args[0] instanceof Integer process) {
                doReturn(process).when(helper).getInt(0);
            } else if (args.length == 1 && args[0] instanceof Boolean enabled) {
                doReturn(enabled).when(helper).getBoolean(0);
            }
            return method.call(helper);
        }
    }
}
