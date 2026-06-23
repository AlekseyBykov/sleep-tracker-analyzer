package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.model.SleepAnalysisResult;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public abstract class AbstractSleepFunction<T> implements SleepFunction<T> {

    @Override
    public final SleepAnalysisResult<T> analyze(List<SleepSession> sessions) {
        return new SleepAnalysisResult<>(
                calculate(sessions)
        );
    }

    @Override
    public abstract String description();

    protected abstract T calculate(List<SleepSession> sessions);
}
