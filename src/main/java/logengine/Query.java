package logengine;

import java.util.Optional;

public final class Query {
    private final Optional<LogLevel> level;
    private final Optional<String> contains;
    private final Optional<Long> startTsInclusive;
    private final Optional<Long> endTsInclusive;

    private Query(Optional<LogLevel> level,
                  Optional<String> contains,
                  Optional<Long> startTsInclusive,
                  Optional<Long> endTsInclusive) {
        this.level = level;
        this.contains = contains;
        this.startTsInclusive = startTsInclusive;
        this.endTsInclusive = endTsInclusive;
    }

    public Optional<LogLevel> level() {
        return level;
    }

    public Optional<String> contains() {
        return contains;
    }

    public Optional<Long> startTsInclusive() {
        return startTsInclusive;
    }

    public Optional<Long> endTsInclusive() {
        return endTsInclusive;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private LogLevel level;
        private String contains;
        private Long start;
        private Long end;

        public Builder level(LogLevel level) {
            this.level = level;
            return this;
        }

        public Builder contains(String contains) {
            this.contains = contains;
            return this;
        }

        public Builder startTsInclusive(Long start) {
            this.start = start;
            return this;
        }

        public Builder endTsInclusive(Long end) {
            this.end = end;
            return this;
        }

        public Query build() {
            return new Query(
                    Optional.ofNullable(level),
                    Optional.ofNullable(contains),
                    Optional.ofNullable(start),
                    Optional.ofNullable(end)
            );
        }
    }
}
