package maxmag_change.spilled.recipe;

import maxmag_change.spilled.Spilled;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.PotionUtil;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.SpecialRecipeSerializer;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

import java.util.Collection;
import java.util.List;

public class SpilledRecipe extends SpecialCraftingRecipe {
    public static final Identifier ID = new Identifier(Spilled.MOD_ID, "spilled");

    public SpilledRecipe(Identifier id, CraftingRecipeCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(RecipeInputInventory inventory, World world) {
        int count = 0;
        int potionCount = 0;
        boolean hasFood = false;
        boolean hasPotion = false;

        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isEmpty()) {
                if (!hasFood && stack.isFood() && PotionUtil.getPotionEffects(stack).isEmpty()) {
                    hasFood = true;
                } else {
                    if (!(stack.getItem() == Items.POTION)) continue;
                    hasPotion = true;
                    potionCount++;
                }

                count++;
            }
        }

        return hasFood && hasPotion && count == potionCount+1;
    }

    @Override
    public ItemStack craft(RecipeInputInventory inventory, DynamicRegistryManager registryManager) {
        ItemStack outputStack = ItemStack.EMPTY;

        DefaultedList<StatusEffectInstance> effectInstances = DefaultedList.of();

        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.getStack(i);

            if (stack.getItem() == Items.POTION){
               effectInstances.addAll(PotionUtil.getPotionEffects(stack));
            }
        }

        for (int i = 0; i < effectInstances.size(); i++) {
            StatusEffectInstance effect = effectInstances.get(i);
            double durationMultiplier = ((double) 1 /effectInstances.size())*0.4;
            StatusEffectInstance newEffect = new StatusEffectInstance(effect.getEffectType(), (int) (effect.getDuration()*durationMultiplier),effect.getAmplifier(),effect.isAmbient(),effect.shouldShowParticles(),effect.shouldShowIcon());

            effectInstances.set(i,newEffect);
        }

        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isEmpty() && stack.isFood() && PotionUtil.getPotionEffects(stack).isEmpty()) {
                outputStack = stack.copy();
                outputStack.setCount(1);
                PotionUtil.setCustomPotionEffects(outputStack,effectInstances);
                i = inventory.size();
            }
        }

        return outputStack;
    }

    @Override
    public DefaultedList<ItemStack> getRemainder(RecipeInputInventory inventory) {
        DefaultedList<ItemStack> remainders = DefaultedList.ofSize(inventory.size(), ItemStack.EMPTY);


        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isEmpty() && stack.getItem() == Items.POTION) {
                remainders.set(i,Items.GLASS_BOTTLE.getDefaultStack());
            }
        }

        return remainders;
    }

    @Override
    public boolean fits(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeSerializer.FIREWORK_ROCKET;
    }

    public static class SpilledRecipeType implements RecipeType<SpilledRecipe> {
        public static final SpilledRecipeType INSTANCE = new SpilledRecipeType();

        private SpilledRecipeType() {
        }
    }

    public static class SpilledRecipeSerializer extends SpecialRecipeSerializer<SpilledRecipe> {
        public SpilledRecipeSerializer() {
            super(SpilledRecipe::new);
        }
    }
}
