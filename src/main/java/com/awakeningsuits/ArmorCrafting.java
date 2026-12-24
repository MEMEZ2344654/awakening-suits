package com.awakeningsuits;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Shared crafting logic (used by the server menu and by the screen to show have/need). */
public final class ArmorCrafting {
    private ArmorCrafting() {}

    public static Item itemOf(String name) {
        return BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("minecraft", name));
    }

    public static int count(Player player, Item item) {
        Inventory inv = player.getInventory();
        int n = 0;
        for (int i = 0; i < Inventory.INVENTORY_SIZE; i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(item)) n += s.getCount();
        }
        return n;
    }

    public static boolean canCraft(Player player, ArmorSets.ArmorSet set) {
        if (player.getAbilities().instabuild) return true;
        for (ArmorSets.Cost c : set.costs()) if (count(player, itemOf(c.item())) < c.count()) return false;
        return true;
    }

    private static void take(Player player, Item item, int amount) {
        Inventory inv = player.getInventory();
        for (int i = 0; i < Inventory.INVENTORY_SIZE && amount > 0; i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(item)) {
                int used = Math.min(amount, s.getCount());
                s.shrink(used);
                amount -= used;
            }
        }
    }

    public static void craft(ServerPlayer player, ArmorSets.ArmorSet set) {
        if (!canCraft(player, set)) {
            player.displayClientMessage(Component.literal("You are missing materials for the " + set.name() + " set.")
                    .withStyle(ChatFormatting.RED), true);
            player.level().playSound(null, player.blockPosition(), SoundEvents.VILLAGER_NO, SoundSource.BLOCKS, 1.0F, 1.0F);
            return;
        }
        if (!player.getAbilities().instabuild) {
            for (ArmorSets.Cost c : set.costs()) take(player, itemOf(c.item()), c.count());
        }
        ItemStack box = new ItemStack(ModBlocks.BOX_ITEMS.get(set.id()).get());
        if (!player.getInventory().add(box)) player.drop(box, false);
        player.displayClientMessage(Component.literal("Crafted: " + set.name() + " Armor Box").withStyle(ChatFormatting.GREEN), true);
        player.level().playSound(null, player.blockPosition(), SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.8F, 1.2F);
    }
}
