package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepFunction;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class MinDurationFunction extends AbstractSleepFunction<Long> {

    @Override
    protected String description() {
        return "Minimum duration (minutes)";
    }

    @Override
    protected Long calculate(List<SleepSession> sessions) {
        return sessions.stream()
                .mapToLong(SleepSession::durationInMinutes)
                .min()
                .orElse(0);
    }
}
