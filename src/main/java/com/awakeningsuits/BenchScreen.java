package com.awakeningsuits;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * The Armor Crafting Bench window: set list on the left, details + materials + "Craft Set" on the right.
 * Clicking Craft sends a menu-button click to the server (BenchMenu#clickMenuButton).
 */
public class BenchScreen extends Screen implements MenuAccess<BenchMenu> {
    private static final int W = 360, H = 204, ROWS = 6;
    private final BenchMenu menu;
    private final List<ArmorSets.ArmorSet> sets = new ArrayList<>(ArmorSets.SETS.values());
    private int selected = 0;
    private int scroll = 0;
    private int left, top;
    private Button craftButton;

    public BenchScreen(BenchMenu menu, Inventory inventory, Component title) {
        super(title);
        this.menu = menu;
    }

    @Override
    public BenchMenu getMenu() {
        return menu;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void onClose() {
        if (this.minecraft != null && this.minecraft.player != null) this.minecraft.player.closeContainer();
    }

    @Override
    protected void init() {
        left = (this.width - W) / 2;
        top = (this.height - H) / 2;
        for (int r = 0; r < ROWS; r++) {
            int index = scroll + r;
            if (index >= sets.size()) break;
            final int pick = index;
            Component label = Component.literal(sets.get(index).name()).withStyle(s -> s.withColor(pick == selected ? 0xFFD24A : 0xFFFFFF));
            this.addRenderableWidget(Button.builder(label, b -> {
                selected = pick;
                this.rebuildWidgets();
            }).bounds(left + 30, top + 31 + r * 22, 98, 20).build());
        }
        this.addRenderableWidget(Button.builder(Component.literal("Up"), b -> {
            if (scroll > 0) { scroll--; this.rebuildWidgets(); }
        }).bounds(left + 6, top + H - 30, 58, 18).build());
        this.addRenderableWidget(Button.builder(Component.literal("Down"), b -> {
            if (scroll + ROWS < sets.size()) { scroll++; this.rebuildWidgets(); }
        }).bounds(left + 68, top + H - 30, 58, 18).build());
        craftButton = this.addRenderableWidget(Button.builder(Component.literal("Craft Set"), b -> {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick(menu.containerId, selected);
        }).bounds(left + W - 8 - 160, top + H - 28, 160, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("X"), b -> this.onClose())
                .bounds(left + W - 22, top + 6, 16, 16).build());
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(g, mouseX, mouseY, partialTick);
        g.fill(left - 2, top - 2, left + W + 2, top + H + 2, 0xFF000000);
        g.fill(left, top, left + W, top + H, 0xFF3A3A3F);
        g.fill(left + 4, top + 28, left + 132, top + H - 36, 0xFF1B1C20);
        g.fill(left + 136, top + 28, left + W - 4, top + H - 36, 0xFF202226);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        ArmorSets.ArmorSet set = sets.get(selected);
        if (this.minecraft != null && this.minecraft.player != null) craftButton.active = ArmorCrafting.canCraft(this.minecraft.player, set);
        super.render(g, mouseX, mouseY, partialTick);

        g.drawString(this.font, Component.literal("Armor Crafting Bench"), left + 10, top + 11, 0xFFFFFFFF);

        // set icons next to each list entry
        for (int r = 0; r < ROWS; r++) {
            int index = scroll + r;
            if (index >= sets.size()) break;
            g.renderItem(new ItemStack(ModItems.PIECES.get(sets.get(index).id()).get(0).get()), left + 9, top + 33 + r * 22);
        }

        // details
        int x = left + 142, y = top + 34;
        g.drawString(this.font, Component.literal(set.name() + " Armor Set"), x, y, 0xFFFFD24A);
        g.drawString(this.font, Component.literal("Helmet, chestplate, leggings, boots"), x, y + 12, 0xFFAAAAAA);

        int gx = x, gy = y + 26;
        for (int i = 0; i < 6; i++) {
            int sx = gx + (i % 3) * 22, sy = gy + (i / 3) * 22;
            g.fill(sx, sy, sx + 20, sy + 20, 0xFF8B8B8B);
            g.fill(sx + 1, sy + 1, sx + 19, sy + 19, 0xFF373737);
        }
        for (int i = 0; i < set.costs().size() && i < 6; i++) {
            ArmorSets.Cost c = set.costs().get(i);
            int sx = gx + (i % 3) * 22 + 2, sy = gy + (i / 3) * 22 + 2;
            g.renderItem(new ItemStack(ArmorCrafting.itemOf(c.item())), sx, sy);
            String n = String.valueOf(c.count());
            g.drawString(this.font, n, sx + 17 - this.font.width(n), sy + 9, 0xFFFFFFFF);
        }
        g.drawString(this.font, Component.literal("->"), gx + 72, gy + 17, 0xFFFFFFFF);
        int rx = gx + 90, ry = gy + 9;
        g.fill(rx, ry, rx + 26, ry + 26, 0xFF8B8B8B);
        g.fill(rx + 1, ry + 1, rx + 25, ry + 25, 0xFF373737);
        g.renderItem(new ItemStack(ModBlocks.BOX_ITEMS.get(set.id()).get()), rx + 5, ry + 5);

        // requirements
        int qy = gy + 52;
        g.drawString(this.font, Component.literal("Requirements:"), x, qy, 0xFFFFFFFF);
        for (int i = 0; i < set.costs().size(); i++) {
            ArmorSets.Cost c = set.costs().get(i);
            Item item = ArmorCrafting.itemOf(c.item());
            int have = this.minecraft != null && this.minecraft.player != null ? ArmorCrafting.count(this.minecraft.player, item) : 0;
            boolean ok = have >= c.count() || (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.getAbilities().instabuild);
            String line = c.count() + "x " + new ItemStack(item).getHoverName().getString() + "  (" + have + "/" + c.count() + ")";
            g.drawString(this.font, Component.literal(line), x, qy + 11 + i * 10, ok ? 0xFF7CFF7C : 0xFFFF6B6B);
        }
    }
}
