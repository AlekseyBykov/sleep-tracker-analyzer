package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.model.SleepAnalysisResult;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public abstract class AbstractSleepFunction implements SleepFunction {

    @Override
    public final SleepAnalysisResult analyze(List<SleepSession> sessions) {
        return new SleepAnalysisResult(
                description(),
                calculate(sessions)
        );
    }

    protected abstract String description();

    protected abstract Object calculate(List<SleepSession> sessions);
}
