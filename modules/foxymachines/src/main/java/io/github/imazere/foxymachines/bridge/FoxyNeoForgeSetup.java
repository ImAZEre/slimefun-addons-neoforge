package io.github.imazere.foxymachines.bridge;

import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.neoforge.common.world.chunk.TicketController;

import io.github.imazere.foxymachines.FoxyMachines;

public final class FoxyNeoForgeSetup {
    public static final TicketController CHUNK_LOADER_CONTROLLER =
            new TicketController(Identifier.fromNamespaceAndPath(FoxyMachines.MOD_ID, "chunk_loader"));

    private FoxyNeoForgeSetup() {}

    public static void registerChunkTickets(RegisterTicketControllersEvent event) {
        event.register(CHUNK_LOADER_CONTROLLER);
    }
}