package io.github.imazere.supreme.gametest;

import java.util.function.Consumer;

import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import io.github.imazere.supreme.Supreme;

public final class SupremeGameTestRegistration {
    private SupremeGameTestRegistration() {}

    public static void registerGameTests(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment =
                event.registerEnvironment(Identifier.fromNamespaceAndPath(Supreme.MOD_ID, "parity"), new TestEnvironmentDefinition.AllOf());

        register(
                event,
                environment,
                "independent_production_bar",
                SupremeBeProductionProofs::runIndependentProductionBar,
                100000);
    }

    private static void register(
            RegisterGameTestsEvent event,
            Holder<TestEnvironmentDefinition<?>> environment,
            String path,
            Consumer<GameTestHelper> runner,
            int maxTicks) {
        TestData<Holder<TestEnvironmentDefinition<?>>> data =
                new TestData<>(environment, Identifier.withDefaultNamespace("empty"), maxTicks, 20, true);
        event.registerTest(
                Identifier.fromNamespaceAndPath(Supreme.MOD_ID, path),
                new SupremeInlineGameTestInstance(data, runner));
    }
}