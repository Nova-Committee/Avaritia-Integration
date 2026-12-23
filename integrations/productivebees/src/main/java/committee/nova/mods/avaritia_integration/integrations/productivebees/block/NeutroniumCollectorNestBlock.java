package committee.nova.mods.avaritia_integration.integrations.productivebees.block;

import committee.nova.mods.avaritia_integration.integrations.productivebees.registry.ProductiveBeesIntegrationBlockEntities;

import com.mojang.serialization.MapCodec;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

import cy.jdkdigital.productivebees.common.block.AdvancedBeehive;

/** Productive Bees advanced beehive behaviour, with its own block entity and ticker. */
public class NeutroniumCollectorNestBlock extends AdvancedBeehive {

    public static final MapCodec<NeutroniumCollectorNestBlock> CODEC = simpleCodec(NeutroniumCollectorNestBlock::new);

    public NeutroniumCollectorNestBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable(getDescriptionId() + ".desc").withStyle(ChatFormatting.GRAY));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new NeutroniumCollectorNestBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) {
            return null;
        }
        return createTickerHelper(type, ProductiveBeesIntegrationBlockEntities.NEUTRONIUM_COLLECTOR_NEST.get(),
                NeutroniumCollectorNestBlockEntity::tick);
    }
}
