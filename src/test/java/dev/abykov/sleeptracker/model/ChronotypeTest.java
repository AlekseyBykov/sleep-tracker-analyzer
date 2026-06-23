package dev.abykov.sleeptracker.model;

import org.junit.jupiter.api.Test;

import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ChronotypeTest {

    @Test
    void givenOwlSession_whenClassify_thenReturnOwl() {
        SleepSession session = session(
                "01.10.25 23:01",
                "02.10.25 09:01"
        );

        assertEquals(
                Chronotype.OWL,
                Chronotype.classify(session)
        );
    }

    @Test
    void givenLarkSession_whenClassify_thenReturnLark() {
        SleepSession session = session(
                "01.10.25 21:59",
                "02.10.25 06:59"
        );

        assertEquals(
                Chronotype.LARK,
                Chronotype.classify(session)
        );
    }

    @Test
    void givenIntermediateSession_whenClassify_thenReturnPigeon() {
        SleepSession session = session(
                "01.10.25 22:30",
                "02.10.25 08:00"
        );

        assertEquals(
                Chronotype.PIGEON,
                Chronotype.classify(session)
        );
    }

    @Test
    void givenBoundaryValues_whenClassify_thenReturnPigeon() {
        SleepSession session = session(
                "01.10.25 23:00",
                "02.10.25 09:00"
        );

        assertEquals(
                Chronotype.PIGEON,
                Chronotype.classify(session)
        );
    }
}
