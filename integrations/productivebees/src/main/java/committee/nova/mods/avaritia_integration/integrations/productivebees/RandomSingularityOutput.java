package committee.nova.mods.avaritia_integration.integrations.productivebees;

import committee.nova.mods.avaritia.core.singularity.Singularity;
import committee.nova.mods.avaritia.core.singularity.SingularityReloadListener;
import committee.nova.mods.avaritia.init.registry.ModDataComponents;
import committee.nova.mods.avaritia.init.registry.ModItems;
import committee.nova.mods.avaritia.util.SingularityUtils;

import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * A singularity without a singularity id is a placeholder for "any registered singularity".
 * Productive Bees machines can only output fixed items, so the placeholder is rolled into a
 * random enabled singularity at the moment it is inserted into the output slots.
 */
public final class RandomSingularityOutput {

    private RandomSingularityOutput() {}

    public static ItemStack resolve(ItemStack stack) {
        if (stack.isEmpty() || !stack.is(ModItems.singularity.get())
                || stack.has(ModDataComponents.SINGULARITY_ID.get())) {
            return stack;
        }
        List<Singularity> pool = SingularityReloadListener.INSTANCE.getAllSingularities().values().stream()
                .filter(Singularity::isEnabled)
                .toList();
        if (pool.isEmpty()) {
            return ItemStack.EMPTY;
        }
        Singularity picked = pool.get(ThreadLocalRandom.current().nextInt(pool.size()));
        return SingularityUtils.getItemForSingularity(picked).copyWithCount(stack.getCount());
    }
}
