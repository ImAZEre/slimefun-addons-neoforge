package io.github.imazere.supreme.gametest;

import java.util.function.Consumer;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;

/** Runtime GameTest that invokes a Java consumer (no {@link net.minecraft.core.registries.Registries#TEST_FUNCTION} entry). */
final class SupremeInlineGameTestInstance extends GameTestInstance {
    private final Consumer<GameTestHelper> runner;

    SupremeInlineGameTestInstance(
            TestData<Holder<TestEnvironmentDefinition<?>>> info, Consumer<GameTestHelper> runner) {
        super(info);
        this.runner = runner;
    }

    @Override
    public void run(GameTestHelper helper) {
        runner.accept(helper);
    }

    @Override
    public MapCodec<? extends GameTestInstance> codec() {
        throw new UnsupportedOperationException("Supreme inline parity tests are registered at runtime only");
    }

    @Override
    protected MutableComponent typeDescription() {
        return Component.literal("supreme_inline");
    }
}