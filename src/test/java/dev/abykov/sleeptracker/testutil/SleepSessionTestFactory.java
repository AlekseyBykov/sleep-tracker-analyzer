package dev.abykov.sleeptracker.testutil;

import dev.abykov.sleeptracker.model.SleepQuality;
import dev.abykov.sleeptracker.model.SleepSession;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class SleepSessionTestFactory {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");


    private SleepSessionTestFactory() {
    }

    public static SleepSession session(
            long durationMinutes,
            SleepQuality quality
    ) {
        LocalDateTime start = LocalDateTime.of(
                2025,
                10,
                1,
                22,
                0
        );

        return new SleepSession(
                start,
                start.plusMinutes(durationMinutes),
                quality
        );
    }

    public static SleepSession session() {
        return session(480, SleepQuality.GOOD);
    }

    public static SleepSession session(String start, String end) {
        return session(start, end, SleepQuality.GOOD);
    }

    private static SleepSession session(
            String start,
            String end,
            SleepQuality quality
    ) {
        return new SleepSession(
                LocalDateTime.parse(start, FORMATTER),
                LocalDateTime.parse(end, FORMATTER),
                quality
        );
    }
}
