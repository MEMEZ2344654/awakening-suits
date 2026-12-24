package com.awakeningsuits;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;

/** Registers the bundled "Ghast Dynasty Dragon" resource pack. Players switch it on in Options > Resource Packs. */
public class ModPacks {
    public static void addPacks(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            event.addPackFinders(
                    Identifier.fromNamespaceAndPath(AwakeningSuits.MODID, "resourcepacks/ghast_dynasty_dragon"),
                    PackType.CLIENT_RESOURCES,
                    Component.literal("Ghast Dynasty Dragon"),
                    PackSource.BUILT_IN,
                    false,                    // not forced on: the player enables it
                    Pack.Position.TOP);
        }
    }
}
