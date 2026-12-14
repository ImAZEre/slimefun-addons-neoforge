package io.github.imazere.dynatech.network;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Caller-owned mixed payloads for paired tesseract wireless endpoints. */
public final class DynaTesseractTransferBuffers {
    private final Map<UUID, AtomicLong> buffers = new ConcurrentHashMap<>();

    public long deposit(UUID endpointId, long amount) {
        if (amount <= 0) {
            return 0L;
        }
        return buffer(endpointId).addAndGet(amount);
    }

    public long bufferOf(UUID endpointId) {
        AtomicLong value = buffers.get(Objects.requireNonNull(endpointId, "endpointId"));
        return value == null ? 0L : value.get();
    }

    public long pull(UUID fromId, UUID toId, long max) {
        if (max <= 0) {
            return 0L;
        }
        AtomicLong source = buffers.get(fromId);
        if (source == null) {
            return 0L;
        }
        long available = Math.min(max, source.get());
        if (available <= 0) {
            return 0L;
        }
        source.addAndGet(-available);
        buffer(toId).addAndGet(available);
        return available;
    }

    private AtomicLong buffer(UUID endpointId) {
        return buffers.computeIfAbsent(endpointId, id -> new AtomicLong());
    }
}