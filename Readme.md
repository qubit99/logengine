# Log Engine – Machine Coding Exercise

## Overview
You are given a partially implemented **in-memory log query engine**.  
Some methods are intentionally left incomplete and **unit tests are failing**.

Your task is to **complete the implementation so that all tests pass**.

This exercise is designed to evaluate:
- Code correctness
- Clean implementation
- Edge-case handling
- Ability to understand requirements from tests

You may use the internet for **Java syntax and documentation**, but **LLMs are not allowed**.

---

## Problem Statement

Implement a simple log engine that:
1. Stores log entries in memory
2. Supports querying logs using optional filters
3. Preserves insertion order in query results

---

## Provided Components

### LogEntry
Represents a single log record:
- `timestampMs` – timestamp in milliseconds
- `level` – log level (`DEBUG`, `INFO`, `WARN`, `ERROR`)
- `message` – log message

### Query
Represents a query with optional filters:
- `level` – exact match on log level
- `contains` – substring match on message (case-sensitive)
- `startTsInclusive` – start timestamp (inclusive)
- `endTsInclusive` – end timestamp (inclusive)

All filters are optional and may be combined.

### LogStore (to implement)
Stores logs and executes queries.

---

## Requirements

### append(...)
- Adds a log entry to the store
- Must reject `null` values for:
    - `level`
    - `message`
- Must preserve insertion order

### query(...)
Must return all log entries that satisfy **all provided filters**:

#### Filters
- **Level**: exact match
- **Contains**:
    - Case-sensitive substring match
    - If empty string (`""`), treat as *no filter*
- **Time range**:
    - Inclusive bounds
    - If `startTsInclusive > endTsInclusive`, return empty result

#### Result guarantees
- Results must preserve insertion order
- Returned list must be **immutable**
- If no filters are provided, return all logs

---

## Constraints

- Single-threaded implementation is sufficient
- Java 8 compatibility required
- No external libraries
- Optimize only if time permits; correctness first

---

## What You Need to Do

1. Open `LogStore.java`
2. Complete the `append` and `query` methods
3. Run:
   ```bash
   mvn test
## Phase 2: Bonus Feature – `queryCount`

Once all Phase 1 tests pass, implement the following **additional feature**.

### queryCount(Query q)

Add a new method to `LogStore`:

```java
int queryCount(Query q)
