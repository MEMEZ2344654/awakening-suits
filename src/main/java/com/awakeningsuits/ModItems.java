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

    // ---- Power suits (one per Awakening power) ----
    public static final Supplier<Item> STORM_CALLER_SUIT_HELMET     = armor("storm_caller_suit_helmet",     ModArmorMaterials.POWER_STORM_CALLER, ArmorType.HELMET);
    public static final Supplier<Item> STORM_CALLER_SUIT_CHESTPLATE = armor("storm_caller_suit_chestplate", ModArmorMaterials.POWER_STORM_CALLER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> STORM_CALLER_SUIT_LEGGINGS   = armor("storm_caller_suit_leggings",   ModArmorMaterials.POWER_STORM_CALLER, ArmorType.LEGGINGS);
    public static final Supplier<Item> STORM_CALLER_SUIT_BOOTS      = armor("storm_caller_suit_boots",      ModArmorMaterials.POWER_STORM_CALLER, ArmorType.BOOTS);

    public static final Supplier<Item> PYROKINETIC_SUIT_HELMET     = armor("pyrokinetic_suit_helmet",     ModArmorMaterials.POWER_PYROKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> PYROKINETIC_SUIT_CHESTPLATE = armor("pyrokinetic_suit_chestplate", ModArmorMaterials.POWER_PYROKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> PYROKINETIC_SUIT_LEGGINGS   = armor("pyrokinetic_suit_leggings",   ModArmorMaterials.POWER_PYROKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> PYROKINETIC_SUIT_BOOTS      = armor("pyrokinetic_suit_boots",      ModArmorMaterials.POWER_PYROKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> REGENERATOR_SUIT_HELMET     = armor("regenerator_suit_helmet",     ModArmorMaterials.POWER_REGENERATOR, ArmorType.HELMET);
    public static final Supplier<Item> REGENERATOR_SUIT_CHESTPLATE = armor("regenerator_suit_chestplate", ModArmorMaterials.POWER_REGENERATOR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> REGENERATOR_SUIT_LEGGINGS   = armor("regenerator_suit_leggings",   ModArmorMaterials.POWER_REGENERATOR, ArmorType.LEGGINGS);
    public static final Supplier<Item> REGENERATOR_SUIT_BOOTS      = armor("regenerator_suit_boots",      ModArmorMaterials.POWER_REGENERATOR, ArmorType.BOOTS);

    public static final Supplier<Item> CRYOKINETIC_SUIT_HELMET     = armor("cryokinetic_suit_helmet",     ModArmorMaterials.POWER_CRYOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> CRYOKINETIC_SUIT_CHESTPLATE = armor("cryokinetic_suit_chestplate", ModArmorMaterials.POWER_CRYOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> CRYOKINETIC_SUIT_LEGGINGS   = armor("cryokinetic_suit_leggings",   ModArmorMaterials.POWER_CRYOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> CRYOKINETIC_SUIT_BOOTS      = armor("cryokinetic_suit_boots",      ModArmorMaterials.POWER_CRYOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> GRAVITON_SUIT_HELMET     = armor("graviton_suit_helmet",     ModArmorMaterials.POWER_GRAVITON, ArmorType.HELMET);
    public static final Supplier<Item> GRAVITON_SUIT_CHESTPLATE = armor("graviton_suit_chestplate", ModArmorMaterials.POWER_GRAVITON, ArmorType.CHESTPLATE);
    public static final Supplier<Item> GRAVITON_SUIT_LEGGINGS   = armor("graviton_suit_leggings",   ModArmorMaterials.POWER_GRAVITON, ArmorType.LEGGINGS);
    public static final Supplier<Item> GRAVITON_SUIT_BOOTS      = armor("graviton_suit_boots",      ModArmorMaterials.POWER_GRAVITON, ArmorType.BOOTS);

    public static final Supplier<Item> CHRONOKINETIC_SUIT_HELMET     = armor("chronokinetic_suit_helmet",     ModArmorMaterials.POWER_CHRONOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> CHRONOKINETIC_SUIT_CHESTPLATE = armor("chronokinetic_suit_chestplate", ModArmorMaterials.POWER_CHRONOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> CHRONOKINETIC_SUIT_LEGGINGS   = armor("chronokinetic_suit_leggings",   ModArmorMaterials.POWER_CHRONOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> CHRONOKINETIC_SUIT_BOOTS      = armor("chronokinetic_suit_boots",      ModArmorMaterials.POWER_CHRONOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> HYDROKINETIC_SUIT_HELMET     = armor("hydrokinetic_suit_helmet",     ModArmorMaterials.POWER_HYDROKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> HYDROKINETIC_SUIT_CHESTPLATE = armor("hydrokinetic_suit_chestplate", ModArmorMaterials.POWER_HYDROKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> HYDROKINETIC_SUIT_LEGGINGS   = armor("hydrokinetic_suit_leggings",   ModArmorMaterials.POWER_HYDROKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> HYDROKINETIC_SUIT_BOOTS      = armor("hydrokinetic_suit_boots",      ModArmorMaterials.POWER_HYDROKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> RIFT_SUIT_HELMET     = armor("rift_suit_helmet",     ModArmorMaterials.POWER_RIFT, ArmorType.HELMET);
    public static final Supplier<Item> RIFT_SUIT_CHESTPLATE = armor("rift_suit_chestplate", ModArmorMaterials.POWER_RIFT, ArmorType.CHESTPLATE);
    public static final Supplier<Item> RIFT_SUIT_LEGGINGS   = armor("rift_suit_leggings",   ModArmorMaterials.POWER_RIFT, ArmorType.LEGGINGS);
    public static final Supplier<Item> RIFT_SUIT_BOOTS      = armor("rift_suit_boots",      ModArmorMaterials.POWER_RIFT, ArmorType.BOOTS);

    public static final Supplier<Item> NUCLEAR_SUIT_HELMET     = armor("nuclear_suit_helmet",     ModArmorMaterials.POWER_NUCLEAR, ArmorType.HELMET);
    public static final Supplier<Item> NUCLEAR_SUIT_CHESTPLATE = armor("nuclear_suit_chestplate", ModArmorMaterials.POWER_NUCLEAR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> NUCLEAR_SUIT_LEGGINGS   = armor("nuclear_suit_leggings",   ModArmorMaterials.POWER_NUCLEAR, ArmorType.LEGGINGS);
    public static final Supplier<Item> NUCLEAR_SUIT_BOOTS      = armor("nuclear_suit_boots",      ModArmorMaterials.POWER_NUCLEAR, ArmorType.BOOTS);

    public static final Supplier<Item> SHADOW_SUIT_HELMET     = armor("shadow_suit_helmet",     ModArmorMaterials.POWER_SHADOW, ArmorType.HELMET);
    public static final Supplier<Item> SHADOW_SUIT_CHESTPLATE = armor("shadow_suit_chestplate", ModArmorMaterials.POWER_SHADOW, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SHADOW_SUIT_LEGGINGS   = armor("shadow_suit_leggings",   ModArmorMaterials.POWER_SHADOW, ArmorType.LEGGINGS);
    public static final Supplier<Item> SHADOW_SUIT_BOOTS      = armor("shadow_suit_boots",      ModArmorMaterials.POWER_SHADOW, ArmorType.BOOTS);

    public static final Supplier<Item> SUMMONING_SUIT_HELMET     = armor("summoning_suit_helmet",     ModArmorMaterials.POWER_SUMMONING, ArmorType.HELMET);
    public static final Supplier<Item> SUMMONING_SUIT_CHESTPLATE = armor("summoning_suit_chestplate", ModArmorMaterials.POWER_SUMMONING, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SUMMONING_SUIT_LEGGINGS   = armor("summoning_suit_leggings",   ModArmorMaterials.POWER_SUMMONING, ArmorType.LEGGINGS);
    public static final Supplier<Item> SUMMONING_SUIT_BOOTS      = armor("summoning_suit_boots",      ModArmorMaterials.POWER_SUMMONING, ArmorType.BOOTS);

    public static final Supplier<Item> SUN_SUIT_HELMET     = armor("sun_suit_helmet",     ModArmorMaterials.POWER_SUN, ArmorType.HELMET);
    public static final Supplier<Item> SUN_SUIT_CHESTPLATE = armor("sun_suit_chestplate", ModArmorMaterials.POWER_SUN, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SUN_SUIT_LEGGINGS   = armor("sun_suit_leggings",   ModArmorMaterials.POWER_SUN, ArmorType.LEGGINGS);
    public static final Supplier<Item> SUN_SUIT_BOOTS      = armor("sun_suit_boots",      ModArmorMaterials.POWER_SUN, ArmorType.BOOTS);

    public static final Supplier<Item> SCALER_SUIT_HELMET     = armor("scaler_suit_helmet",     ModArmorMaterials.POWER_SCALER, ArmorType.HELMET);
    public static final Supplier<Item> SCALER_SUIT_CHESTPLATE = armor("scaler_suit_chestplate", ModArmorMaterials.POWER_SCALER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SCALER_SUIT_LEGGINGS   = armor("scaler_suit_leggings",   ModArmorMaterials.POWER_SCALER, ArmorType.LEGGINGS);
    public static final Supplier<Item> SCALER_SUIT_BOOTS      = armor("scaler_suit_boots",      ModArmorMaterials.POWER_SCALER, ArmorType.BOOTS);

    public static final Supplier<Item> SPIDER_SUIT_HELMET     = armor("spider_suit_helmet",     ModArmorMaterials.POWER_SPIDER, ArmorType.HELMET);
    public static final Supplier<Item> SPIDER_SUIT_CHESTPLATE = armor("spider_suit_chestplate", ModArmorMaterials.POWER_SPIDER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SPIDER_SUIT_LEGGINGS   = armor("spider_suit_leggings",   ModArmorMaterials.POWER_SPIDER, ArmorType.LEGGINGS);
    public static final Supplier<Item> SPIDER_SUIT_BOOTS      = armor("spider_suit_boots",      ModArmorMaterials.POWER_SPIDER, ArmorType.BOOTS);

    public static final Supplier<Item> REAPER_SUIT_HELMET     = armor("reaper_suit_helmet",     ModArmorMaterials.POWER_REAPER, ArmorType.HELMET);
    public static final Supplier<Item> REAPER_SUIT_CHESTPLATE = armor("reaper_suit_chestplate", ModArmorMaterials.POWER_REAPER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> REAPER_SUIT_LEGGINGS   = armor("reaper_suit_leggings",   ModArmorMaterials.POWER_REAPER, ArmorType.LEGGINGS);
    public static final Supplier<Item> REAPER_SUIT_BOOTS      = armor("reaper_suit_boots",      ModArmorMaterials.POWER_REAPER, ArmorType.BOOTS);

    public static final Supplier<Item> GEOKINETIC_SUIT_HELMET     = armor("geokinetic_suit_helmet",     ModArmorMaterials.POWER_GEOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> GEOKINETIC_SUIT_CHESTPLATE = armor("geokinetic_suit_chestplate", ModArmorMaterials.POWER_GEOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> GEOKINETIC_SUIT_LEGGINGS   = armor("geokinetic_suit_leggings",   ModArmorMaterials.POWER_GEOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> GEOKINETIC_SUIT_BOOTS      = armor("geokinetic_suit_boots",      ModArmorMaterials.POWER_GEOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> EXOSAVANT_SUIT_HELMET     = armor("exosavant_suit_helmet",     ModArmorMaterials.POWER_EXOSAVANT, ArmorType.HELMET);
    public static final Supplier<Item> EXOSAVANT_SUIT_CHESTPLATE = armor("exosavant_suit_chestplate", ModArmorMaterials.POWER_EXOSAVANT, ArmorType.CHESTPLATE);
    public static final Supplier<Item> EXOSAVANT_SUIT_LEGGINGS   = armor("exosavant_suit_leggings",   ModArmorMaterials.POWER_EXOSAVANT, ArmorType.LEGGINGS);
    public static final Supplier<Item> EXOSAVANT_SUIT_BOOTS      = armor("exosavant_suit_boots",      ModArmorMaterials.POWER_EXOSAVANT, ArmorType.BOOTS);

    public static final Supplier<Item> GAMMA_SUIT_HELMET     = armor("gamma_suit_helmet",     ModArmorMaterials.POWER_GAMMA, ArmorType.HELMET);
    public static final Supplier<Item> GAMMA_SUIT_CHESTPLATE = armor("gamma_suit_chestplate", ModArmorMaterials.POWER_GAMMA, ArmorType.CHESTPLATE);
    public static final Supplier<Item> GAMMA_SUIT_LEGGINGS   = armor("gamma_suit_leggings",   ModArmorMaterials.POWER_GAMMA, ArmorType.LEGGINGS);
    public static final Supplier<Item> GAMMA_SUIT_BOOTS      = armor("gamma_suit_boots",      ModArmorMaterials.POWER_GAMMA, ArmorType.BOOTS);

    public static final Supplier<Item> PHYTOKINETIC_SUIT_HELMET     = armor("phytokinetic_suit_helmet",     ModArmorMaterials.POWER_PHYTOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> PHYTOKINETIC_SUIT_CHESTPLATE = armor("phytokinetic_suit_chestplate", ModArmorMaterials.POWER_PHYTOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> PHYTOKINETIC_SUIT_LEGGINGS   = armor("phytokinetic_suit_leggings",   ModArmorMaterials.POWER_PHYTOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> PHYTOKINETIC_SUIT_BOOTS      = armor("phytokinetic_suit_boots",      ModArmorMaterials.POWER_PHYTOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> AEROKINETIC_SUIT_HELMET     = armor("aerokinetic_suit_helmet",     ModArmorMaterials.POWER_AEROKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> AEROKINETIC_SUIT_CHESTPLATE = armor("aerokinetic_suit_chestplate", ModArmorMaterials.POWER_AEROKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> AEROKINETIC_SUIT_LEGGINGS   = armor("aerokinetic_suit_leggings",   ModArmorMaterials.POWER_AEROKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> AEROKINETIC_SUIT_BOOTS      = armor("aerokinetic_suit_boots",      ModArmorMaterials.POWER_AEROKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> BRAWLER_SUIT_HELMET     = armor("brawler_suit_helmet",     ModArmorMaterials.POWER_BRAWLER, ArmorType.HELMET);
    public static final Supplier<Item> BRAWLER_SUIT_CHESTPLATE = armor("brawler_suit_chestplate", ModArmorMaterials.POWER_BRAWLER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> BRAWLER_SUIT_LEGGINGS   = armor("brawler_suit_leggings",   ModArmorMaterials.POWER_BRAWLER, ArmorType.LEGGINGS);
    public static final Supplier<Item> BRAWLER_SUIT_BOOTS      = armor("brawler_suit_boots",      ModArmorMaterials.POWER_BRAWLER, ArmorType.BOOTS);

    public static final Supplier<Item> VELOCITY_SUIT_HELMET     = armor("velocity_suit_helmet",     ModArmorMaterials.POWER_VELOCITY, ArmorType.HELMET);
    public static final Supplier<Item> VELOCITY_SUIT_CHESTPLATE = armor("velocity_suit_chestplate", ModArmorMaterials.POWER_VELOCITY, ArmorType.CHESTPLATE);
    public static final Supplier<Item> VELOCITY_SUIT_LEGGINGS   = armor("velocity_suit_leggings",   ModArmorMaterials.POWER_VELOCITY, ArmorType.LEGGINGS);
    public static final Supplier<Item> VELOCITY_SUIT_BOOTS      = armor("velocity_suit_boots",      ModArmorMaterials.POWER_VELOCITY, ArmorType.BOOTS);

    public static final Supplier<Item> COMMAND_SUIT_HELMET     = armor("command_suit_helmet",     ModArmorMaterials.POWER_COMMAND, ArmorType.HELMET);
    public static final Supplier<Item> COMMAND_SUIT_CHESTPLATE = armor("command_suit_chestplate", ModArmorMaterials.POWER_COMMAND, ArmorType.CHESTPLATE);
    public static final Supplier<Item> COMMAND_SUIT_LEGGINGS   = armor("command_suit_leggings",   ModArmorMaterials.POWER_COMMAND, ArmorType.LEGGINGS);
    public static final Supplier<Item> COMMAND_SUIT_BOOTS      = armor("command_suit_boots",      ModArmorMaterials.POWER_COMMAND, ArmorType.BOOTS);

    public static final Supplier<Item> KINETIC_CHARGER_SUIT_HELMET     = armor("kinetic_charger_suit_helmet",     ModArmorMaterials.POWER_KINETIC_CHARGER, ArmorType.HELMET);
    public static final Supplier<Item> KINETIC_CHARGER_SUIT_CHESTPLATE = armor("kinetic_charger_suit_chestplate", ModArmorMaterials.POWER_KINETIC_CHARGER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> KINETIC_CHARGER_SUIT_LEGGINGS   = armor("kinetic_charger_suit_leggings",   ModArmorMaterials.POWER_KINETIC_CHARGER, ArmorType.LEGGINGS);
    public static final Supplier<Item> KINETIC_CHARGER_SUIT_BOOTS      = armor("kinetic_charger_suit_boots",      ModArmorMaterials.POWER_KINETIC_CHARGER, ArmorType.BOOTS);

    public static final Supplier<Item> RUIN_SUIT_HELMET     = armor("ruin_suit_helmet",     ModArmorMaterials.POWER_RUIN, ArmorType.HELMET);
    public static final Supplier<Item> RUIN_SUIT_CHESTPLATE = armor("ruin_suit_chestplate", ModArmorMaterials.POWER_RUIN, ArmorType.CHESTPLATE);
    public static final Supplier<Item> RUIN_SUIT_LEGGINGS   = armor("ruin_suit_leggings",   ModArmorMaterials.POWER_RUIN, ArmorType.LEGGINGS);
    public static final Supplier<Item> RUIN_SUIT_BOOTS      = armor("ruin_suit_boots",      ModArmorMaterials.POWER_RUIN, ArmorType.BOOTS);

    public static final Supplier<Item> STAR_SUIT_HELMET     = armor("star_suit_helmet",     ModArmorMaterials.POWER_STAR, ArmorType.HELMET);
    public static final Supplier<Item> STAR_SUIT_CHESTPLATE = armor("star_suit_chestplate", ModArmorMaterials.POWER_STAR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> STAR_SUIT_LEGGINGS   = armor("star_suit_leggings",   ModArmorMaterials.POWER_STAR, ArmorType.LEGGINGS);
    public static final Supplier<Item> STAR_SUIT_BOOTS      = armor("star_suit_boots",      ModArmorMaterials.POWER_STAR, ArmorType.BOOTS);

    public static final Supplier<Item> LIMITLESS_SUIT_HELMET     = armor("limitless_suit_helmet",     ModArmorMaterials.POWER_LIMITLESS, ArmorType.HELMET);
    public static final Supplier<Item> LIMITLESS_SUIT_CHESTPLATE = armor("limitless_suit_chestplate", ModArmorMaterials.POWER_LIMITLESS, ArmorType.CHESTPLATE);
    public static final Supplier<Item> LIMITLESS_SUIT_LEGGINGS   = armor("limitless_suit_leggings",   ModArmorMaterials.POWER_LIMITLESS, ArmorType.LEGGINGS);
    public static final Supplier<Item> LIMITLESS_SUIT_BOOTS      = armor("limitless_suit_boots",      ModArmorMaterials.POWER_LIMITLESS, ArmorType.BOOTS);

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
                        output.accept(STORM_CALLER_SUIT_HELMET.get()); output.accept(STORM_CALLER_SUIT_CHESTPLATE.get());
                        output.accept(STORM_CALLER_SUIT_LEGGINGS.get()); output.accept(STORM_CALLER_SUIT_BOOTS.get());
                        output.accept(PYROKINETIC_SUIT_HELMET.get()); output.accept(PYROKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(PYROKINETIC_SUIT_LEGGINGS.get()); output.accept(PYROKINETIC_SUIT_BOOTS.get());
                        output.accept(REGENERATOR_SUIT_HELMET.get()); output.accept(REGENERATOR_SUIT_CHESTPLATE.get());
                        output.accept(REGENERATOR_SUIT_LEGGINGS.get()); output.accept(REGENERATOR_SUIT_BOOTS.get());
                        output.accept(CRYOKINETIC_SUIT_HELMET.get()); output.accept(CRYOKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(CRYOKINETIC_SUIT_LEGGINGS.get()); output.accept(CRYOKINETIC_SUIT_BOOTS.get());
                        output.accept(GRAVITON_SUIT_HELMET.get()); output.accept(GRAVITON_SUIT_CHESTPLATE.get());
                        output.accept(GRAVITON_SUIT_LEGGINGS.get()); output.accept(GRAVITON_SUIT_BOOTS.get());
                        output.accept(CHRONOKINETIC_SUIT_HELMET.get()); output.accept(CHRONOKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(CHRONOKINETIC_SUIT_LEGGINGS.get()); output.accept(CHRONOKINETIC_SUIT_BOOTS.get());
                        output.accept(HYDROKINETIC_SUIT_HELMET.get()); output.accept(HYDROKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(HYDROKINETIC_SUIT_LEGGINGS.get()); output.accept(HYDROKINETIC_SUIT_BOOTS.get());
                        output.accept(RIFT_SUIT_HELMET.get()); output.accept(RIFT_SUIT_CHESTPLATE.get());
                        output.accept(RIFT_SUIT_LEGGINGS.get()); output.accept(RIFT_SUIT_BOOTS.get());
                        output.accept(NUCLEAR_SUIT_HELMET.get()); output.accept(NUCLEAR_SUIT_CHESTPLATE.get());
                        output.accept(NUCLEAR_SUIT_LEGGINGS.get()); output.accept(NUCLEAR_SUIT_BOOTS.get());
                        output.accept(SHADOW_SUIT_HELMET.get()); output.accept(SHADOW_SUIT_CHESTPLATE.get());
                        output.accept(SHADOW_SUIT_LEGGINGS.get()); output.accept(SHADOW_SUIT_BOOTS.get());
                        output.accept(SUMMONING_SUIT_HELMET.get()); output.accept(SUMMONING_SUIT_CHESTPLATE.get());
                        output.accept(SUMMONING_SUIT_LEGGINGS.get()); output.accept(SUMMONING_SUIT_BOOTS.get());
                        output.accept(SUN_SUIT_HELMET.get()); output.accept(SUN_SUIT_CHESTPLATE.get());
                        output.accept(SUN_SUIT_LEGGINGS.get()); output.accept(SUN_SUIT_BOOTS.get());
                        output.accept(SCALER_SUIT_HELMET.get()); output.accept(SCALER_SUIT_CHESTPLATE.get());
                        output.accept(SCALER_SUIT_LEGGINGS.get()); output.accept(SCALER_SUIT_BOOTS.get());
                        output.accept(SPIDER_SUIT_HELMET.get()); output.accept(SPIDER_SUIT_CHESTPLATE.get());
                        output.accept(SPIDER_SUIT_LEGGINGS.get()); output.accept(SPIDER_SUIT_BOOTS.get());
                        output.accept(REAPER_SUIT_HELMET.get()); output.accept(REAPER_SUIT_CHESTPLATE.get());
                        output.accept(REAPER_SUIT_LEGGINGS.get()); output.accept(REAPER_SUIT_BOOTS.get());
                        output.accept(GEOKINETIC_SUIT_HELMET.get()); output.accept(GEOKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(GEOKINETIC_SUIT_LEGGINGS.get()); output.accept(GEOKINETIC_SUIT_BOOTS.get());
                        output.accept(EXOSAVANT_SUIT_HELMET.get()); output.accept(EXOSAVANT_SUIT_CHESTPLATE.get());
                        output.accept(EXOSAVANT_SUIT_LEGGINGS.get()); output.accept(EXOSAVANT_SUIT_BOOTS.get());
                        output.accept(GAMMA_SUIT_HELMET.get()); output.accept(GAMMA_SUIT_CHESTPLATE.get());
                        output.accept(GAMMA_SUIT_LEGGINGS.get()); output.accept(GAMMA_SUIT_BOOTS.get());
                        output.accept(PHYTOKINETIC_SUIT_HELMET.get()); output.accept(PHYTOKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(PHYTOKINETIC_SUIT_LEGGINGS.get()); output.accept(PHYTOKINETIC_SUIT_BOOTS.get());
                        output.accept(AEROKINETIC_SUIT_HELMET.get()); output.accept(AEROKINETIC_SUIT_CHESTPLATE.get());
                        output.accept(AEROKINETIC_SUIT_LEGGINGS.get()); output.accept(AEROKINETIC_SUIT_BOOTS.get());
                        output.accept(BRAWLER_SUIT_HELMET.get()); output.accept(BRAWLER_SUIT_CHESTPLATE.get());
                        output.accept(BRAWLER_SUIT_LEGGINGS.get()); output.accept(BRAWLER_SUIT_BOOTS.get());
                        output.accept(VELOCITY_SUIT_HELMET.get()); output.accept(VELOCITY_SUIT_CHESTPLATE.get());
                        output.accept(VELOCITY_SUIT_LEGGINGS.get()); output.accept(VELOCITY_SUIT_BOOTS.get());
                        output.accept(COMMAND_SUIT_HELMET.get()); output.accept(COMMAND_SUIT_CHESTPLATE.get());
                        output.accept(COMMAND_SUIT_LEGGINGS.get()); output.accept(COMMAND_SUIT_BOOTS.get());
                        output.accept(KINETIC_CHARGER_SUIT_HELMET.get()); output.accept(KINETIC_CHARGER_SUIT_CHESTPLATE.get());
                        output.accept(KINETIC_CHARGER_SUIT_LEGGINGS.get()); output.accept(KINETIC_CHARGER_SUIT_BOOTS.get());
                        output.accept(RUIN_SUIT_HELMET.get()); output.accept(RUIN_SUIT_CHESTPLATE.get());
                        output.accept(RUIN_SUIT_LEGGINGS.get()); output.accept(RUIN_SUIT_BOOTS.get());
                        output.accept(STAR_SUIT_HELMET.get()); output.accept(STAR_SUIT_CHESTPLATE.get());
                        output.accept(STAR_SUIT_LEGGINGS.get()); output.accept(STAR_SUIT_BOOTS.get());
                        output.accept(LIMITLESS_SUIT_HELMET.get()); output.accept(LIMITLESS_SUIT_CHESTPLATE.get());
                        output.accept(LIMITLESS_SUIT_LEGGINGS.get()); output.accept(LIMITLESS_SUIT_BOOTS.get());
                    })
                    .build());
}
