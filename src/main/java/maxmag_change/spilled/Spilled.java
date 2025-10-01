package maxmag_change.spilled;

import maxmag_change.spilled.recipe.ModRecipes;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Spilled implements ModInitializer {

    public static final String MOD_ID = "spilled";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModRecipes.initialize();
    }
}
