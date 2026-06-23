package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.analysis.metrics.SessionCountMetric;
import dev.abykov.sleeptracker.model.SleepSession;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SessionCountMetricTest {

    private final SessionCountMetric metric = new SessionCountMetric();

    @Test
    void givenSleepSessions_whenAnalyze_thenReturnSessionCount() {
        List<SleepSession> sessions = List.of(
                session(),
                session(),
                session()
        );
        assertEquals(
                3,
                metric.analyze(sessions).value()
        );
    }

    @Test
    void givenEmptySessions_whenAnalyze_thenReturnZeroSessionCount() {
        List<SleepSession> sessions = List.of();

        assertEquals(
                0,
                metric.analyze(sessions).value()
        );
    }
}
