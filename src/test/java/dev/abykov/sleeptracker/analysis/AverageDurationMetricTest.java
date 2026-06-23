package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.analysis.metrics.AverageDurationMetric;
import dev.abykov.sleeptracker.model.SleepSession;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.abykov.sleeptracker.model.SleepQuality.*;
import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AverageDurationMetricTest {

    private final AverageDurationMetric metric = new AverageDurationMetric();

    @Test
    void givenSleepSessions_whenAnalyze_thenReturnAverageDuration() {
        List<SleepSession> sessions = List.of(
                session(480, GOOD),
                session(300, NORMAL),
                session(600, BAD)
        );

        Double result = metric.analyze(sessions).value();

        assertEquals(460.0, result);
    }

    @Test
    void givenEmptySessions_whenAnalyze_thenReturnZeroAverageDuration() {
        List<SleepSession> sessions = List.of();

        Double result = metric.analyze(sessions).value();

        assertEquals(0.0, result);
    }
}
