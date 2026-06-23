package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepFunction;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class AverageDurationFunction extends AbstractSleepFunction<Double> {

    @Override
    protected String description() {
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
