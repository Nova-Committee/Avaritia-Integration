package committee.nova.mods.avaritia_integration.integrations.productivebees.mixin;

import committee.nova.mods.avaritia_integration.integrations.productivebees.RandomSingularityOutput;

import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Every Productive Bees machine output (centrifuges included) goes through addOutput. */
@Pseudo
@Mixin(targets = "cy.jdkdigital.productivelib.common.block.entity.InventoryHandlerHelper$BlockEntityItemStackHandler",
        remap = false)
public abstract class MixinBlockEntityItemStackHandler {

    @ModifyVariable(method = "addOutput(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("HEAD"), argsOnly = true)
    private ItemStack avaritia$rollRandomSingularity(ItemStack stack) {
        return RandomSingularityOutput.resolve(stack);
    }
}
