package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepMetric;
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
