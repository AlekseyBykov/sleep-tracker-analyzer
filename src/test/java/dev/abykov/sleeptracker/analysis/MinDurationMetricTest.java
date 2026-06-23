package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.analysis.metrics.MinDurationMetric;
import dev.abykov.sleeptracker.model.SleepSession;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.abykov.sleeptracker.model.SleepQuality.*;
import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MinDurationMetricTest {

    private final MinDurationMetric metric = new MinDurationMetric();

    @Test
    void givenSleepSessions_whenAnalyze_thenReturnMinimumDuration() {
        List<SleepSession> sessions = List.of(
                session(480, GOOD),
                session(300, NORMAL),
                session(600, BAD)
        );

        Long result = metric.analyze(sessions).value();

        assertEquals(300L, result);
    }

    @Test
    void givenEmptySessions_whenAnalyze_thenReturnZeroMinimumDuration() {
        List<SleepSession> sessions = List.of();

        Long result = metric.analyze(sessions).value();

        assertEquals(0L, result);
    }
}
