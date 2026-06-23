package dev.abykov.sleeptracker.metrics.metrics;

import dev.abykov.sleeptracker.metrics.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class MinDurationMetric extends AbstractSleepMetric<Long> {

    @Override
    public String description() {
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
