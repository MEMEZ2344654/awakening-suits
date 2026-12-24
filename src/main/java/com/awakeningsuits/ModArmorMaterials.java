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

    // MAX stats = vanilla netherite: 3 + 6 + 8 + 3 = 20 armor points (a full armor bar),
    // toughness 3, knockback resistance 0.1 per piece, durability multiplier 37.
    // Texture files: textures/entity/equipment/humanoid/spider.png (+ humanoid_leggings/spider.png)
    public static final ArmorMaterial SPIDER = new ArmorMaterial(
            37,                                   // durability multiplier (netherite = 37)
            defense(3, 6, 8, 3, 19),
            15,                                   // enchantability (netherite = 15, gold = 25)
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            3.0F,                                 // toughness
            0.1F,                                 // knockback resistance
            ItemTags.REPAIRS_NETHERITE_ARMOR,     // repair with netherite ingots
            asset("spider"));

    // Texture files: textures/entity/equipment/humanoid/star.png (+ humanoid_leggings/star.png)
    public static final ArmorMaterial STAR = new ArmorMaterial(
            37,
            defense(3, 6, 8, 3, 19),
            15,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            3.0F,
            0.1F,
            ItemTags.REPAIRS_NETHERITE_ARMOR,
            asset("star"));

    // One material per power suit: all use max (netherite) stats.
    private static ArmorMaterial make(String name) {
        return new ArmorMaterial(37, defense(3, 6, 8, 3, 19), 15, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
                ItemTags.REPAIRS_NETHERITE_ARMOR, asset(name));
    }

    public static final ArmorMaterial POWER_STORM_CALLER = make("storm_caller_suit");
    public static final ArmorMaterial POWER_PYROKINETIC = make("pyrokinetic_suit");
    public static final ArmorMaterial POWER_REGENERATOR = make("regenerator_suit");
    public static final ArmorMaterial POWER_CRYOKINETIC = make("cryokinetic_suit");
    public static final ArmorMaterial POWER_GRAVITON = make("graviton_suit");
    public static final ArmorMaterial POWER_CHRONOKINETIC = make("chronokinetic_suit");
    public static final ArmorMaterial POWER_HYDROKINETIC = make("hydrokinetic_suit");
    public static final ArmorMaterial POWER_RIFT = make("rift_suit");
    public static final ArmorMaterial POWER_NUCLEAR = make("nuclear_suit");
    public static final ArmorMaterial POWER_SHADOW = make("shadow_suit");
    public static final ArmorMaterial POWER_SUMMONING = make("summoning_suit");
    public static final ArmorMaterial POWER_SUN = make("sun_suit");
    public static final ArmorMaterial POWER_SCALER = make("scaler_suit");
    public static final ArmorMaterial POWER_SPIDER = make("spider_suit");
    public static final ArmorMaterial POWER_REAPER = make("reaper_suit");
    public static final ArmorMaterial POWER_GEOKINETIC = make("geokinetic_suit");
    public static final ArmorMaterial POWER_EXOSAVANT = make("exosavant_suit");
    public static final ArmorMaterial POWER_GAMMA = make("gamma_suit");
    public static final ArmorMaterial POWER_PHYTOKINETIC = make("phytokinetic_suit");
    public static final ArmorMaterial POWER_AEROKINETIC = make("aerokinetic_suit");
    public static final ArmorMaterial POWER_BRAWLER = make("brawler_suit");
    public static final ArmorMaterial POWER_VELOCITY = make("velocity_suit");
    public static final ArmorMaterial POWER_COMMAND = make("command_suit");
    public static final ArmorMaterial POWER_KINETIC_CHARGER = make("kinetic_charger_suit");
    public static final ArmorMaterial POWER_RUIN = make("ruin_suit");
    public static final ArmorMaterial POWER_STAR = make("star_suit");
    public static final ArmorMaterial POWER_LIMITLESS = make("limitless_suit");
}
