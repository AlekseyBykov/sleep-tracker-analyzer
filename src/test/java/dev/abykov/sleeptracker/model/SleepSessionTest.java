package dev.abykov.sleeptracker.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static dev.abykov.sleeptracker.testutil.SleepSessionTestFactory.session;
import static org.junit.jupiter.api.Assertions.*;

class SleepSessionTest {

    @Test
    void givenEndBeforeStart_whenCreate_thenThrowException() {
        LocalDateTime start =
                LocalDateTime.of(2025, 10, 2, 8, 0);

        LocalDateTime end =
                LocalDateTime.of(2025, 10, 2, 7, 0);

        assertThrows(
                IllegalArgumentException.class,
                () -> new SleepSession(
                        start,
                        end,
                        SleepQuality.GOOD
                )
        );
    }

    @Test
    void givenValidSession_whenGetDuration_thenReturnMinutes() {
        SleepSession session = session(
                "01.10.25 23:00",
                "02.10.25 07:00"
        );

        assertEquals(
                480,
                session.durationInMinutes()
        );
    }

    @Test
    void givenOverlappingInterval_whenIntersects_thenReturnTrue() {
        SleepSession session = session(
                "01.10.25 23:00",
                "02.10.25 07:00"
        );

        assertTrue(
                session.intersects(
                        LocalDateTime.of(
                                2025,
                                10,
                                2,
                                0,
                                0
                        ),
                        LocalDateTime.of(
                                2025,
                                10,
                                2,
                                6,
                                0
                        )
                )
        );
    }

    @Test
    void givenNonOverlappingInterval_whenIntersects_thenReturnFalse() {
        SleepSession session = session(
                "01.10.25 23:00",
                "02.10.25 07:00"
        );

        assertFalse(
                session.intersects(
                        LocalDateTime.of(
                                2025,
                                10,
                                2,
                                8,
                                0
                        ),
                        LocalDateTime.of(
                                2025,
                                10,
                                2,
                                9,
                                0
                        )
                )
        );
    }

    @Test
    void givenSleepCrossingMidnight_whenCheckNightSleep_thenReturnTrue() {
        SleepSession session = session(
                "01.10.25 23:00",
                "02.10.25 07:00"
        );

        assertTrue(
                session.isNightSleep()
        );
    }

    @Test
    void givenSleepEndingBeforeSixAm_whenCheckNightSleep_thenReturnTrue() {
        SleepSession session = session(
                "05.10.25 01:00",
                "05.10.25 05:30"
        );

        assertTrue(
                session.isNightSleep()
        );
    }

    @Test
    void givenDaySleep_whenCheckNightSleep_thenReturnFalse() {
        SleepSession session = session(
                "05.10.25 14:00",
                "05.10.25 15:00"
        );

        assertFalse(
                session.isNightSleep()
        );
    }
}
