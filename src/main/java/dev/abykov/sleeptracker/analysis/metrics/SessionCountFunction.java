package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepFunction;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class SessionCountFunction extends AbstractSleepFunction<Integer> {

    @Override
    protected String description() {
        return "Total sleep sessions";
    }

    @Override
    protected Integer calculate(List<SleepSession> sessions) {
        return sessions.size();
    }
}
