package dev.abykov.sleeptracker.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public record SleepSession(
        LocalDateTime start,
        LocalDateTime end,
        SleepQuality quality
) {
    public SleepSession {
        Objects.requireNonNull(start);
        Objects.requireNonNull(end);
        Objects.requireNonNull(quality);

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException(
                    "Sleep session end must be after start."
            );
        }
    }

    public long durationInMinutes() {
        return Duration.between(start, end).toMinutes();
    }

    public boolean intersects(
            LocalDateTime intervalStart,
            LocalDateTime intervalEnd
    ) {
        return start.isBefore(intervalEnd) && end.isAfter(intervalStart);
    }

    public boolean isNightSleep() {
        return start.toLocalDate().isBefore(end.toLocalDate()) || end.getHour() <= 6;
    }
}
