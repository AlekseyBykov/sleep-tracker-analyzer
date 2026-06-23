package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.analysis.metrics.BadQualityCountMetric;
import dev.abykov.sleeptracker.model.SleepSession;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.abykov.sleeptracker.model.SleepQuality.*;
import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BadQualityCountMetricTest {

    private final BadQualityCountMetric metric = new BadQualityCountMetric();

    @Test
    void givenSessionsWithBadQuality_whenAnalyze_thenReturnBadQualityCount() {
        List<SleepSession> sessions = List.of(
                session(480, GOOD),
                session(300, BAD),
                session(600, BAD),
                session(400, NORMAL)
        );

        Long result = metric.analyze(sessions).value();

        assertEquals(2L, result);
    }

    @Test
    void givenSessionsWithoutBadQuality_whenAnalyze_thenReturnZero() {
        List<SleepSession> sessions = List.of(
                session(480, GOOD),
                session(300, NORMAL)
        );

        Long result = metric.analyze(sessions).value();

        assertEquals(0L, result);
    }
}
