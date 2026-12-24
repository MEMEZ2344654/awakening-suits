package com.awakeningsuits;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AwakeningSuits.MODID);

    public static final DeferredBlock<ArmorCraftingBenchBlock> BENCH = BLOCKS.registerBlock(
            "armor_crafting_bench", ArmorCraftingBenchBlock::new, BlockBehaviour.Properties.of().strength(2.5F));
    public static final DeferredItem<BlockItem> BENCH_ITEM = ModItems.ITEMS.registerSimpleBlockItem(BENCH);

    /** One placeable "Armor Set Box" per armor set (generated from ArmorSets). */
    public static final Map<String, DeferredBlock<ArmorBoxBlock>> BOXES = new LinkedHashMap<>();
    public static final Map<String, DeferredItem<BlockItem>> BOX_ITEMS = new LinkedHashMap<>();

    static {
        for (String id : ArmorSets.SETS.keySet()) {
            DeferredBlock<ArmorBoxBlock> box = BLOCKS.registerBlock(
                    id + "_armor_box", props -> new ArmorBoxBlock(props, id), BlockBehaviour.Properties.of().strength(1.0F));
            BOXES.put(id, box);
            BOX_ITEMS.put(id, ModItems.ITEMS.registerSimpleBlockItem(box));
        }
    }
}
