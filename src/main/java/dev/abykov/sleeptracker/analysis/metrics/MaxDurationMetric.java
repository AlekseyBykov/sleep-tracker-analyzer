package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class MaxDurationMetric extends AbstractSleepMetric<Long> {

    @Override
    public String description() {
        return "Maximum duration (minutes)";
    }

    @Override
    protected Long calculate(List<SleepSession> sessions) {
        return sessions.stream()
                .mapToLong(SleepSession::durationInMinutes)
                .max()
                .orElse(0);
    }
}
