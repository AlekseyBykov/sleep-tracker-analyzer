package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class SessionCountMetric extends AbstractSleepMetric<Integer> {

    @Override
    public String description() {
        return "Total sleep sessions";
    }

    @Override
    protected Integer calculate(List<SleepSession> sessions) {
        return sessions.size();
    }
}
