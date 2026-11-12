package io.github.bizcub.itemPull.platform;

import io.github.bizcub.itemPull.ItemPull;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(ItemPull.MOD_ID)
public class Forge {

    public Forge(FMLJavaModLoadingContext context) {
        ItemPull.init(ModList.isLoaded("simple_config_lib"));

        if (FMLEnvironment.dist.isClient()) {
            ForgeClient.init(context);
        }
    }
}
