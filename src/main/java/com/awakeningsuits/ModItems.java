package com.awakeningsuits;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

    // Item.Properties are built INSIDE the lambda so they only exist while the game is registering items.
    private static Supplier<Item> armor(String name, ArmorMaterial material, ArmorType type) {
        return ITEMS.register(name, id -> new Item(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .humanoidArmor(material, type)));
    }

    /** set id -> [helmet, chestplate, leggings, boots] */
    public static final Map<String, List<Supplier<Item>>> PIECES = new LinkedHashMap<>();

    static {
        for (String id : ArmorSets.SETS.keySet()) {
            ArmorMaterial m = ModArmorMaterials.MATERIALS.get(id);
            PIECES.put(id, List.of(
                    armor(id + "_suit_helmet", m, ArmorType.HELMET),
                    armor(id + "_suit_chestplate", m, ArmorType.CHESTPLATE),
                    armor(id + "_suit_leggings", m, ArmorType.LEGGINGS),
                    armor(id + "_suit_boots", m, ArmorType.BOOTS)));
        }
    }

    public static final Supplier<CreativeModeTab> SUITS_TAB = TABS.register("suits", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + AwakeningSuits.MODID))
                    .icon(() -> new ItemStack(ModBlocks.BENCH_ITEM.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModBlocks.BENCH_ITEM.get());
                        for (var box : ModBlocks.BOX_ITEMS.values()) output.accept(box.get());
                        for (List<Supplier<Item>> set : PIECES.values())
                            for (Supplier<Item> piece : set) output.accept(piece.get());
                    })
                    .build());
}
