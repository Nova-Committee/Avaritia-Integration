package committee.nova.mods.avaritia_integration.integrations.mekanism.common.recipe;

import committee.nova.mods.avaritia.api.common.crafting.ICompressorRecipe;
import committee.nova.mods.avaritia.init.registry.ModRecipeTypes;
import committee.nova.mods.avaritia_integration.AvaritiaIntegration;
import committee.nova.mods.avaritia_integration.integrations.mekanism.api.recipes.basic.BasicMekCompressorRecipe;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/** Exposes Re-Avaritia compressor recipes through Mekanism's regular recipe cache. */
public final class ReAvaritiaCompressorRecipes {

    private ReAvaritiaCompressorRecipes() {}

    public static List<RecipeHolder<ItemStackToItemStackRecipe>> merge(RecipeManager manager,
                                                                       @Nullable RegistryAccess registries,
                                                                       List<RecipeHolder<ItemStackToItemStackRecipe>> nativeRecipes) {
        List<RecipeHolder<ItemStackToItemStackRecipe>> imported = new ArrayList<>();
        for (RecipeHolder<ICompressorRecipe> source : manager
                .getAllRecipesFor(ModRecipeTypes.COMPRESSOR_RECIPE.get())) {
            ICompressorRecipe recipe = source.value();
            try {
                ResourceLocation id = derivedId(source.id());
                if (manager.byKey(id).isPresent()) {
                    AvaritiaIntegration.LOGGER.error(
                            "Skipping Re-Avaritia compressor recipe {} because derived ID {} is already registered",
                            source.id(), id);
                    continue;
                }
                Ingredient ingredient = recipe.getInput();
                int count = recipe.getInputCount();
                // Re-Avaritia's compressor recipe keeps a fixed result, even before a client level is available.
                ItemStack output = recipe.getResultItem(registries == null ? RegistryAccess.EMPTY : registries);
                if (ingredient == null || ingredient.isEmpty() || count < 1 || output == null || output.isEmpty()) {
                    AvaritiaIntegration.LOGGER.error(
                            "Invalid Re-Avaritia compressor recipe {}: empty input or output, or nonpositive input count",
                            source.id());
                    continue;
                }
                ItemStackIngredient input = IngredientCreatorAccess.item().from(ingredient, count);
                imported.add(new RecipeHolder<>(id, new ImportedRecipe(input, output)));
            } catch (RuntimeException exception) {
                AvaritiaIntegration.LOGGER.error("Cannot import Re-Avaritia compressor recipe {}", source.id(),
                        exception);
            }
        }
        if (imported.isEmpty()) {
            return nativeRecipes;
        }
        List<RecipeHolder<ItemStackToItemStackRecipe>> recipes = new ArrayList<>(
                nativeRecipes.size() + imported.size());
        for (RecipeHolder<ItemStackToItemStackRecipe> nativeRecipe : nativeRecipes) {
            if (imported.stream().noneMatch(recipe -> equivalent(recipe.value(), nativeRecipe.value()))) {
                recipes.add(nativeRecipe);
            }
        }
        recipes.addAll(imported);
        return recipes;
    }

    private static ResourceLocation derivedId(ResourceLocation source) {
        return ResourceLocation.fromNamespaceAndPath(AvaritiaIntegration.MOD_ID,
                "compat/" + source.getNamespace() + "/" + source.getPath());
    }

    private static boolean equivalent(ItemStackToItemStackRecipe first, ItemStackToItemStackRecipe second) {
        if (!(second instanceof BasicMekCompressorRecipe) || !first.getInput().equals(second.getInput())) {
            return false;
        }
        List<ItemStack> firstOutputs = first.getOutputDefinition();
        List<ItemStack> secondOutputs = second.getOutputDefinition();
        return firstOutputs.size() == 1 && secondOutputs.size() == 1 &&
                ItemStack.matches(firstOutputs.getFirst(), secondOutputs.getFirst());
    }

    static final class ImportedRecipe extends BasicMekCompressorRecipe {

        private ImportedRecipe(ItemStackIngredient input, ItemStack output) {
            super(input, output);
        }
    }
}
