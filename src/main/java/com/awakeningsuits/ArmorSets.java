package com.awakeningsuits;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * THE list of armor sets. To add a set, add one line to the static block below
 * (id, display name, then "item:count" materials from vanilla Minecraft)
 * and add its textures (see ADDING_A_SET.md). Everything else (items, boxes, bench menu) is generated from this list.
 */
public final class ArmorSets {
    public record Cost(String item, int count) {}
    public record ArmorSet(String id, String name, List<Cost> costs) {}

    public static final Map<String, ArmorSet> SETS = new LinkedHashMap<>();

    private static void add(String id, String name, String... costs) {
        List<Cost> list = new ArrayList<>();
        for (String c : costs) {
            String[] p = c.split(":");
            list.add(new Cost(p[0], Integer.parseInt(p[1])));
        }
        SETS.put(id, new ArmorSet(id, name, list));
    }

    static {
        add("storm_caller", "Storm Caller", "lightning_rod:4", "copper_ingot:8", "black_wool:6");
        add("pyrokinetic", "Pyrokinetic", "blaze_rod:6", "magma_block:4", "black_wool:6");
        add("regenerator", "Regenerator", "glistering_melon_slice:4", "apple:6", "black_wool:6");
        add("cryokinetic", "Cryokinetic", "blue_ice:4", "snow_block:8", "black_wool:6");
        add("graviton", "Graviton", "obsidian:8", "ender_pearl:2", "black_wool:6");
        add("chronokinetic", "Chronokinetic", "clock:2", "gold_ingot:6", "black_wool:6");
        add("hydrokinetic", "Hydrokinetic", "prismarine_shard:8", "prismarine_crystals:4", "black_wool:6");
        add("rift", "Rift", "ender_pearl:4", "chorus_fruit:8", "black_wool:6");
        add("nuclear", "Nuclear", "gunpowder:8", "redstone_block:2", "glowstone_dust:8", "black_wool:6");
        add("shadow", "Shadow", "black_dye:8", "coal_block:2", "black_wool:6");
        add("summoning", "Summoning", "bone_block:4", "soul_sand:4", "black_wool:6");
        add("sun", "Sun", "sunflower:4", "glowstone:4", "gold_ingot:4", "black_wool:6");
        add("scaler", "Scaler", "slime_ball:8", "piston:2", "black_wool:6");
        add("spider", "Spider", "spider_eye:8", "string:16", "cobweb:4", "black_wool:6");
        add("reaper", "Reaper", "bone:8", "iron_ingot:6", "soul_sand:4", "black_wool:6");
        add("geokinetic", "Geokinetic", "deepslate:16", "iron_ingot:4", "black_wool:6");
        add("exosavant", "Exosavant", "iron_ingot:8", "redstone:8", "gold_ingot:4", "black_wool:6");
        add("gamma", "Gamma", "green_dye:8", "emerald:2", "spider_eye:4", "black_wool:6");
        add("phytokinetic", "Phytokinetic", "vine:8", "moss_block:4", "bone_meal:8", "black_wool:6");
        add("aerokinetic", "Aerokinetic", "feather:12", "phantom_membrane:2", "black_wool:6");
        add("brawler", "Brawler", "iron_ingot:8", "leather:8", "black_wool:6");
        add("velocity", "Velocity", "sugar:12", "feather:4", "redstone:4", "black_wool:6");
        add("command", "Command", "book:4", "gold_ingot:6", "black_wool:6");
        add("kinetic_charger", "Kinetic Charger", "copper_ingot:8", "redstone:8", "amethyst_shard:4", "black_wool:6");
        add("ruin", "Ruin", "tnt:2", "flint:8", "gunpowder:8", "black_wool:6");
        add("star", "Star", "gold_ingot:6", "glowstone:8", "quartz:4", "black_wool:6");
        add("limitless", "Limitless", "ender_pearl:2", "diamond:4", "amethyst_shard:8", "black_wool:6");
    }

    private ArmorSets() {}
}
