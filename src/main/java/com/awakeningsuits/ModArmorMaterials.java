package com.awakeningsuits;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public class ModArmorMaterials {

    private static ResourceKey<EquipmentAsset> asset(String name) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(AwakeningSuits.MODID, name));
    }

    private static Map<ArmorType, Integer> defense(int boots, int leggings, int chest, int helmet, int body) {
        EnumMap<ArmorType, Integer> map = new EnumMap<>(ArmorType.class);
        map.put(ArmorType.BOOTS, boots);
        map.put(ArmorType.LEGGINGS, leggings);
        map.put(ArmorType.CHESTPLATE, chest);
        map.put(ArmorType.HELMET, helmet);
        map.put(ArmorType.BODY, body);
        return map;
    }

    // MAX stats = vanilla netherite: 3 + 6 + 8 + 3 = 20 armor points, toughness 3, knockback resistance 0.1, durability 37.
    private static ArmorMaterial make(String name) {
        return new ArmorMaterial(37, defense(3, 6, 8, 3, 19), 15, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
                ItemTags.REPAIRS_NETHERITE_ARMOR, asset(name));
    }

    /** One material per set id (equipment asset: assets/awakening_suits/equipment/<id>_suit.json). */
    public static final Map<String, ArmorMaterial> MATERIALS = new LinkedHashMap<>();

    static {
        for (String id : ArmorSets.SETS.keySet()) MATERIALS.put(id, make(id + "_suit"));
    }
}
