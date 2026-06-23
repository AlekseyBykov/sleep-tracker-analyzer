package dev.abykov.sleeptracker.metrics.metrics;

import dev.abykov.sleeptracker.metrics.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class AverageDurationMetric extends AbstractSleepMetric<Double> {

    @Override
    public String description() {
        return "Average duration (minutes)";
    }

    @Override
    protected Double calculate(List<SleepSession> sessions) {
        return sessions.stream()
                .mapToLong(SleepSession::durationInMinutes)
                .average()
                .orElse(0);
    }
}
