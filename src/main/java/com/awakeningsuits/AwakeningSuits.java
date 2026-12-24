package com.awakeningsuits;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(AwakeningSuits.MODID)
public class AwakeningSuits {
    public static final String MODID = "awakening_suits";

    public AwakeningSuits(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModItems.TABS.register(modEventBus);
        modEventBus.addListener(ModPacks::addPacks);
    }
}
