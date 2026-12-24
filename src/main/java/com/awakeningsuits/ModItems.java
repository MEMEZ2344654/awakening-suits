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
    public static final Supplier<Item> STORM_CALLER_SUIT_HELMET     = armor("storm_caller_suit_helmet",     ModArmorMaterials.STORM_CALLER, ArmorType.HELMET);
    public static final Supplier<Item> STORM_CALLER_SUIT_CHESTPLATE = armor("storm_caller_suit_chestplate", ModArmorMaterials.STORM_CALLER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> STORM_CALLER_SUIT_LEGGINGS   = armor("storm_caller_suit_leggings",   ModArmorMaterials.STORM_CALLER, ArmorType.LEGGINGS);
    public static final Supplier<Item> STORM_CALLER_SUIT_BOOTS      = armor("storm_caller_suit_boots",      ModArmorMaterials.STORM_CALLER, ArmorType.BOOTS);

    public static final Supplier<Item> PYROKINETIC_SUIT_HELMET     = armor("pyrokinetic_suit_helmet",     ModArmorMaterials.PYROKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> PYROKINETIC_SUIT_CHESTPLATE = armor("pyrokinetic_suit_chestplate", ModArmorMaterials.PYROKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> PYROKINETIC_SUIT_LEGGINGS   = armor("pyrokinetic_suit_leggings",   ModArmorMaterials.PYROKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> PYROKINETIC_SUIT_BOOTS      = armor("pyrokinetic_suit_boots",      ModArmorMaterials.PYROKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> REGENERATOR_SUIT_HELMET     = armor("regenerator_suit_helmet",     ModArmorMaterials.REGENERATOR, ArmorType.HELMET);
    public static final Supplier<Item> REGENERATOR_SUIT_CHESTPLATE = armor("regenerator_suit_chestplate", ModArmorMaterials.REGENERATOR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> REGENERATOR_SUIT_LEGGINGS   = armor("regenerator_suit_leggings",   ModArmorMaterials.REGENERATOR, ArmorType.LEGGINGS);
    public static final Supplier<Item> REGENERATOR_SUIT_BOOTS      = armor("regenerator_suit_boots",      ModArmorMaterials.REGENERATOR, ArmorType.BOOTS);

    public static final Supplier<Item> CRYOKINETIC_SUIT_HELMET     = armor("cryokinetic_suit_helmet",     ModArmorMaterials.CRYOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> CRYOKINETIC_SUIT_CHESTPLATE = armor("cryokinetic_suit_chestplate", ModArmorMaterials.CRYOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> CRYOKINETIC_SUIT_LEGGINGS   = armor("cryokinetic_suit_leggings",   ModArmorMaterials.CRYOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> CRYOKINETIC_SUIT_BOOTS      = armor("cryokinetic_suit_boots",      ModArmorMaterials.CRYOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> GRAVITON_SUIT_HELMET     = armor("graviton_suit_helmet",     ModArmorMaterials.GRAVITON, ArmorType.HELMET);
    public static final Supplier<Item> GRAVITON_SUIT_CHESTPLATE = armor("graviton_suit_chestplate", ModArmorMaterials.GRAVITON, ArmorType.CHESTPLATE);
    public static final Supplier<Item> GRAVITON_SUIT_LEGGINGS   = armor("graviton_suit_leggings",   ModArmorMaterials.GRAVITON, ArmorType.LEGGINGS);
    public static final Supplier<Item> GRAVITON_SUIT_BOOTS      = armor("graviton_suit_boots",      ModArmorMaterials.GRAVITON, ArmorType.BOOTS);

    public static final Supplier<Item> CHRONOKINETIC_SUIT_HELMET     = armor("chronokinetic_suit_helmet",     ModArmorMaterials.CHRONOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> CHRONOKINETIC_SUIT_CHESTPLATE = armor("chronokinetic_suit_chestplate", ModArmorMaterials.CHRONOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> CHRONOKINETIC_SUIT_LEGGINGS   = armor("chronokinetic_suit_leggings",   ModArmorMaterials.CHRONOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> CHRONOKINETIC_SUIT_BOOTS      = armor("chronokinetic_suit_boots",      ModArmorMaterials.CHRONOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> HYDROKINETIC_SUIT_HELMET     = armor("hydrokinetic_suit_helmet",     ModArmorMaterials.HYDROKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> HYDROKINETIC_SUIT_CHESTPLATE = armor("hydrokinetic_suit_chestplate", ModArmorMaterials.HYDROKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> HYDROKINETIC_SUIT_LEGGINGS   = armor("hydrokinetic_suit_leggings",   ModArmorMaterials.HYDROKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> HYDROKINETIC_SUIT_BOOTS      = armor("hydrokinetic_suit_boots",      ModArmorMaterials.HYDROKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> RIFT_SUIT_HELMET     = armor("rift_suit_helmet",     ModArmorMaterials.RIFT, ArmorType.HELMET);
    public static final Supplier<Item> RIFT_SUIT_CHESTPLATE = armor("rift_suit_chestplate", ModArmorMaterials.RIFT, ArmorType.CHESTPLATE);
    public static final Supplier<Item> RIFT_SUIT_LEGGINGS   = armor("rift_suit_leggings",   ModArmorMaterials.RIFT, ArmorType.LEGGINGS);
    public static final Supplier<Item> RIFT_SUIT_BOOTS      = armor("rift_suit_boots",      ModArmorMaterials.RIFT, ArmorType.BOOTS);

    public static final Supplier<Item> NUCLEAR_SUIT_HELMET     = armor("nuclear_suit_helmet",     ModArmorMaterials.NUCLEAR, ArmorType.HELMET);
    public static final Supplier<Item> NUCLEAR_SUIT_CHESTPLATE = armor("nuclear_suit_chestplate", ModArmorMaterials.NUCLEAR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> NUCLEAR_SUIT_LEGGINGS   = armor("nuclear_suit_leggings",   ModArmorMaterials.NUCLEAR, ArmorType.LEGGINGS);
    public static final Supplier<Item> NUCLEAR_SUIT_BOOTS      = armor("nuclear_suit_boots",      ModArmorMaterials.NUCLEAR, ArmorType.BOOTS);

    public static final Supplier<Item> SHADOW_SUIT_HELMET     = armor("shadow_suit_helmet",     ModArmorMaterials.SHADOW, ArmorType.HELMET);
    public static final Supplier<Item> SHADOW_SUIT_CHESTPLATE = armor("shadow_suit_chestplate", ModArmorMaterials.SHADOW, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SHADOW_SUIT_LEGGINGS   = armor("shadow_suit_leggings",   ModArmorMaterials.SHADOW, ArmorType.LEGGINGS);
    public static final Supplier<Item> SHADOW_SUIT_BOOTS      = armor("shadow_suit_boots",      ModArmorMaterials.SHADOW, ArmorType.BOOTS);

    public static final Supplier<Item> SUMMONING_SUIT_HELMET     = armor("summoning_suit_helmet",     ModArmorMaterials.SUMMONING, ArmorType.HELMET);
    public static final Supplier<Item> SUMMONING_SUIT_CHESTPLATE = armor("summoning_suit_chestplate", ModArmorMaterials.SUMMONING, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SUMMONING_SUIT_LEGGINGS   = armor("summoning_suit_leggings",   ModArmorMaterials.SUMMONING, ArmorType.LEGGINGS);
    public static final Supplier<Item> SUMMONING_SUIT_BOOTS      = armor("summoning_suit_boots",      ModArmorMaterials.SUMMONING, ArmorType.BOOTS);

    public static final Supplier<Item> SUN_SUIT_HELMET     = armor("sun_suit_helmet",     ModArmorMaterials.SUN, ArmorType.HELMET);
    public static final Supplier<Item> SUN_SUIT_CHESTPLATE = armor("sun_suit_chestplate", ModArmorMaterials.SUN, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SUN_SUIT_LEGGINGS   = armor("sun_suit_leggings",   ModArmorMaterials.SUN, ArmorType.LEGGINGS);
    public static final Supplier<Item> SUN_SUIT_BOOTS      = armor("sun_suit_boots",      ModArmorMaterials.SUN, ArmorType.BOOTS);

    public static final Supplier<Item> SCALER_SUIT_HELMET     = armor("scaler_suit_helmet",     ModArmorMaterials.SCALER, ArmorType.HELMET);
    public static final Supplier<Item> SCALER_SUIT_CHESTPLATE = armor("scaler_suit_chestplate", ModArmorMaterials.SCALER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SCALER_SUIT_LEGGINGS   = armor("scaler_suit_leggings",   ModArmorMaterials.SCALER, ArmorType.LEGGINGS);
    public static final Supplier<Item> SCALER_SUIT_BOOTS      = armor("scaler_suit_boots",      ModArmorMaterials.SCALER, ArmorType.BOOTS);

    public static final Supplier<Item> SPIDER_SUIT_HELMET     = armor("spider_suit_helmet",     ModArmorMaterials.SPIDER, ArmorType.HELMET);
    public static final Supplier<Item> SPIDER_SUIT_CHESTPLATE = armor("spider_suit_chestplate", ModArmorMaterials.SPIDER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> SPIDER_SUIT_LEGGINGS   = armor("spider_suit_leggings",   ModArmorMaterials.SPIDER, ArmorType.LEGGINGS);
    public static final Supplier<Item> SPIDER_SUIT_BOOTS      = armor("spider_suit_boots",      ModArmorMaterials.SPIDER, ArmorType.BOOTS);

    public static final Supplier<Item> REAPER_SUIT_HELMET     = armor("reaper_suit_helmet",     ModArmorMaterials.REAPER, ArmorType.HELMET);
    public static final Supplier<Item> REAPER_SUIT_CHESTPLATE = armor("reaper_suit_chestplate", ModArmorMaterials.REAPER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> REAPER_SUIT_LEGGINGS   = armor("reaper_suit_leggings",   ModArmorMaterials.REAPER, ArmorType.LEGGINGS);
    public static final Supplier<Item> REAPER_SUIT_BOOTS      = armor("reaper_suit_boots",      ModArmorMaterials.REAPER, ArmorType.BOOTS);

    public static final Supplier<Item> GEOKINETIC_SUIT_HELMET     = armor("geokinetic_suit_helmet",     ModArmorMaterials.GEOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> GEOKINETIC_SUIT_CHESTPLATE = armor("geokinetic_suit_chestplate", ModArmorMaterials.GEOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> GEOKINETIC_SUIT_LEGGINGS   = armor("geokinetic_suit_leggings",   ModArmorMaterials.GEOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> GEOKINETIC_SUIT_BOOTS      = armor("geokinetic_suit_boots",      ModArmorMaterials.GEOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> EXOSAVANT_SUIT_HELMET     = armor("exosavant_suit_helmet",     ModArmorMaterials.EXOSAVANT, ArmorType.HELMET);
    public static final Supplier<Item> EXOSAVANT_SUIT_CHESTPLATE = armor("exosavant_suit_chestplate", ModArmorMaterials.EXOSAVANT, ArmorType.CHESTPLATE);
    public static final Supplier<Item> EXOSAVANT_SUIT_LEGGINGS   = armor("exosavant_suit_leggings",   ModArmorMaterials.EXOSAVANT, ArmorType.LEGGINGS);
    public static final Supplier<Item> EXOSAVANT_SUIT_BOOTS      = armor("exosavant_suit_boots",      ModArmorMaterials.EXOSAVANT, ArmorType.BOOTS);

    public static final Supplier<Item> GAMMA_SUIT_HELMET     = armor("gamma_suit_helmet",     ModArmorMaterials.GAMMA, ArmorType.HELMET);
    public static final Supplier<Item> GAMMA_SUIT_CHESTPLATE = armor("gamma_suit_chestplate", ModArmorMaterials.GAMMA, ArmorType.CHESTPLATE);
    public static final Supplier<Item> GAMMA_SUIT_LEGGINGS   = armor("gamma_suit_leggings",   ModArmorMaterials.GAMMA, ArmorType.LEGGINGS);
    public static final Supplier<Item> GAMMA_SUIT_BOOTS      = armor("gamma_suit_boots",      ModArmorMaterials.GAMMA, ArmorType.BOOTS);

    public static final Supplier<Item> PHYTOKINETIC_SUIT_HELMET     = armor("phytokinetic_suit_helmet",     ModArmorMaterials.PHYTOKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> PHYTOKINETIC_SUIT_CHESTPLATE = armor("phytokinetic_suit_chestplate", ModArmorMaterials.PHYTOKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> PHYTOKINETIC_SUIT_LEGGINGS   = armor("phytokinetic_suit_leggings",   ModArmorMaterials.PHYTOKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> PHYTOKINETIC_SUIT_BOOTS      = armor("phytokinetic_suit_boots",      ModArmorMaterials.PHYTOKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> AEROKINETIC_SUIT_HELMET     = armor("aerokinetic_suit_helmet",     ModArmorMaterials.AEROKINETIC, ArmorType.HELMET);
    public static final Supplier<Item> AEROKINETIC_SUIT_CHESTPLATE = armor("aerokinetic_suit_chestplate", ModArmorMaterials.AEROKINETIC, ArmorType.CHESTPLATE);
    public static final Supplier<Item> AEROKINETIC_SUIT_LEGGINGS   = armor("aerokinetic_suit_leggings",   ModArmorMaterials.AEROKINETIC, ArmorType.LEGGINGS);
    public static final Supplier<Item> AEROKINETIC_SUIT_BOOTS      = armor("aerokinetic_suit_boots",      ModArmorMaterials.AEROKINETIC, ArmorType.BOOTS);

    public static final Supplier<Item> BRAWLER_SUIT_HELMET     = armor("brawler_suit_helmet",     ModArmorMaterials.BRAWLER, ArmorType.HELMET);
    public static final Supplier<Item> BRAWLER_SUIT_CHESTPLATE = armor("brawler_suit_chestplate", ModArmorMaterials.BRAWLER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> BRAWLER_SUIT_LEGGINGS   = armor("brawler_suit_leggings",   ModArmorMaterials.BRAWLER, ArmorType.LEGGINGS);
    public static final Supplier<Item> BRAWLER_SUIT_BOOTS      = armor("brawler_suit_boots",      ModArmorMaterials.BRAWLER, ArmorType.BOOTS);

    public static final Supplier<Item> VELOCITY_SUIT_HELMET     = armor("velocity_suit_helmet",     ModArmorMaterials.VELOCITY, ArmorType.HELMET);
    public static final Supplier<Item> VELOCITY_SUIT_CHESTPLATE = armor("velocity_suit_chestplate", ModArmorMaterials.VELOCITY, ArmorType.CHESTPLATE);
    public static final Supplier<Item> VELOCITY_SUIT_LEGGINGS   = armor("velocity_suit_leggings",   ModArmorMaterials.VELOCITY, ArmorType.LEGGINGS);
    public static final Supplier<Item> VELOCITY_SUIT_BOOTS      = armor("velocity_suit_boots",      ModArmorMaterials.VELOCITY, ArmorType.BOOTS);

    public static final Supplier<Item> COMMAND_SUIT_HELMET     = armor("command_suit_helmet",     ModArmorMaterials.COMMAND, ArmorType.HELMET);
    public static final Supplier<Item> COMMAND_SUIT_CHESTPLATE = armor("command_suit_chestplate", ModArmorMaterials.COMMAND, ArmorType.CHESTPLATE);
    public static final Supplier<Item> COMMAND_SUIT_LEGGINGS   = armor("command_suit_leggings",   ModArmorMaterials.COMMAND, ArmorType.LEGGINGS);
    public static final Supplier<Item> COMMAND_SUIT_BOOTS      = armor("command_suit_boots",      ModArmorMaterials.COMMAND, ArmorType.BOOTS);

    public static final Supplier<Item> KINETIC_CHARGER_SUIT_HELMET     = armor("kinetic_charger_suit_helmet",     ModArmorMaterials.KINETIC_CHARGER, ArmorType.HELMET);
    public static final Supplier<Item> KINETIC_CHARGER_SUIT_CHESTPLATE = armor("kinetic_charger_suit_chestplate", ModArmorMaterials.KINETIC_CHARGER, ArmorType.CHESTPLATE);
    public static final Supplier<Item> KINETIC_CHARGER_SUIT_LEGGINGS   = armor("kinetic_charger_suit_leggings",   ModArmorMaterials.KINETIC_CHARGER, ArmorType.LEGGINGS);
    public static final Supplier<Item> KINETIC_CHARGER_SUIT_BOOTS      = armor("kinetic_charger_suit_boots",      ModArmorMaterials.KINETIC_CHARGER, ArmorType.BOOTS);

    public static final Supplier<Item> RUIN_SUIT_HELMET     = armor("ruin_suit_helmet",     ModArmorMaterials.RUIN, ArmorType.HELMET);
    public static final Supplier<Item> RUIN_SUIT_CHESTPLATE = armor("ruin_suit_chestplate", ModArmorMaterials.RUIN, ArmorType.CHESTPLATE);
    public static final Supplier<Item> RUIN_SUIT_LEGGINGS   = armor("ruin_suit_leggings",   ModArmorMaterials.RUIN, ArmorType.LEGGINGS);
    public static final Supplier<Item> RUIN_SUIT_BOOTS      = armor("ruin_suit_boots",      ModArmorMaterials.RUIN, ArmorType.BOOTS);

    public static final Supplier<Item> STAR_SUIT_HELMET     = armor("star_suit_helmet",     ModArmorMaterials.STAR, ArmorType.HELMET);
    public static final Supplier<Item> STAR_SUIT_CHESTPLATE = armor("star_suit_chestplate", ModArmorMaterials.STAR, ArmorType.CHESTPLATE);
    public static final Supplier<Item> STAR_SUIT_LEGGINGS   = armor("star_suit_leggings",   ModArmorMaterials.STAR, ArmorType.LEGGINGS);
    public static final Supplier<Item> STAR_SUIT_BOOTS      = armor("star_suit_boots",      ModArmorMaterials.STAR, ArmorType.BOOTS);

    public static final Supplier<Item> LIMITLESS_SUIT_HELMET     = armor("limitless_suit_helmet",     ModArmorMaterials.LIMITLESS, ArmorType.HELMET);
    public static final Supplier<Item> LIMITLESS_SUIT_CHESTPLATE = armor("limitless_suit_chestplate", ModArmorMaterials.LIMITLESS, ArmorType.CHESTPLATE);
    public static final Supplier<Item> LIMITLESS_SUIT_LEGGINGS   = armor("limitless_suit_leggings",   ModArmorMaterials.LIMITLESS, ArmorType.LEGGINGS);
    public static final Supplier<Item> LIMITLESS_SUIT_BOOTS      = armor("limitless_suit_boots",      ModArmorMaterials.LIMITLESS, ArmorType.BOOTS);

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
