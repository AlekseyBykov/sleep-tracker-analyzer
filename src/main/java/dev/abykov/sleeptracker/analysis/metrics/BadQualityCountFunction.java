package dev.abykov.sleeptracker.analysis.metrics;

import dev.abykov.sleeptracker.analysis.AbstractSleepFunction;
import dev.abykov.sleeptracker.model.SleepQuality;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public class BadQualityCountFunction extends AbstractSleepFunction<Long> {

    @Override
    protected String description() {
        return "Bad quality sessions";
    }

    @Override
    protected Long calculate(List<SleepSession> sessions) {
        return sessions.stream()
                .filter(session -> session.quality() == SleepQuality.BAD)
                .count();
    }
}
