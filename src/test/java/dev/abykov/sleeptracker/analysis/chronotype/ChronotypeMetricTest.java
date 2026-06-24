package dev.abykov.sleeptracker.analysis.chronotype;

import dev.abykov.sleeptracker.model.Chronotype;
import dev.abykov.sleeptracker.model.SleepSession;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ChronotypeMetricTest {

    private final ChronotypeMetric metric = new ChronotypeMetric();

    @Test
    void givenNoNightSessions_whenAnalyze_thenReturnUnknown() {
        List<SleepSession> sessions = List.of(
                session(
                        "03.10.25 14:00",
                        "03.10.25 15:00"
                )
        );

        assertEquals(
                Chronotype.UNKNOWN,
                metric.analyze(sessions).value()
        );
    }

    @Test
    void givenMoreOwlNights_whenAnalyze_thenReturnOwl() {
        List<SleepSession> sessions = List.of(
                session(
                        "01.10.25 23:30",
                        "02.10.25 09:30"
                ),
                session(
                        "02.10.25 23:20",
                        "03.10.25 09:10"
                ),
                session(
                        "03.10.25 21:30",
                        "04.10.25 06:30"
                )
        );

        assertEquals(
                Chronotype.OWL,
                metric.analyze(sessions).value()
        );
    }

    @Test
    void givenMoreLarkNights_whenAnalyze_thenReturnLark() {
        List<SleepSession> sessions = List.of(
                session(
                        "01.10.25 21:30",
                        "02.10.25 06:30"
                ),
                session(
                        "02.10.25 21:45",
                        "03.10.25 06:45"
                ),
                session(
                        "03.10.25 23:30",
                        "04.10.25 09:30"
                )
        );

        assertEquals(
                Chronotype.LARK,
                metric.analyze(sessions).value()
        );
    }

    @Test
    void givenTieBetweenChronotypes_whenAnalyze_thenReturnPigeon() {
        List<SleepSession> sessions = List.of(
                session(
                        "01.10.25 23:30",
                        "02.10.25 09:30"
                ),
                session(
                        "02.10.25 21:30",
                        "03.10.25 06:30"
                )
        );

        assertEquals(
                Chronotype.PIGEON,
                metric.analyze(sessions).value()
        );
    }
}
