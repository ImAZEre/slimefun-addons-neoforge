package io.github.imazere.galactifun.bridge;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandSourceStack;

class GalactifunCommandsTest {
    @Test
    void registersGalactifunRoot() {
        CommandDispatcher<CommandSourceStack> dispatcher = new CommandDispatcher<>();
        GalactifunCommands.register(dispatcher);
        assertNotNull(dispatcher.getRoot().getChild("galactifun"));
    }
}