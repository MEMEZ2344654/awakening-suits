package com.awakeningsuits;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

/** Server side of the bench: no slots, just "craft set number N" button clicks sent by the screen. */
public class BenchMenu extends AbstractContainerMenu {
    public BenchMenu(int containerId, Inventory inventory) {
        super(ModMenus.BENCH.get(), containerId);
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        List<ArmorSets.ArmorSet> sets = new ArrayList<>(ArmorSets.SETS.values());
        if (id >= 0 && id < sets.size() && player instanceof ServerPlayer sp) {
            ArmorCrafting.craft(sp, sets.get(id));
            return true;
        }
        return false;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
