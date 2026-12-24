package com.awakeningsuits;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, AwakeningSuits.MODID);

    public static final Supplier<MenuType<BenchMenu>> BENCH =
            MENUS.register("armor_bench", () -> new MenuType<>(BenchMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
