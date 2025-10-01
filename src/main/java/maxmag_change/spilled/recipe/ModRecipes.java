package maxmag_change.spilled.recipe;

import maxmag_change.spilled.Spilled;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {
    public static void initialize() {
        Registry.register(
                Registries.RECIPE_TYPE,
                new Identifier(Spilled.MOD_ID, "spilled"),
                SpilledRecipe.SpilledRecipeType.INSTANCE
        );

        Registry.register(
                Registries.RECIPE_SERIALIZER,
                new Identifier(Spilled.MOD_ID, "spilled"),
                new SpilledRecipe.SpilledRecipeSerializer()
        );
    }
}
