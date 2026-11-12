package io.github.bizcub.itemPull.platform;

import io.github.bizcub.itemPull.ItemPull;
import io.github.bizcub.itemPull.config.ConfigHelperClient;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class Fabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ItemPull.init(FabricLoader.getInstance().isModLoaded("simple_config_lib"));
    }

    public static class ModMenu implements ModMenuApi {

        @Override
        public ConfigScreenFactory<?> getModConfigScreenFactory() {
            return ConfigHelperClient::getScreen;
        }
    }
}
