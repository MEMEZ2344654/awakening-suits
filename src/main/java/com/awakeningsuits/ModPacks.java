package com.awakeningsuits;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;

/**
 * Registers the bundled "Ghast Dynasty Dragon" resource packs (four color versions).
 * Players switch ONE of them on in Options > Resource Packs. They need Entity Model Features + Entity Texture Features.
 */
public class ModPacks {
    private static void add(AddPackFindersEvent event, String folder, String title) {
        event.addPackFinders(
                Identifier.fromNamespaceAndPath(AwakeningSuits.MODID, "resourcepacks/" + folder),
                PackType.CLIENT_RESOURCES,
                Component.literal(title),
                PackSource.BUILT_IN,
                false,                    // not forced on: the player enables it
                Pack.Position.TOP);
    }

    public static void addPacks(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            add(event, "ghast_dynasty_dragon", "Dragon - Azure (Blue)");
            add(event, "ghast_dynasty_dragon_crimson", "Dragon - Crimson & Tan");
            add(event, "ghast_dynasty_dragon_void", "Dragon - Void (Black & Purple)");
            add(event, "ghast_dynasty_dragon_venom", "Dragon - Venom (Black & Green)");
        }
    }
}
