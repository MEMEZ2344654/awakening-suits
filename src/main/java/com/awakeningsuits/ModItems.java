package com.awakeningsuits;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AwakeningSuits.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AwakeningSuits.MODID);

    // The Item.Properties are built INSIDE the lambda so they are only created when the game
    // is actually registering items (registries are unfrozen then). Building them earlier,
    // in a static field initializer, crashes with "Registry is already frozen".
    private static Supplier<Item> armor(String name, ArmorMaterial material, ArmorType type) {
        return ITEMS.register(name, id -> new Item(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .humanoidArmor(material, type)));
    }

    // ---- Spider suit ----
    public static final Supplier<Item> SPIDER_HELMET     = armor("spider_helmet",     ModArmorMaterials.SPIDER, ArmorType.HELMET);
    public static final Supplier<Item> SPIDER_CHESTPLATE = armor("spider_chestplate", ModArmorMaterials.SPIDER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SPIDER_LEGGINGS   = armor("spider_leggings",   ModArmorMaterials.SPIDER, ArmorType.LEGGINGS);
    public static final Supplier<Item> SPIDER_BOOTS      = armor("spider_boots",      ModArmorMaterials.SPIDER, ArmorType.BOOTS);

    // ---- Star suit ----
    public static final Supplier<Item> STAR_HELMET     = armor("star_helmet",     ModArmorMaterials.STAR, ArmorType.HELMET);
    public static final Supplier<Item> STAR_CHESTPLATE = armor("star_chestplate", ModArmorMaterials.STAR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> STAR_LEGGINGS   = armor("star_leggings",   ModArmorMaterials.STAR, ArmorType.LEGGINGS);
    public static final Supplier<Item> STAR_BOOTS      = armor("star_boots",      ModArmorMaterials.STAR, ArmorType.BOOTS);

    public static final Supplier<CreativeModeTab> SUITS_TAB = TABS.register("suits", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + AwakeningSuits.MODID))
                    .icon(() -> new ItemStack(STAR_HELMET.get()))
                    .displayItems((params, output) -> {
                        output.accept(SPIDER_HELMET.get());
                        output.accept(SPIDER_CHESTPLATE.get());
                        output.accept(SPIDER_LEGGINGS.get());
                        output.accept(SPIDER_BOOTS.get());
                        output.accept(STAR_HELMET.get());
                        output.accept(STAR_CHESTPLATE.get());
                        output.accept(STAR_LEGGINGS.get());
                        output.accept(STAR_BOOTS.get());
                    })
                    .build());
}
