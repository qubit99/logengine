package logengine;

import java.util.Objects;

public final class LogEntry {
    private final long timestampMs;
    private final LogLevel level;
    private final String message;

    public LogEntry(long timestampMs, LogLevel level, String message) {
        this.timestampMs = timestampMs;
        this.level = Objects.requireNonNull(level, "level");
        this.message = Objects.requireNonNull(message, "message");
    }

    public long timestampMs() {
        return timestampMs;
    }

    public LogLevel level() {
        return level;
    }

    public String message() {
        return message;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LogEntry)) return false;
        LogEntry that = (LogEntry) o;
        return timestampMs == that.timestampMs &&
                level == that.level &&
                message.equals(that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestampMs, level, message);
    }

    @Override
    public String toString() {
        return "LogEntry{" +
                "timestampMs=" + timestampMs +
                ", level=" + level +
                ", message='" + message + '\'' +
                '}';
    }
}
