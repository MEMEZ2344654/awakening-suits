package com.awakeningsuits;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.ChatFormatting;

/**
 * The bench screen: a normal 6-row chest window (no custom client code needed).
 * Every armor set is shown as its box. Click a box to craft it: the materials are taken from your inventory
 * and the Armor Set Box is added to it. Hover a box to see the materials (green = you have enough, red = missing).
 */
public class BenchMenu extends ChestMenu {
    private static final int PAGE_SIZE = 45;
    private final SimpleContainer view;
    private final Player owner;
    private int page = 0;

    public BenchMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(54));
    }

    private BenchMenu(int containerId, Inventory inventory, SimpleContainer view) {
        super(MenuType.GENERIC_9x6, containerId, inventory, view, 6);
        this.view = view;
        this.owner = inventory.player;
        refresh();
    }

    private static Item itemOf(String name) {
        return BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("minecraft", name));
    }

    private static Component plain(String text, ChatFormatting color) {
        return Component.literal(text).withStyle(s -> s.withColor(color).withItalic(false));
    }

    private static int count(Player player, Item item) {
        Inventory inv = player.getInventory();
        int n = 0;
        for (int i = 0; i < Inventory.INVENTORY_SIZE; i++) {
            ItemStack s = inv.getItem(i);
            if (s.is(item)) n += s.getCount();
        }
        return n;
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

    private ItemStack filler() {
        ItemStack pane = new ItemStack(Items.BLACK_STAINED_GLASS_PANE);
        pane.set(DataComponents.CUSTOM_NAME, Component.literal(" "));
        return pane;
    }

    private ItemStack button(Item item, String text) {
        ItemStack s = new ItemStack(item);
        s.set(DataComponents.CUSTOM_NAME, plain(text, ChatFormatting.YELLOW));
        return s;
    }

    private void refresh() {
        List<ArmorSets.ArmorSet> sets = new ArrayList<>(ArmorSets.SETS.values());
        for (int slot = 0; slot < PAGE_SIZE; slot++) {
            int index = page * PAGE_SIZE + slot;
            if (index >= sets.size()) {
                view.setItem(slot, ItemStack.EMPTY);
                continue;
            }
            ArmorSets.ArmorSet set = sets.get(index);
            ItemStack stack = new ItemStack(ModBlocks.BOX_ITEMS.get(set.id()).get());
            List<Component> lore = new ArrayList<>();
            lore.add(plain("Armor set: helmet, chestplate, leggings, boots", ChatFormatting.GRAY));
            lore.add(plain("Materials:", ChatFormatting.GOLD));
            for (ArmorSets.Cost c : set.costs()) {
                Item item = itemOf(c.item());
                boolean ok = count(owner, item) >= c.count();
                lore.add(plain((ok ? "\u2714 " : "\u2716 ") + c.count() + "x " + new ItemStack(item).getHoverName().getString(),
                        ok ? ChatFormatting.GREEN : ChatFormatting.RED));
            }
            lore.add(plain("Click to craft", ChatFormatting.YELLOW));
            stack.set(DataComponents.LORE, new ItemLore(lore));
            view.setItem(slot, stack);
        }
        for (int slot = PAGE_SIZE; slot < 54; slot++) view.setItem(slot, filler());
        if (page > 0) view.setItem(45, button(Items.ARROW, "Previous page"));
        if ((page + 1) * PAGE_SIZE < sets.size()) view.setItem(53, button(Items.ARROW, "Next page"));
    }

    private void craft(ServerPlayer player, ArmorSets.ArmorSet set) {
        boolean free = player.getAbilities().instabuild;
        if (!free) {
            for (ArmorSets.Cost c : set.costs()) {
                if (count(player, itemOf(c.item())) < c.count()) {
                    player.displayClientMessage(Component.literal("You are missing materials for the " + set.name() + " set.")
                            .withStyle(ChatFormatting.RED), true);
                    player.level().playSound(null, player.blockPosition(), SoundEvents.VILLAGER_NO, SoundSource.BLOCKS, 1.0F, 1.0F);
                    return;
                }
            }
            for (ArmorSets.Cost c : set.costs()) take(player, itemOf(c.item()), c.count());
        }
        ItemStack box = new ItemStack(ModBlocks.BOX_ITEMS.get(set.id()).get());
        if (!player.getInventory().add(box)) player.drop(box, false);
        player.displayClientMessage(Component.literal("Crafted: " + set.name() + " Armor Box").withStyle(ChatFormatting.GREEN), true);
        player.level().playSound(null, player.blockPosition(), SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.8F, 1.2F);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId >= 0 && slotId < 54) {                       // clicks on the bench window itself
            if (player instanceof ServerPlayer sp && clickType == ClickType.PICKUP) {
                List<ArmorSets.ArmorSet> sets = new ArrayList<>(ArmorSets.SETS.values());
                if (slotId == 45 && page > 0) page--;
                else if (slotId == 53 && (page + 1) * PAGE_SIZE < sets.size()) page++;
                else if (slotId < PAGE_SIZE) {
                    int index = page * PAGE_SIZE + slotId;
                    if (index < sets.size()) craft(sp, sets.get(index));
                }
                refresh();
            }
            setCarried(ItemStack.EMPTY);
            sendAllDataToRemote();
            return;
        }
        super.clicked(slotId, button, clickType, player);
        if (player instanceof ServerPlayer) {                   // keep the green/red lines up to date
            refresh();
            sendAllDataToRemote();
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;                                  // no shift-click into the bench
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return false;
    }
}
