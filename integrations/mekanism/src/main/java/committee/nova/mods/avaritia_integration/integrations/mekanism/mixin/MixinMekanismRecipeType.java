package committee.nova.mods.avaritia_integration.integrations.mekanism.mixin;

import committee.nova.mods.avaritia_integration.integrations.mekanism.common.recipe.MekIntegrationRecipeType;
import committee.nova.mods.avaritia_integration.integrations.mekanism.common.recipe.ReAvaritiaCompressorRecipes;

import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.common.recipe.MekanismRecipeType;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = MekanismRecipeType.class, remap = false)
public abstract class MixinMekanismRecipeType {

    @Inject(method = "getRecipesUncached", at = @At("RETURN"), cancellable = true)
    private void avaritia$addCompressorRecipes(RecipeManager recipeManager, @Nullable RegistryAccess registryAccess,
                                               CallbackInfoReturnable<List<RecipeHolder<ItemStackToItemStackRecipe>>> cir) {
        var type = MekIntegrationRecipeType.MEK_COMPRESSING;
        if (type != null && (Object) this == type.getRecipeType()) {
            cir.setReturnValue(ReAvaritiaCompressorRecipes.merge(recipeManager, registryAccess, cir.getReturnValue()));
        }
    }
}
