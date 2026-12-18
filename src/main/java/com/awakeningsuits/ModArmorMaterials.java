package com.awakeningsuits;

import java.util.EnumMap;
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

    // Texture files: textures/entity/equipment/humanoid/spider.png (+ humanoid_leggings/spider.png)
    public static final ArmorMaterial SPIDER = new ArmorMaterial(
            15,                                   // durability multiplier (iron = 15)
            defense(2, 5, 6, 2, 5),               // same protection as iron
            12,                                   // enchantability
            SoundEvents.ARMOR_EQUIP_LEATHER,
            0.0F,                                 // toughness
            0.0F,                                 // knockback resistance
            ItemTags.REPAIRS_LEATHER_ARMOR,
            asset("spider"));

    // Texture files: textures/entity/equipment/humanoid/star.png (+ humanoid_leggings/star.png)
    public static final ArmorMaterial STAR = new ArmorMaterial(
            33,                                   // durability multiplier (diamond = 33)
            defense(3, 6, 8, 3, 11),              // same protection as diamond
            15,
            SoundEvents.ARMOR_EQUIP_DIAMOND,
            2.0F,
            0.0F,
            ItemTags.REPAIRS_DIAMOND_ARMOR,
            asset("star"));
}
