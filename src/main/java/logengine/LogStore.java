package logengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class LogStore {

    private final List<LogEntry> entries = new ArrayList<>();

    public void append(long timestampMs, LogLevel level, String message) {
        // TODO:
        // - level and message must be non-null
        // - message may be empty but not null
        // - append to entries
        throw new UnsupportedOperationException("TODO");
    }

    public List<LogEntry> query(Query q) {
        Objects.requireNonNull(q, "q");

        // TODO:
        // - If start > end → empty
        // - Apply optional filters
        // - contains == "" behaves like no filter
        // - Preserve insertion order
        // - Return immutable list
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        return entries.size();
    }
}
