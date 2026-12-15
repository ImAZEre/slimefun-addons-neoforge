package io.github.imazere.geneticchickengineering.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.minecraft.nbt.CompoundTag;

import io.github.imazere.geneticchickengineering.chicken.GceChickenCodec;
import io.github.imazere.geneticchickengineering.chicken.GceChickenEntityGenetics;
import io.github.imazere.geneticchickengineering.genetics.Dna;

class GcePocketGeneticsTest {
    @Test
    void capturePreservesKnownEntityDna() {
        Dna known = new Dna(63);
        CompoundTag tag = new CompoundTag();
        GceChickenEntityGenetics.writeStateToPersistent(
                tag, new GceChickenCodec.State(known, false, 3.5d));

        GceChickenCodec.State fromTag = GceChickenEntityGenetics.stateFromPersistentTag(tag);
        assertEquals(63, fromTag.dna().getTyping());
        assertFalse(fromTag.baby());
        assertEquals(3.5d, fromTag.health(), 0.01d);

        var pocket =
                GceChickenCodec.write(
                        GceChickenCodec.freshCapture(1),
                        new GceChickenCodec.State(fromTag.dna(), fromTag.baby(), fromTag.health()));
        assertEquals(63, GceChickenCodec.read(pocket).dna().getTyping());
    }

    @Test
    void releaseAndRecaptureRoundTripViaPersistentTag() {
        Dna original = new Dna(41);
        original.learn();
        GceChickenCodec.State state = new GceChickenCodec.State(original, true, 2.25d);
        var pocket = GceChickenCodec.withDna(state.dna(), state.baby(), state.health(), 1);
        GceChickenCodec.State decoded = GceChickenCodec.read(pocket);

        CompoundTag entityData = new CompoundTag();
        GceChickenEntityGenetics.writeStateToPersistent(entityData, decoded);
        GceChickenCodec.State roundTrip = GceChickenEntityGenetics.stateFromPersistentTag(entityData);

        assertEquals(decoded.dna().getTyping(), roundTrip.dna().getTyping());
        assertEquals(decoded.dna().getStateString(), roundTrip.dna().getStateString());
        assertEquals(decoded.baby(), roundTrip.baby());
        assertEquals(decoded.health(), roundTrip.health(), 0.05d);
    }

    @Test
    void wildEntityWithoutTagUsesNewDna() {
        CompoundTag empty = new CompoundTag();
        GceChickenCodec.State wild = GceChickenEntityGenetics.stateFromPersistentTag(empty);
        assertFalse(wild.dna().isKnown());

        var typed =
                GceChickenCodec.withDna(new Dna(15), false, GceChickenCodec.DEFAULT_HEALTH, 1);
        assertNotEquals(
                GceChickenCodec.read(typed).dna().getStateString(),
                wild.dna().getStateString());
    }
}