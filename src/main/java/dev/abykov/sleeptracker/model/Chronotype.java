package dev.abykov.sleeptracker.model;

import java.time.LocalTime;

public enum Chronotype {

    OWL,
    LARK,
    PIGEON,
    UNKNOWN;

    private static final LocalTime OWL_BEDTIME = LocalTime.of(23, 0);

    private static final LocalTime OWL_WAKEUP = LocalTime.of(9, 0);

    private static final LocalTime LARK_BEDTIME = LocalTime.of(22, 0);

    private static final LocalTime LARK_WAKEUP = LocalTime.of(7, 0);

    public static Chronotype classify(SleepSession session) {
        if (isOwl(session)) {
            return OWL;
        }

        if (isLark(session)) {
            return LARK;
        }

        return PIGEON;
    }

    private static boolean isOwl(SleepSession session) {
        return session.start().toLocalTime().isAfter(OWL_BEDTIME)
                && session.end().toLocalTime().isAfter(OWL_WAKEUP);
    }

    private static boolean isLark(SleepSession session) {
        return session.start().toLocalTime().isBefore(LARK_BEDTIME)
                && session.end().toLocalTime().isBefore(LARK_WAKEUP);
    }
}
