package committee.nova.mods.avaritia_integration.integrations.mekanism.common.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.TriPredicate;

import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Predicate;

/** Resolves overlapping inputs in favor of the original recipe for the same output. */
final class CompressorInputRecipeCache extends SingleItem<ItemStackToItemStackRecipe> {

    private List<ItemStackToItemStackRecipe> recipes = List.of();
    private List<ItemStackToItemStackRecipe> importedRecipes = List.of();

    CompressorInputRecipeCache(MekanismRecipeType<?, ItemStackToItemStackRecipe, ?> type) {
        super(type, ItemStackToItemStackRecipe::getInput);
    }

    @Override
    protected void initCache(List<RecipeHolder<ItemStackToItemStackRecipe>> recipes) {
        super.initCache(recipes);
        this.recipes = recipes.stream().map(RecipeHolder::value).toList();
        importedRecipes = this.recipes.stream()
                .filter(ReAvaritiaCompressorRecipes.ImportedRecipe.class::isInstance)
                .toList();
    }

    @Override
    public void clear() {
        super.clear();
        recipes = List.of();
        importedRecipes = List.of();
    }

    @Override
    public @Nullable ItemStackToItemStackRecipe findFirstRecipe(@Nullable Level world, ItemStack input) {
        return resolveProcessingRecipe(input, super.findFirstRecipe(world, input));
    }

    @Nullable
    ItemStackToItemStackRecipe resolveProcessingRecipe(ItemStack input, @Nullable ItemStackToItemStackRecipe match) {
        ItemStackToItemStackRecipe preferred = preferImported(input, match,
                recipe -> recipe.getInput().testType(input));
        if (preferred == null || preferred.test(input)) {
            return preferred;
        }
        // The original recipe owns this input/output pair even before enough input has accumulated.
        for (ItemStackToItemStackRecipe candidate : recipes) {
            if (candidate != match && candidate.test(input)) {
                ItemStackToItemStackRecipe replacement = preferImported(input, candidate,
                        recipe -> recipe.getInput().testType(input));
                if (replacement != null && replacement.test(input)) {
                    return replacement;
                }
            }
        }
        return null;
    }

    @Override
    public @Nullable ItemStackToItemStackRecipe findTypeBasedRecipe(@Nullable Level world, ItemStack input) {
        return preferImported(input, super.findTypeBasedRecipe(world, input),
                recipe -> recipe.getInput().testType(input));
    }

    @Override
    public <DATA> @Nullable ItemStackToItemStackRecipe findTypeBasedRecipe(@Nullable Level world, ItemStack input,
                                                                           DATA data,
                                                                           TriPredicate<ItemStackToItemStackRecipe, ItemStack, DATA> matchCriteria) {
        return preferImported(input, super.findTypeBasedRecipe(world, input, data, matchCriteria),
                recipe -> recipe.getInput().testType(input) && matchCriteria.test(recipe, input, data));
    }

    private @Nullable ItemStackToItemStackRecipe preferImported(ItemStack input,
                                                                @Nullable ItemStackToItemStackRecipe match,
                                                                Predicate<ItemStackToItemStackRecipe> validInput) {
        if (match == null || match instanceof ReAvaritiaCompressorRecipes.ImportedRecipe) {
            return match;
        }
        ItemStack output = match.getOutput(input);
        for (ItemStackToItemStackRecipe recipe : importedRecipes) {
            if (validInput.test(recipe) && ItemStack.isSameItemSameComponents(output, recipe.getOutput(input))) {
                return recipe;
            }
        }
        return match;
    }
}
