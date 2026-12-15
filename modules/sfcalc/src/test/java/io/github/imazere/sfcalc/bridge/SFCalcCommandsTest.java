package io.github.imazere.sfcalc.bridge;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandSourceStack;

class SFCalcCommandsTest {
    @Test
    void registersSfcalcRootWithItemArgument() {
        CommandDispatcher<CommandSourceStack> dispatcher = new CommandDispatcher<>();
        SFCalcCommands.register(dispatcher);
        assertNotNull(dispatcher.getRoot().getChild("sfcalc"));
        assertNotNull(dispatcher.getRoot().getChild("sfcalc").getChild("item"));
    }
}