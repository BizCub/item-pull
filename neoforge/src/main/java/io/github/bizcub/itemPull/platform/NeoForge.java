package io.github.bizcub.itemPull.platform;

import io.github.bizcub.itemPull.ItemPull;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;

@Mod(ItemPull.MOD_ID)
public class NeoForge {

    public NeoForge() {
        ItemPull.init(ModList.get().isLoaded("simple_config_lib"));
    }
}
