package dev.abykov.sleeptracker.metrics.metrics;

import dev.abykov.sleeptracker.metrics.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.SleepQuality;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class BadQualityCountMetric extends AbstractSleepMetric<Long> {

    @Override
    public String description() {
        return "Bad quality sessions";
    }

    @Override
    protected Long calculate(List<SleepSession> sessions) {
        return sessions.stream()
                .filter(session -> session.quality() == SleepQuality.BAD)
                .count();
    }
}
