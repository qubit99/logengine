import logengine.LogEntry;
import logengine.LogLevel;
import logengine.LogStore;
import logengine.Query;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LogStoreTest {

    @Test
    void append_increasesSize_andStoresData() {
        LogStore store = new LogStore();

        store.append(1000L, LogLevel.INFO, "boot");
        store.append(1001L, LogLevel.ERROR, "boom");

        assertEquals(2, store.size());

        List<LogEntry> all = store.query(Query.builder().build());
        assertEquals(2, all.size());
        assertEquals(new LogEntry(1000L, LogLevel.INFO, "boot"), all.get(0));
        assertEquals(new LogEntry(1001L, LogLevel.ERROR, "boom"), all.get(1));
    }

    @Test
    void query_filtersByLevel_only() {
        LogStore store = seed();

        List<LogEntry> out =
                store.query(Query.builder().level(LogLevel.ERROR).build());

        assertEquals(Arrays.asList(
                new LogEntry(1003L, LogLevel.ERROR, "disk full"),
                new LogEntry(1006L, LogLevel.ERROR, "panic: null")
        ), out);
    }

    @Test
    void query_filtersByContains_only_caseSensitive() {
        LogStore store = seed();

        List<LogEntry> out =
                store.query(Query.builder().contains("user=").build());

        assertEquals(Arrays.asList(
                new LogEntry(1002L, LogLevel.INFO, "login user=42"),
                new LogEntry(1005L, LogLevel.WARN, "slow query user=42")
        ), out);

        assertTrue(
                store.query(Query.builder().contains("Panic").build()).isEmpty()
        );
    }

    @Test
    void query_filtersByTimeRange_inclusiveBounds() {
        LogStore store = seed();

        List<LogEntry> out =
                store.query(Query.builder()
                        .startTsInclusive(1002L)
                        .endTsInclusive(1004L)
                        .build());

        assertEquals(Arrays.asList(
                new LogEntry(1002L, LogLevel.INFO, "login user=42"),
                new LogEntry(1003L, LogLevel.ERROR, "disk full"),
                new LogEntry(1004L, LogLevel.DEBUG, "gc")
        ), out);
    }

    @Test
    void query_startGreaterThanEnd_returnsEmpty() {
        LogStore store = seed();

        assertTrue(
                store.query(Query.builder()
                        .startTsInclusive(2000L)
                        .endTsInclusive(1000L)
                        .build()).isEmpty()
        );
    }

    @Test
    void query_returnsImmutableList() {
        LogStore store = seed();

        List<LogEntry> out =
                store.query(Query.builder().level(LogLevel.INFO).build());

        assertThrows(UnsupportedOperationException.class,
                () -> out.add(new LogEntry(1L, LogLevel.INFO, "x")));
    }

    @Test
    void append_rejectsNulls() {
        LogStore store = new LogStore();
        assertThrows(NullPointerException.class,
                () -> store.append(1L, null, "x"));
        assertThrows(NullPointerException.class,
                () -> store.append(1L, LogLevel.INFO, null));
    }

    private static LogStore seed() {
        LogStore s = new LogStore();
        s.append(1000L, LogLevel.INFO, "boot");
        s.append(1001L, LogLevel.DEBUG, "init");
        s.append(1002L, LogLevel.INFO, "login user=42");
        s.append(1003L, LogLevel.ERROR, "disk full");
        s.append(1004L, LogLevel.DEBUG, "gc");
        s.append(1005L, LogLevel.WARN, "slow query user=42");
        s.append(1006L, LogLevel.ERROR, "panic: null");
        return s;
    }


    // ===== Phase 2: Bonus tests (commented out initially) =====

// @Test
// void queryCount_matchesQuerySize_forVariousFilters() {
//     LogStore store = seed();
//
//     Query q1 = Query.builder().build();
//     assertEquals(store.query(q1).size(), store.queryCount(q1));
//
//     Query q2 = Query.builder()
//             .level(LogLevel.ERROR)
//             .build();
//     assertEquals(store.query(q2).size(), store.queryCount(q2));
//
//     Query q3 = Query.builder()
//             .contains("user=42")
//             .build();
//     assertEquals(store.query(q3).size(), store.queryCount(q3));
//
//     Query q4 = Query.builder()
//             .startTsInclusive(1002L)
//             .endTsInclusive(1005L)
//             .build();
//     assertEquals(store.query(q4).size(), store.queryCount(q4));
//
//     Query q5 = Query.builder()
//             .level(LogLevel.WARN)
//             .contains("user=42")
//             .startTsInclusive(0L)
//             .endTsInclusive(2000L)
//             .build();
//     assertEquals(store.query(q5).size(), store.queryCount(q5));
// }

    // @Test
// void queryCount_handlesEdgeCasesCorrectly() {
//     LogStore store = seed();
//
//     // start > end → 0
//     assertEquals(0, store.queryCount(
//             Query.builder()
//                     .startTsInclusive(2000L)
//                     .endTsInclusive(1000L)
//                     .build()
//     ));
//
//     // empty contains behaves like no filter
//     assertEquals(
//             store.queryCount(Query.builder().build()),
//             store.queryCount(Query.builder().contains("").build())
//     );
//
//     // no mutation
//     int before = store.size();
//     store.queryCount(Query.builder().level(LogLevel.INFO).build());
//     assertEquals(before, store.size());
// }


}
